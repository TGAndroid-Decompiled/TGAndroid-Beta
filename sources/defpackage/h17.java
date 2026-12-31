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
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class h17 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h17(i37 i37Var, n17 n17Var, l07 l07Var, pn5 pn5Var) {
        this.a = (byte) 3;
        this.c = i37Var;
        this.b = n17Var;
        this.d = l07Var;
        this.e = pn5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h17.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h17.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        e0d e0dVar = (e0d) this.d;
        yjf yjfVar = (yjf) this.e;
        xb8 xb8Var = ((sb8) this.b).x;
        if (tLObject instanceof itd) {
            itd itdVar = (itd) tLObject;
            gg7.w1(xb8Var.g2).o4(itdVar.users, false);
            gg7.w1(xb8Var.g2).h4(itdVar.chats, false);
            for (int i = 0; i < itdVar.stories.size(); i++) {
                if (itdVar.stories.get(i).id == e0dVar.id) {
                    yjfVar.a(itdVar.stories.get(i).media.document);
                    return;
                }
            }
        }
        yjfVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ds6 ds6Var = (ds6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        if (ds6Var.g != null) {
            try {
                new File(ds6Var.g).delete();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        ds6Var.d = -1L;
        ds6Var.g = str;
        ds6Var.e = null;
        ds6Var.f = null;
        photoViewer.s5.b.setLoading(false);
        ki8 ki8Var = photoViewer.d;
        if (ki8Var != null) {
            ki8Var.X(photoViewer.R4);
        }
        tg8 tg8Var = photoViewer.k1;
        if (tg8Var != null) {
            tg8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.R0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        yf8 yf8Var = (yf8) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        ImageView imageView = photoViewer.A3;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            photoViewer.A3.setVisibility(0);
            SurfaceView surfaceView = photoViewer.G2;
            if (surfaceView != null) {
                surfaceView.setVisibility(4);
            }
            if (!zArr[0]) {
                zArr[0] = true;
                yf8Var.run();
            }
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ds6 ds6Var = (ds6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((ds6) this.c).I);
        if (decodeFile == null) {
            pm.h3(new ef8(photoViewer, (byte) 13));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(ds6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], ds6Var.F);
        int max2 = Math.max(iArr[2], ds6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(pm.M(26.0f), pm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            pm.h3(new h17(photoViewer, ds6Var, str, createBitmap2, (byte) 21));
        } catch (Exception e) {
            qe4.g(e, true);
            pm.h3(new ef8(photoViewer, (byte) 14));
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        zhf zhfVar = (zhf) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((mg8) this.b).b;
        if (tLObject instanceof jsd) {
            jsd jsdVar = (jsd) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            gg7.w1(i).o4(jsdVar.users, false);
            s8d b2 = gg7.w1(photoViewer.X).b2(Long.valueOf(zhfVar.n));
            if (jsdVar.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, jsdVar.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = jsdVar.photo.id;
                    zhfVar.v(b2);
                    zhfVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((qo8) this.b).j0((jxb) this.c, (TLObject) this.d, (a4e) this.e);
    }

    private final void i() {
        ur8 ur8Var = (ur8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        bbb bbbVar = (bbb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        nn0 nn0Var = ur8Var.K;
        Bitmap bitmap = ur8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            ur8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        ur8Var.a = bitmap2;
        if (bbbVar != null && !bbbVar.c && bbbVar.K && bitmap2 != null) {
            bbbVar.k0 = bitmap2.getWidth();
            bbbVar.l0 = ur8Var.a.getHeight();
            bbbVar.z();
        }
        if (zArr[0] && bbbVar != null && nn0Var != null && ur8Var.a != null) {
            nn0Var.e();
            nn0Var.f(bbbVar.b(0.2f, ur8Var.a), false);
            xcb xcbVar = ur8Var.w;
            if (xcbVar != null) {
                xcbVar.run();
            }
        }
        ur8Var.r();
        ur8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).L0((jxb) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void k() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        bf bfVar = (bf) this.c;
        TLObject tLObject = (TLObject) this.d;
        hyd hydVar = (hyd) this.e;
        privacySettingsActivity.getClass();
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (loa.d(flb.boolTrue, tLObject)) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = hydVar.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h17.run():void");
    }

    public h17(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
