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
public final class qb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qb7(n58 n58Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = n58Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb7.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        qhe qheVar = (qhe) this.e;
        fn8 fn8Var = ((an8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            kq7.w1(fn8Var.g2).q4(tL_stories_stories.users, false);
            kq7.w1(fn8Var.g2).j4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    qheVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        qheVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        t17 t17Var = (t17) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (t17Var.g != null) {
            try {
                new File(t17Var.g).delete();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        t17Var.d = -1L;
        t17Var.g = str;
        t17Var.e = null;
        t17Var.f = null;
        photoViewer.s5.b.setLoading(false);
        yt8 yt8Var = photoViewer.d;
        if (yt8Var != null) {
            yt8Var.X(photoViewer.R4);
        }
        fs8 fs8Var = photoViewer.k1;
        if (fs8Var != null) {
            fs8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.R0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        t17 t17Var = (t17) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((t17) this.c).I);
        if (decodeFile == null) {
            an.h3(new qq8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(t17Var.I, iArr, 0L);
        int max = Math.max(iArr[1], t17Var.F);
        int max2 = Math.max(iArr[2], t17Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(an.M(26.0f), an.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            an.h3(new qb7(photoViewer, t17Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            mk4.g(e, true);
            an.h3(new qq8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        kr8 kr8Var = (kr8) this.e;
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
                kr8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        mfe mfeVar = (mfe) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((yr8) this.b).b;
        if (tLObject instanceof lpc) {
            lpc lpcVar = (lpc) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            kq7.w1(i).q4(lpcVar.users, false);
            TLRPC.User b2 = kq7.w1(photoViewer.X).b2(Long.valueOf(mfeVar.n));
            if (lpcVar.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, lpcVar.photo);
                }
                if (b2 != null) {
                    b2.photo.photo_id = lpcVar.photo.id;
                    mfeVar.v(b2);
                    mfeVar.u(true);
                }
            }
        }
    }

    private final void h() {
        n39 n39Var = (n39) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        urb urbVar = (urb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        po0 po0Var = n39Var.K;
        Bitmap bitmap = n39Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            n39Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        n39Var.a = bitmap2;
        if (urbVar != null && !urbVar.c && urbVar.K && bitmap2 != null) {
            urbVar.k0 = bitmap2.getWidth();
            urbVar.l0 = n39Var.a.getHeight();
            urbVar.z();
        }
        if (zArr[0] && urbVar != null && po0Var != null && n39Var.a != null) {
            po0Var.e();
            po0Var.f(urbVar.b(0.2f, n39Var.a), false);
            utb utbVar = n39Var.w;
            if (utbVar != null) {
                utbVar.run();
            }
        }
        n39Var.r();
        n39Var.invalidate();
    }

    private final void i() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        df dfVar = (df) this.c;
        TLObject tLObject = (TLObject) this.d;
        fuc fucVar = (fuc) this.e;
        privacySettingsActivity.getClass();
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = fucVar.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void j() {
        RectF rectF = ProfileActivity.o7;
        ((ProfileActivity) this.b).X2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb7.run():void");
    }

    public qb7(kq7 kq7Var, ArrayList arrayList, eqc eqcVar, fv6 fv6Var) {
        this.a = (byte) 6;
        this.b = kq7Var;
        this.d = arrayList;
        this.c = eqcVar;
        this.e = fv6Var;
    }

    public qb7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
