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
public final class u37 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u37(zw7 zw7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = zw7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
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
        xkc xkcVar = (xkc) this.e;
        zd8 zd8Var = ((ud8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            li7.s1(zd8Var.c2).k4(tL_stories_stories.users, false);
            li7.s1(zd8Var.c2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    xkcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        xkcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        vt6 vt6Var = (vt6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (vt6Var.g != null) {
            try {
                new File(vt6Var.g).delete();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        vt6Var.d = -1L;
        vt6Var.g = str;
        vt6Var.e = null;
        vt6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        uk8 uk8Var = photoViewer.d;
        if (uk8Var != null) {
            uk8Var.X(photoViewer.O4);
        }
        zi8 zi8Var = photoViewer.h1;
        if (zi8Var != null) {
            zi8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        vt6 vt6Var = (vt6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((vt6) this.c).I);
        if (decodeFile == null) {
            am.f3(new kh8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(vt6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], vt6Var.F);
        int max2 = Math.max(iArr[2], vt6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(am.M(26.0f), am.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            am.f3(new u37(photoViewer, vt6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            lf4.g(e, true);
            am.f3(new kh8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        ei8 ei8Var = (ei8) this.e;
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
                ei8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        djc djcVar = (djc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((si8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            li7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = li7.s1(photoViewer.U).X1(Long.valueOf(djcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    djcVar.v(X1);
                    djcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((zq8) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void i() {
        gu8 gu8Var = (gu8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        kgb kgbVar = (kgb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        cn0 cn0Var = gu8Var.H;
        Bitmap bitmap = gu8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            gu8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        gu8Var.a = bitmap2;
        if (kgbVar != null && !kgbVar.c && kgbVar.K && bitmap2 != null) {
            kgbVar.k0 = bitmap2.getWidth();
            kgbVar.l0 = gu8Var.a.getHeight();
            kgbVar.z();
        }
        if (zArr[0] && kgbVar != null && cn0Var != null && gu8Var.a != null) {
            cn0Var.e();
            cn0Var.f(kgbVar.b(0.2f, gu8Var.a), false);
            jib jibVar = gu8Var.w;
            if (jibVar != null) {
                jibVar.run();
            }
        }
        gu8Var.r();
        gu8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).E0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void k() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        ce ceVar = (ce) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void l() {
        RectF rectF = ProfileActivity.s7;
        ((ProfileActivity) this.b).M2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u37.run():void");
    }

    public u37(li7 li7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, vn6 vn6Var) {
        this.a = (byte) 6;
        this.b = li7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = vn6Var;
    }

    public u37(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
