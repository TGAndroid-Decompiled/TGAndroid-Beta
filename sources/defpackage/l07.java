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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class l07 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public l07(yr7 yr7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 13;
        this.b = yr7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l07.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l07.b():void");
    }

    private final void c() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        lq6 lq6Var = (lq6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (lq6Var.g != null) {
            try {
                new File(lq6Var.g).delete();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        lq6Var.d = -1L;
        lq6Var.g = str;
        lq6Var.e = null;
        lq6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        of8 of8Var = photoViewer.d;
        if (of8Var != null) {
            of8Var.X(photoViewer.O4);
        }
        wd8 wd8Var = photoViewer.h1;
        if (wd8Var != null) {
            wd8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        lq6 lq6Var = (lq6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((lq6) this.c).I);
        if (decodeFile == null) {
            hm.c3(new hc8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(lq6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], lq6Var.F);
        int max2 = Math.max(iArr[2], lq6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(hm.L(26.0f), hm.L(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            hm.c3(new l07(photoViewer, lq6Var, str, createBitmap2, (byte) 19));
        } catch (Exception e) {
            fd4.g(e, true);
            hm.c3(new hc8(photoViewer, (byte) 5));
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        ad8 ad8Var = (ad8) this.e;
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
                ad8Var.run();
            }
        }
    }

    private final void f() {
        TLObject tLObject = (TLObject) this.c;
        aec aecVar = (aec) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((pd8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            ye7.t1(i).k4(tL_photos_photo.users, false);
            TLRPC.User Y1 = ye7.t1(photoViewer.U).Y1(Long.valueOf(aecVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (Y1 != null) {
                    Y1.photo.photo_id = tL_photos_photo.photo.id;
                    aecVar.v(Y1);
                    aecVar.u(true);
                }
            }
        }
    }

    private final void g() {
        ((ul8) this.b).c0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void h() {
        ap8 ap8Var = (ap8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        zab zabVar = (zab) this.d;
        boolean[] zArr = (boolean[]) this.e;
        tm0 tm0Var = ap8Var.H;
        Bitmap bitmap = ap8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            ap8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        ap8Var.a = bitmap2;
        if (zabVar != null && !zabVar.c && zabVar.K && bitmap2 != null) {
            zabVar.k0 = bitmap2.getWidth();
            zabVar.l0 = ap8Var.a.getHeight();
            zabVar.z();
        }
        if (zArr[0] && zabVar != null && tm0Var != null && ap8Var.a != null) {
            tm0Var.e();
            tm0Var.f(zabVar.b(0.2f, ap8Var.a), false);
            bdb bdbVar = ap8Var.w;
            if (bdbVar != null) {
                bdbVar.run();
            }
        }
        ap8Var.r();
        ap8Var.invalidate();
    }

    private final void i() {
        ((PrivacyControlActivity) this.b).D0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void j() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        ie ieVar = (ie) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void k() {
        RectF rectF = ProfileActivity.e7;
        ((ProfileActivity) this.b).D2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    private final void l() {
        TLObject N0;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        RectF rectF = ProfileActivity.e7;
        if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
            if (profileActivity.e1 != 0) {
                N0 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
            } else {
                N0 = profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.f1));
            }
            ds4.a(profileActivity.getParentActivity(), 0, tL_username.username, N0, (TL_fragment.TL_collectibleInfo) tLObject, profileActivity.A0);
            return;
        }
        d41.e0(tL_error);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l07.run():void");
    }

    public l07(ye7 ye7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, zj6 zj6Var) {
        this.a = (byte) 6;
        this.b = ye7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = zj6Var;
    }

    public l07(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
