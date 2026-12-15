package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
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
public final class a47 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public a47(z57 z57Var, g47 g47Var, d37 d37Var, sq5 sq5Var) {
        this.a = (byte) 3;
        this.c = z57Var;
        this.b = g47Var;
        this.d = d37Var;
        this.e = sq5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a47.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a47.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        cnc cncVar = (cnc) this.e;
        hf8 hf8Var = ((cf8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            oj7.s1(hf8Var.d2).k4(tL_stories_stories.users, false);
            oj7.s1(hf8Var.d2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    cncVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        cncVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        wu6 wu6Var = (wu6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (wu6Var.g != null) {
            try {
                new File(wu6Var.g).delete();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        wu6Var.d = -1L;
        wu6Var.g = str;
        wu6Var.e = null;
        wu6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        am8 am8Var = photoViewer.d;
        if (am8Var != null) {
            am8Var.X(photoViewer.O4);
        }
        gk8 gk8Var = photoViewer.h1;
        if (gk8Var != null) {
            gk8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        wu6 wu6Var = (wu6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((wu6) this.c).I);
        if (decodeFile == null) {
            bm.f3(new ri8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(wu6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], wu6Var.F);
        int max2 = Math.max(iArr[2], wu6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            bm.f3(new a47(photoViewer, wu6Var, str, createBitmap2, (byte) 21));
        } catch (Exception e) {
            cg4.g(e, true);
            bm.f3(new ri8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        lj8 lj8Var = (lj8) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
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
                lj8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        ilc ilcVar = (ilc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((zj8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            oj7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = oj7.s1(photoViewer.U).X1(Long.valueOf(ilcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    ilcVar.v(X1);
                    ilcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        mv8 mv8Var = (mv8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        iib iibVar = (iib) this.d;
        boolean[] zArr = (boolean[]) this.e;
        cn0 cn0Var = mv8Var.H;
        Bitmap bitmap = mv8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            mv8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        mv8Var.a = bitmap2;
        if (iibVar != null && !iibVar.c && iibVar.K && bitmap2 != null) {
            iibVar.k0 = bitmap2.getWidth();
            iibVar.l0 = mv8Var.a.getHeight();
            iibVar.z();
        }
        if (zArr[0] && iibVar != null && cn0Var != null && mv8Var.a != null) {
            cn0Var.e();
            cn0Var.f(iibVar.b(0.2f, mv8Var.a), false);
            ikb ikbVar = mv8Var.w;
            if (ikbVar != null) {
                ikbVar.run();
            }
        }
        mv8Var.r();
        mv8Var.invalidate();
    }

    private final void i() {
        ((PrivacyControlActivity) this.b).E0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void j() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        de deVar = (de) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            deVar.dismiss();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a47.run():void");
    }

    public a47(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
