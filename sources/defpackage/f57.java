package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class f57 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public f57(f77 f77Var, l57 l57Var, j47 j47Var, vq5 vq5Var) {
        this.a = (byte) 3;
        this.c = f77Var;
        this.b = l57Var;
        this.d = j47Var;
        this.e = vq5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f57.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f57.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        ubf ubfVar = (ubf) this.e;
        tg8 tg8Var = ((og8) this.b).x;
        if (tLObject instanceof okd) {
            okd okdVar = (okd) tLObject;
            mk7.w1(tg8Var.g2).o4(okdVar.users, false);
            mk7.w1(tg8Var.g2).h4(okdVar.chats, false);
            for (int i = 0; i < okdVar.stories.size(); i++) {
                if (okdVar.stories.get(i).id == storyItem.id) {
                    ubfVar.a(okdVar.stories.get(i).media.document);
                    return;
                }
            }
        }
        ubfVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        bw6 bw6Var = (bw6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        if (bw6Var.g != null) {
            try {
                new File(bw6Var.g).delete();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        bw6Var.d = -1L;
        bw6Var.g = str;
        bw6Var.e = null;
        bw6Var.f = null;
        photoViewer.s5.b.setLoading(false);
        fn8 fn8Var = photoViewer.d;
        if (fn8Var != null) {
            fn8Var.X(photoViewer.R4);
        }
        ol8 ol8Var = photoViewer.k1;
        if (ol8Var != null) {
            ol8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.R0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        bw6 bw6Var = (bw6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((bw6) this.c).I);
        if (decodeFile == null) {
            nm.h3(new zj8(photoViewer, (byte) 13));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(bw6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], bw6Var.F);
        int max2 = Math.max(iArr[2], bw6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            nm.h3(new f57(photoViewer, bw6Var, str, createBitmap2, (byte) 21));
        } catch (Exception e) {
            ug4.g(e, true);
            nm.h3(new zj8(photoViewer, (byte) 14));
        }
    }

    private final void f() {
        TLObject tLObject = (TLObject) this.c;
        t9f t9fVar = (t9f) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((hl8) this.b).b;
        if (tLObject instanceof pjd) {
            pjd pjdVar = (pjd) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            mk7.w1(i).o4(pjdVar.users, false);
            k2d b2 = mk7.w1(photoViewer.X).b2(Long.valueOf(t9fVar.n));
            if (pjdVar.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, pjdVar.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = pjdVar.photo.id;
                    t9fVar.v(b2);
                    t9fVar.u(true);
                }
            }
        }
    }

    private final void g() {
        ((nt8) this.b).k0((TLRPC.TL_error) this.c, (TLObject) this.d, (yud) this.e);
    }

    private final void h() {
        tw8 tw8Var = (tw8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        fib fibVar = (fib) this.d;
        boolean[] zArr = (boolean[]) this.e;
        tn0 tn0Var = tw8Var.K;
        Bitmap bitmap = tw8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            tw8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        tw8Var.a = bitmap2;
        if (fibVar != null && !fibVar.c && fibVar.K && bitmap2 != null) {
            fibVar.k0 = bitmap2.getWidth();
            fibVar.l0 = tw8Var.a.getHeight();
            fibVar.z();
        }
        if (zArr[0] && fibVar != null && tn0Var != null && tw8Var.a != null) {
            tn0Var.e();
            tn0Var.f(fibVar.b(0.2f, tw8Var.a), false);
            bkb bkbVar = tw8Var.w;
            if (bkbVar != null) {
                bkbVar.run();
            }
        }
        tw8Var.r();
        tw8Var.invalidate();
    }

    private final void i() {
        ((PrivacyControlActivity) this.b).L0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void j() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        ze zeVar = (ze) this.c;
        TLObject tLObject = (TLObject) this.d;
        fpd fpdVar = (fpd) this.e;
        privacySettingsActivity.getClass();
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (mob.d(psb.boolTrue, tLObject)) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = fpdVar.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f57.run():void");
    }

    public f57(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
