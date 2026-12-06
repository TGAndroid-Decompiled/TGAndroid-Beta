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
public final class c37 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public c37(hw7 hw7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = hw7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c37.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c37.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        mkc mkcVar = (mkc) this.e;
        dd8 dd8Var = ((yc8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            qh7.s1(dd8Var.c2).k4(tL_stories_stories.users, false);
            qh7.s1(dd8Var.c2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    mkcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        mkcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ct6 ct6Var = (ct6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (ct6Var.g != null) {
            try {
                new File(ct6Var.g).delete();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        ct6Var.d = -1L;
        ct6Var.g = str;
        ct6Var.e = null;
        ct6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        wj8 wj8Var = photoViewer.d;
        if (wj8Var != null) {
            wj8Var.X(photoViewer.O4);
        }
        di8 di8Var = photoViewer.h1;
        if (di8Var != null) {
            di8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ct6 ct6Var = (ct6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((ct6) this.c).I);
        if (decodeFile == null) {
            ul.e3(new og8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(ct6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], ct6Var.F);
        int max2 = Math.max(iArr[2], ct6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(ul.M(26.0f), ul.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            ul.e3(new c37(photoViewer, ct6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            if4.g(e, true);
            ul.e3(new og8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        ih8 ih8Var = (ih8) this.e;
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
                ih8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        uic uicVar = (uic) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((wh8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            qh7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = qh7.s1(photoViewer.U).X1(Long.valueOf(uicVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    uicVar.v(X1);
                    uicVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((eq8) this.b).c0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void i() {
        jt8 jt8Var = (jt8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        ufb ufbVar = (ufb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        wm0 wm0Var = jt8Var.H;
        Bitmap bitmap = jt8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            jt8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        jt8Var.a = bitmap2;
        if (ufbVar != null && !ufbVar.c && ufbVar.K && bitmap2 != null) {
            ufbVar.k0 = bitmap2.getWidth();
            ufbVar.l0 = jt8Var.a.getHeight();
            ufbVar.z();
        }
        if (zArr[0] && ufbVar != null && wm0Var != null && jt8Var.a != null) {
            wm0Var.e();
            wm0Var.f(ufbVar.b(0.2f, jt8Var.a), false);
            thb thbVar = jt8Var.w;
            if (thbVar != null) {
                thbVar.run();
            }
        }
        jt8Var.r();
        jt8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).D0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void k() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        wd wdVar = (wd) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            wdVar.dismiss();
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void l() {
        RectF rectF = ProfileActivity.s7;
        ((ProfileActivity) this.b).L2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c37.run():void");
    }

    public c37(qh7 qh7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, qm6 qm6Var) {
        this.a = (byte) 6;
        this.b = qh7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = qm6Var;
    }

    public c37(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
