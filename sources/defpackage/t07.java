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
public final class t07 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public t07(vs7 vs7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = vs7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t07.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t07.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        ngc ngcVar = (ngc) this.e;
        t98 t98Var = ((o98) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            ef7.s1(t98Var.s2).j4(tL_stories_stories.users, false);
            ef7.s1(t98Var.s2).c4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    ngcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        ngcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        uq6 uq6Var = (uq6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (uq6Var.g != null) {
            try {
                new File(uq6Var.g).delete();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        uq6Var.d = -1L;
        uq6Var.g = str;
        uq6Var.e = null;
        uq6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        mg8 mg8Var = photoViewer.d;
        if (mg8Var != null) {
            mg8Var.X(photoViewer.O4);
        }
        ue8 ue8Var = photoViewer.h1;
        if (ue8Var != null) {
            ue8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        uq6 uq6Var = (uq6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((uq6) this.c).I);
        if (decodeFile == null) {
            hl.d3(new fd8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(uq6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], uq6Var.F);
        int max2 = Math.max(iArr[2], uq6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(hl.M(26.0f), hl.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            hl.d3(new t07(photoViewer, uq6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            ed4.g(e, true);
            hl.d3(new fd8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        zd8 zd8Var = (zd8) this.e;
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
                zd8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        wec wecVar = (wec) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((ne8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            ef7.s1(i).j4(tL_photos_photo.users, false);
            TLRPC.User X1 = ef7.s1(photoViewer.U).X1(Long.valueOf(wecVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    wecVar.v(X1);
                    wecVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((tm8) this.b).b0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void i() {
        zp8 zp8Var = (zp8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        zbb zbbVar = (zbb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        tl0 tl0Var = zp8Var.H;
        Bitmap bitmap = zp8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            zp8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        zp8Var.a = bitmap2;
        if (zbbVar != null && !zbbVar.c && zbbVar.K && bitmap2 != null) {
            zbbVar.k0 = bitmap2.getWidth();
            zbbVar.l0 = zp8Var.a.getHeight();
            zbbVar.z();
        }
        if (zArr[0] && zbbVar != null && tl0Var != null && zp8Var.a != null) {
            tl0Var.e();
            tl0Var.f(zbbVar.b(0.2f, zp8Var.a), false);
            zdb zdbVar = zp8Var.w;
            if (zdbVar != null) {
                zdbVar.run();
            }
        }
        zp8Var.r();
        zp8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).C0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void k() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        id idVar = (id) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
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
        if (!hl.D1(profileActivity.getParentActivity())) {
            return;
        }
        p7c.R0(profileActivity.getParentActivity(), profileActivity, strArr[0], str, str2, new u12(profileActivity, (byte) 6), null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t07.run():void");
    }

    public t07(ef7 ef7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, ik6 ik6Var) {
        this.a = (byte) 6;
        this.b = ef7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = ik6Var;
    }

    public t07(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
