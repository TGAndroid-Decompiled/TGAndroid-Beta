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
public final class g47 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public g47(mx7 mx7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = mx7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g47.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g47.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        glc glcVar = (glc) this.e;
        ie8 ie8Var = ((de8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            xi7.s1(ie8Var.c2).k4(tL_stories_stories.users, false);
            xi7.s1(ie8Var.c2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    glcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        glcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        hu6 hu6Var = (hu6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (hu6Var.g != null) {
            try {
                new File(hu6Var.g).delete();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        hu6Var.d = -1L;
        hu6Var.g = str;
        hu6Var.e = null;
        hu6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        dl8 dl8Var = photoViewer.d;
        if (dl8Var != null) {
            dl8Var.X(photoViewer.O4);
        }
        ij8 ij8Var = photoViewer.h1;
        if (ij8Var != null) {
            ij8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        hu6 hu6Var = (hu6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((hu6) this.c).I);
        if (decodeFile == null) {
            bm.f3(new th8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(hu6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], hu6Var.F);
        int max2 = Math.max(iArr[2], hu6Var.G);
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
            bm.f3(new g47(photoViewer, hu6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            mf4.g(e, true);
            bm.f3(new th8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        ni8 ni8Var = (ni8) this.e;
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
                ni8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        njc njcVar = (njc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((bj8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            xi7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = xi7.s1(photoViewer.U).X1(Long.valueOf(njcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    njcVar.v(X1);
                    njcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((jr8) this.b).c0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void i() {
        pu8 pu8Var = (pu8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        pgb pgbVar = (pgb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        bn0 bn0Var = pu8Var.H;
        Bitmap bitmap = pu8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            pu8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        pu8Var.a = bitmap2;
        if (pgbVar != null && !pgbVar.c && pgbVar.K && bitmap2 != null) {
            pgbVar.k0 = bitmap2.getWidth();
            pgbVar.l0 = pu8Var.a.getHeight();
            pgbVar.z();
        }
        if (zArr[0] && pgbVar != null && bn0Var != null && pu8Var.a != null) {
            bn0Var.e();
            bn0Var.f(pgbVar.b(0.2f, pu8Var.a), false);
            pib pibVar = pu8Var.w;
            if (pibVar != null) {
                pibVar.run();
            }
        }
        pu8Var.r();
        pu8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).D0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void k() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        de deVar = (de) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            deVar.dismiss();
        } catch (Exception e) {
            mf4.g(e, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g47.run():void");
    }

    public g47(xi7 xi7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, wn6 wn6Var) {
        this.a = (byte) 6;
        this.b = xi7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = wn6Var;
    }

    public g47(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
