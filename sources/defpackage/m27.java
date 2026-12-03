package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.widget.ImageView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class m27 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public m27(qu7 qu7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = qu7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m27.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m27.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        qic qicVar = (qic) this.e;
        ob8 ob8Var = ((ib8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            ah7.s1(ob8Var.w2).k4(tL_stories_stories.users, false);
            ah7.s1(ob8Var.w2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    qicVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        qicVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ms6 ms6Var = (ms6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (ms6Var.g != null) {
            try {
                new File(ms6Var.g).delete();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        ms6Var.d = -1L;
        ms6Var.g = str;
        ms6Var.e = null;
        ms6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        hi8 hi8Var = photoViewer.d;
        if (hi8Var != null) {
            hi8Var.X(photoViewer.O4);
        }
        pg8 pg8Var = photoViewer.h1;
        if (pg8Var != null) {
            pg8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ms6 ms6Var = (ms6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((ms6) this.c).I);
        if (decodeFile == null) {
            pl.e3(new ze8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(ms6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], ms6Var.F);
        int max2 = Math.max(iArr[2], ms6Var.G);
        if ((iArr[8] / 90) % 2 == 1) {
            max2 = max;
            max = max2;
        }
        float f = max;
        float f2 = max2;
        float max3 = Math.max(decodeFile.getWidth() / f, decodeFile.getHeight() / f2);
        int i = (int) (f2 * max3);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f * max3), i, config);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        canvas.translate(createBitmap.getWidth() / 2, createBitmap.getHeight() / 2);
        float max4 = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
        canvas.scale(max4, max4);
        canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2, (-decodeFile.getHeight()) / 2, paint);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.close();
            Bitmap createBitmap2 = Bitmap.createBitmap(pl.M(26.0f), pl.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            pl.e3(new m27(photoViewer, ms6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            ve4.g(e, true);
            pl.e3(new ze8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        tf8 tf8Var = (tf8) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        ImageView imageView = photoViewer.x3;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            photoViewer.x3.setVisibility(0);
            SurfaceView surfaceView = photoViewer.D2;
            if (surfaceView != null) {
                surfaceView.setVisibility(4);
            }
            if (!zArr[0]) {
                zArr[0] = true;
                tf8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        ygc ygcVar = (ygc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((ig8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            ah7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = ah7.s1(photoViewer.U).X1(Long.valueOf(ygcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    ygcVar.v(X1);
                    ygcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        tr8 tr8Var = (tr8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        wdb wdbVar = (wdb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        rm0 rm0Var = tr8Var.H;
        Bitmap bitmap = tr8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            tr8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        tr8Var.a = bitmap2;
        if (wdbVar != null && !wdbVar.c && wdbVar.K && bitmap2 != null) {
            wdbVar.k0 = bitmap2.getWidth();
            wdbVar.l0 = tr8Var.a.getHeight();
            wdbVar.z();
        }
        if (zArr[0] && wdbVar != null && rm0Var != null && tr8Var.a != null) {
            rm0Var.e();
            rm0Var.f(wdbVar.b(0.2f, tr8Var.a), false);
            xfb xfbVar = tr8Var.w;
            if (xfbVar != null) {
                xfbVar.run();
            }
        }
        tr8Var.r();
        tr8Var.invalidate();
    }

    private final void i() {
        ((PrivacyControlActivity) this.b).D0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void j() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        qd qdVar = (qd) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void k() {
        RectF rectF = ProfileActivity.a7;
        ((ProfileActivity) this.b).B2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m27.run():void");
    }

    public m27(ah7 ah7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, bm6 bm6Var) {
        this.a = (byte) 6;
        this.b = ah7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = bm6Var;
    }

    public m27(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
