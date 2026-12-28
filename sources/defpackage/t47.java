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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class t47 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public t47(hy7 hy7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = hy7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t47.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t47.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        d8f d8fVar = (d8f) this.e;
        bf8 bf8Var = ((we8) this.b).x;
        if (tLObject instanceof uhd) {
            uhd uhdVar = (uhd) tLObject;
            gj7.w1(bf8Var.g2).q4(uhdVar.users, false);
            gj7.w1(bf8Var.g2).j4(uhdVar.chats, false);
            for (int i = 0; i < uhdVar.stories.size(); i++) {
                if (uhdVar.stories.get(i).id == storyItem.id) {
                    d8fVar.a(uhdVar.stories.get(i).media.document);
                    return;
                }
            }
        }
        d8fVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        uu6 uu6Var = (uu6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (uu6Var.g != null) {
            try {
                new File(uu6Var.g).delete();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        uu6Var.d = -1L;
        uu6Var.g = str;
        uu6Var.e = null;
        uu6Var.f = null;
        photoViewer.s5.b.setLoading(false);
        nl8 nl8Var = photoViewer.d;
        if (nl8Var != null) {
            nl8Var.X(photoViewer.R4);
        }
        wj8 wj8Var = photoViewer.k1;
        if (wj8Var != null) {
            wj8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.R0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        uu6 uu6Var = (uu6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((uu6) this.c).I);
        if (decodeFile == null) {
            nm.h3(new hi8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(uu6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], uu6Var.F);
        int max2 = Math.max(iArr[2], uu6Var.G);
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
            nm.h3(new t47(photoViewer, uu6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            tg4.g(e, true);
            nm.h3(new hi8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        bj8 bj8Var = (bj8) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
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
                bj8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        b6f b6fVar = (b6f) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((pj8) this.b).b;
        if (tLObject instanceof vgd) {
            vgd vgdVar = (vgd) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            gj7.w1(i).q4(vgdVar.users, false);
            qzc b2 = gj7.w1(photoViewer.X).b2(Long.valueOf(b6fVar.n));
            if (vgdVar.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, vgdVar.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = vgdVar.photo.id;
                    b6fVar.v(b2);
                    b6fVar.u(true);
                }
            }
        }
    }

    private final void h() {
        av8 av8Var = (av8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        kgb kgbVar = (kgb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        tn0 tn0Var = av8Var.K;
        Bitmap bitmap = av8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            av8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        av8Var.a = bitmap2;
        if (kgbVar != null && !kgbVar.c && kgbVar.K && bitmap2 != null) {
            kgbVar.k0 = bitmap2.getWidth();
            kgbVar.l0 = av8Var.a.getHeight();
            kgbVar.z();
        }
        if (zArr[0] && kgbVar != null && tn0Var != null && av8Var.a != null) {
            tn0Var.e();
            tn0Var.f(kgbVar.b(0.2f, av8Var.a), false);
            gib gibVar = av8Var.w;
            if (gibVar != null) {
                gibVar.run();
            }
        }
        av8Var.r();
        av8Var.invalidate();
    }

    private final void i() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        ze zeVar = (ze) this.c;
        TLObject tLObject = (TLObject) this.d;
        kmd kmdVar = (kmd) this.e;
        privacySettingsActivity.getClass();
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (emb.d(hqb.boolTrue, tLObject)) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = kmdVar.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void j() {
        RectF rectF = ProfileActivity.o7;
        ((ProfileActivity) this.b).X2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t47.run():void");
    }

    public t47(gj7 gj7Var, ArrayList arrayList, fid fidVar, xo6 xo6Var) {
        this.a = (byte) 6;
        this.b = gj7Var;
        this.d = arrayList;
        this.c = fidVar;
        this.e = xo6Var;
    }

    public t47(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
