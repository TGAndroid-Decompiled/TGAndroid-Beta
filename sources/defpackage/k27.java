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
public final class k27 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public k27(pu7 pu7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = pu7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k27.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k27.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        pic picVar = (pic) this.e;
        nb8 nb8Var = ((hb8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            yg7.s1(nb8Var.w2).i4(tL_stories_stories.users, false);
            yg7.s1(nb8Var.w2).b4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    picVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        picVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ks6 ks6Var = (ks6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (ks6Var.g != null) {
            try {
                new File(ks6Var.g).delete();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        ks6Var.d = -1L;
        ks6Var.g = str;
        ks6Var.e = null;
        ks6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        gi8 gi8Var = photoViewer.d;
        if (gi8Var != null) {
            gi8Var.X(photoViewer.O4);
        }
        og8 og8Var = photoViewer.h1;
        if (og8Var != null) {
            og8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ks6 ks6Var = (ks6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((ks6) this.c).I);
        if (decodeFile == null) {
            ol.d3(new ye8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(ks6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], ks6Var.F);
        int max2 = Math.max(iArr[2], ks6Var.G);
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
            ol.d3(new k27(photoViewer, ks6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            ue4.g(e, true);
            ol.d3(new ye8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        sf8 sf8Var = (sf8) this.e;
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
                sf8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        xgc xgcVar = (xgc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((hg8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            yg7.s1(i).i4(tL_photos_photo.users, false);
            TLRPC.User X1 = yg7.s1(photoViewer.U).X1(Long.valueOf(xgcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    xgcVar.v(X1);
                    xgcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((no8) this.b).c0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void i() {
        sr8 sr8Var = (sr8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        vdb vdbVar = (vdb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        qm0 qm0Var = sr8Var.H;
        Bitmap bitmap = sr8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            sr8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        sr8Var.a = bitmap2;
        if (vdbVar != null && !vdbVar.c && vdbVar.K && bitmap2 != null) {
            vdbVar.k0 = bitmap2.getWidth();
            vdbVar.l0 = sr8Var.a.getHeight();
            vdbVar.z();
        }
        if (zArr[0] && vdbVar != null && qm0Var != null && sr8Var.a != null) {
            qm0Var.e();
            qm0Var.f(vdbVar.b(0.2f, sr8Var.a), false);
            wfb wfbVar = sr8Var.w;
            if (wfbVar != null) {
                wfbVar.run();
            }
        }
        sr8Var.r();
        sr8Var.invalidate();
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
            ue4.g(e, true);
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
        o9c.L0(profileActivity.getParentActivity(), profileActivity, strArr[0], str, str2, new y22(profileActivity, (byte) 6), null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k27.run():void");
    }

    public k27(yg7 yg7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, zl6 zl6Var) {
        this.a = (byte) 6;
        this.b = yg7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = zl6Var;
    }

    public k27(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
