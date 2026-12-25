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
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class jb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jb7(e58 e58Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = e58Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb7.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        cxc cxcVar = (cxc) this.e;
        jm8 jm8Var = ((em8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            cq7.w1(jm8Var.g2).p4(tL_stories_stories.users, false);
            cq7.w1(jm8Var.g2).i4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    cxcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        cxcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        l17 l17Var = (l17) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (l17Var.g != null) {
            try {
                new File(l17Var.g).delete();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        l17Var.d = -1L;
        l17Var.g = str;
        l17Var.e = null;
        l17Var.f = null;
        photoViewer.s5.b.setLoading(false);
        ct8 ct8Var = photoViewer.d;
        if (ct8Var != null) {
            ct8Var.X(photoViewer.R4);
        }
        kr8 kr8Var = photoViewer.k1;
        if (kr8Var != null) {
            kr8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.R0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        l17 l17Var = (l17) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((l17) this.c).I);
        if (decodeFile == null) {
            cn.g3(new vp8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(l17Var.I, iArr, 0L);
        int max = Math.max(iArr[1], l17Var.F);
        int max2 = Math.max(iArr[2], l17Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(cn.M(26.0f), cn.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            cn.g3(new jb7(photoViewer, l17Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            rk4.g(e, true);
            cn.g3(new vp8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        pq8 pq8Var = (pq8) this.e;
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
                pq8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        yuc yucVar = (yuc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((dr8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            cq7.w1(i).p4(tL_photos_photo.users, false);
            TLRPC.User b2 = cq7.w1(photoViewer.X).b2(Long.valueOf(yucVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = tL_photos_photo.photo.id;
                    yucVar.v(b2);
                    yucVar.u(true);
                }
            }
        }
    }

    private final void h() {
        s29 s29Var = (s29) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        crb crbVar = (crb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        so0 so0Var = s29Var.K;
        Bitmap bitmap = s29Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            s29Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        s29Var.a = bitmap2;
        if (crbVar != null && !crbVar.c && crbVar.K && bitmap2 != null) {
            crbVar.k0 = bitmap2.getWidth();
            crbVar.l0 = s29Var.a.getHeight();
            crbVar.z();
        }
        if (zArr[0] && crbVar != null && so0Var != null && s29Var.a != null) {
            so0Var.e();
            so0Var.f(crbVar.b(0.2f, s29Var.a), false);
            dtb dtbVar = s29Var.w;
            if (dtbVar != null) {
                dtbVar.run();
            }
        }
        s29Var.r();
        s29Var.invalidate();
    }

    private final void i() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        ef efVar = (ef) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = (TLMethod_account_setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = tLMethod_account_setAccountTTL.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void j() {
        RectF rectF = ProfileActivity.o7;
        ((ProfileActivity) this.b).X2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb7.run():void");
    }

    public jb7(cq7 cq7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, jv6 jv6Var) {
        this.a = (byte) 6;
        this.b = cq7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = jv6Var;
    }

    public jb7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
