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
public final class sz6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sz6(nr7 nr7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = nr7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz6.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz6.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        gfc gfcVar = (gfc) this.e;
        m88 m88Var = ((h88) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            ce7.s1(m88Var.m2).j4(tL_stories_stories.users, false);
            ce7.s1(m88Var.m2).c4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    gfcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        gfcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        rp6 rp6Var = (rp6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.d9;
        if (rp6Var.g != null) {
            try {
                new File(rp6Var.g).delete();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        rp6Var.d = -1L;
        rp6Var.g = str;
        rp6Var.e = null;
        rp6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        ef8 ef8Var = photoViewer.d;
        if (ef8Var != null) {
            ef8Var.X(photoViewer.O4);
        }
        md8 md8Var = photoViewer.h1;
        if (md8Var != null) {
            md8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        rp6 rp6Var = (rp6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.d9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((rp6) this.c).I);
        if (decodeFile == null) {
            gl.d3(new yb8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(rp6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], rp6Var.F);
        int max2 = Math.max(iArr[2], rp6Var.G);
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
            gl.d3(new sz6(photoViewer, rp6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            yc4.g(e, true);
            gl.d3(new yb8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        rc8 rc8Var = (rc8) this.e;
        Drawable[] drawableArr = PhotoViewer.d9;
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
                rc8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        pdc pdcVar = (pdc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((fd8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            ce7.s1(i).j4(tL_photos_photo.users, false);
            TLRPC.User X1 = ce7.s1(photoViewer.U).X1(Long.valueOf(pdcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    pdcVar.v(X1);
                    pdcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        ((kl8) this.b).a0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
    }

    private final void i() {
        ro8 ro8Var = (ro8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        rab rabVar = (rab) this.d;
        boolean[] zArr = (boolean[]) this.e;
        tl0 tl0Var = ro8Var.H;
        Bitmap bitmap = ro8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            ro8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        ro8Var.a = bitmap2;
        if (rabVar != null && !rabVar.c && rabVar.K && bitmap2 != null) {
            rabVar.k0 = bitmap2.getWidth();
            rabVar.l0 = ro8Var.a.getHeight();
            rabVar.z();
        }
        if (zArr[0] && rabVar != null && tl0Var != null && ro8Var.a != null) {
            tl0Var.e();
            tl0Var.f(rabVar.b(0.2f, ro8Var.a), false);
            tcb tcbVar = ro8Var.w;
            if (tcbVar != null) {
                tcbVar.run();
            }
        }
        ro8Var.r();
        ro8Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).C0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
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
            yc4.g(e, true);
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
        i6c.R0(profileActivity.getParentActivity(), profileActivity, strArr[0], str, str2, new u12(profileActivity, (byte) 6), null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz6.run():void");
    }

    public sz6(ce7 ce7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, ej6 ej6Var) {
        this.a = (byte) 6;
        this.b = ce7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = ej6Var;
    }

    public sz6(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
