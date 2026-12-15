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
public final class u37 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u37(t57 t57Var, a47 a47Var, x27 x27Var, nq5 nq5Var) {
        this.a = (byte) 3;
        this.c = t57Var;
        this.b = a47Var;
        this.d = x27Var;
        this.e = nq5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u37.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u37.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        qmc qmcVar = (qmc) this.e;
        bf8 bf8Var = ((we8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            ij7.s1(bf8Var.d2).k4(tL_stories_stories.users, false);
            ij7.s1(bf8Var.d2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    qmcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        qmcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        qu6 qu6Var = (qu6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (qu6Var.g != null) {
            try {
                new File(qu6Var.g).delete();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        qu6Var.d = -1L;
        qu6Var.g = str;
        qu6Var.e = null;
        qu6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        ul8 ul8Var = photoViewer.d;
        if (ul8Var != null) {
            ul8Var.X(photoViewer.O4);
        }
        ak8 ak8Var = photoViewer.h1;
        if (ak8Var != null) {
            ak8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        qu6 qu6Var = (qu6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((qu6) this.c).I);
        if (decodeFile == null) {
            bm.f3(new li8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(qu6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], qu6Var.F);
        int max2 = Math.max(iArr[2], qu6Var.G);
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
            bm.f3(new u37(photoViewer, qu6Var, str, createBitmap2, (byte) 21));
        } catch (Exception e) {
            zf4.g(e, true);
            bm.f3(new li8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        fj8 fj8Var = (fj8) this.e;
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
                fj8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        wkc wkcVar = (wkc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((tj8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            ij7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = ij7.s1(photoViewer.U).X1(Long.valueOf(wkcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    wkcVar.v(X1);
                    wkcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        gv8 gv8Var = (gv8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        whb whbVar = (whb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        cn0 cn0Var = gv8Var.H;
        Bitmap bitmap = gv8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            gv8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        gv8Var.a = bitmap2;
        if (whbVar != null && !whbVar.c && whbVar.K && bitmap2 != null) {
            whbVar.k0 = bitmap2.getWidth();
            whbVar.l0 = gv8Var.a.getHeight();
            whbVar.z();
        }
        if (zArr[0] && whbVar != null && cn0Var != null && gv8Var.a != null) {
            cn0Var.e();
            cn0Var.f(whbVar.b(0.2f, gv8Var.a), false);
            wjb wjbVar = gv8Var.w;
            if (wjbVar != null) {
                wjbVar.run();
            }
        }
        gv8Var.r();
        gv8Var.invalidate();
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
            zf4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u37.run():void");
    }

    public u37(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
