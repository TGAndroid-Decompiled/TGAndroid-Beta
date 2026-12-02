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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class l27 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public l27(qu7 qu7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = qu7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l27.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l27.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        qic qicVar = (qic) this.e;
        ob8 ob8Var = ((ib8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            zg7.s1(ob8Var.w2).i4(tL_stories_stories.users, false);
            zg7.s1(ob8Var.w2).b4(tL_stories_stories.chats, false);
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
        ls6 ls6Var = (ls6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (ls6Var.g != null) {
            try {
                new File(ls6Var.g).delete();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        ls6Var.d = -1L;
        ls6Var.g = str;
        ls6Var.e = null;
        ls6Var.f = null;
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
        ls6 ls6Var = (ls6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((ls6) this.c).I);
        if (decodeFile == null) {
            ol.d3(new ze8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(ls6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], ls6Var.F);
        int max2 = Math.max(iArr[2], ls6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(ol.M(26.0f), ol.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            ol.d3(new l27(photoViewer, ls6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            ve4.g(e, true);
            ol.d3(new ze8(photoViewer, (byte) 5));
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
            zg7.s1(i).i4(tL_photos_photo.users, false);
            TLRPC.User X1 = zg7.s1(photoViewer.U).X1(Long.valueOf(ygcVar.n));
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
        ((oo8) this.b).c0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void i() {
        tr8 tr8Var = (tr8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        wdb wdbVar = (wdb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        qm0 qm0Var = tr8Var.H;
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
        if (zArr[0] && wdbVar != null && qm0Var != null && tr8Var.a != null) {
            qm0Var.e();
            qm0Var.f(wdbVar.b(0.2f, tr8Var.a), false);
            xfb xfbVar = tr8Var.w;
            if (xfbVar != null) {
                xfbVar.run();
            }
        }
        tr8Var.r();
        tr8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).D0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void k() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        pd pdVar = (pd) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            pdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void l() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        String[] strArr = (String[]) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        RectF rectF = ProfileActivity.Z6;
        if (!ol.D1(profileActivity.getParentActivity())) {
            return;
        }
        p9c.L0(profileActivity.getParentActivity(), profileActivity, strArr[0], str, str2, new y22(profileActivity, (byte) 6), null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l27.run():void");
    }

    public l27(zg7 zg7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, am6 am6Var) {
        this.a = (byte) 6;
        this.b = zg7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = am6Var;
    }

    public l27(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
