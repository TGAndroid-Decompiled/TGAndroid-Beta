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
public final class r17 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public r17(au7 au7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = au7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r17.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r17.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        vhc vhcVar = (vhc) this.e;
        ya8 ya8Var = ((sa8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            fg7.s1(ya8Var.s2).j4(tL_stories_stories.users, false);
            fg7.s1(ya8Var.s2).c4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    vhcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        vhcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        rr6 rr6Var = (rr6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (rr6Var.g != null) {
            try {
                new File(rr6Var.g).delete();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        rr6Var.d = -1L;
        rr6Var.g = str;
        rr6Var.e = null;
        rr6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        rh8 rh8Var = photoViewer.d;
        if (rh8Var != null) {
            rh8Var.X(photoViewer.O4);
        }
        zf8 zf8Var = photoViewer.h1;
        if (zf8Var != null) {
            zf8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        rr6 rr6Var = (rr6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((rr6) this.c).I);
        if (decodeFile == null) {
            gl.d3(new je8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(rr6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], rr6Var.F);
        int max2 = Math.max(iArr[2], rr6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(gl.M(26.0f), gl.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            gl.d3(new r17(photoViewer, rr6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            zd4.g(e, true);
            gl.d3(new je8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        ef8 ef8Var = (ef8) this.e;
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
                ef8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        dgc dgcVar = (dgc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((sf8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            fg7.s1(i).j4(tL_photos_photo.users, false);
            TLRPC.User X1 = fg7.s1(photoViewer.U).X1(Long.valueOf(dgcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    dgcVar.v(X1);
                    dgcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((zn8) this.b).c0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void i() {
        er8 er8Var = (er8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        ddb ddbVar = (ddb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        em0 em0Var = er8Var.H;
        Bitmap bitmap = er8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            er8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        er8Var.a = bitmap2;
        if (ddbVar != null && !ddbVar.c && ddbVar.K && bitmap2 != null) {
            ddbVar.k0 = bitmap2.getWidth();
            ddbVar.l0 = er8Var.a.getHeight();
            ddbVar.z();
        }
        if (zArr[0] && ddbVar != null && em0Var != null && er8Var.a != null) {
            em0Var.e();
            em0Var.f(ddbVar.b(0.2f, er8Var.a), false);
            efb efbVar = er8Var.w;
            if (efbVar != null) {
                efbVar.run();
            }
        }
        er8Var.r();
        er8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).D0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void k() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        hd hdVar = (hd) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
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
        if (!gl.D1(profileActivity.getParentActivity())) {
            return;
        }
        w8c.L0(profileActivity.getParentActivity(), profileActivity, strArr[0], str, str2, new l22(profileActivity, (byte) 6), null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r17.run():void");
    }

    public r17(fg7 fg7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, fl6 fl6Var) {
        this.a = (byte) 6;
        this.b = fg7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = fl6Var;
    }

    public r17(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
