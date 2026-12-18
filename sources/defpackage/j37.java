package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.widget.ImageView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
public final class j37 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public j37(ep7 ep7Var, String str, h6c h6cVar, i6c i6cVar) {
        this.a = (byte) 10;
        this.c = ep7Var;
        this.b = str;
        this.d = h6cVar;
        this.e = i6cVar;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.b():void");
    }

    private final void c() {
        long j;
        aqb aqbVar;
        File file;
        ArrayList arrayList;
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        jub jubVar;
        sl8 sl8Var = (sl8) this.b;
        kub kubVar = (kub) this.d;
        vl8 vl8Var = (vl8) this.e;
        qtb D = qtb.D((Activity) this.c, sl8Var.x.g2);
        u40 u40Var = sl8Var.x.q2;
        if (u40Var != null && (jubVar = (jub) u40Var.c) != null) {
            j = jubVar.currentPosition;
        } else {
            j = 0;
        }
        qw3 qw3Var = ep7.s1(sl8Var.x.g2).O1().w;
        TL_stories.StoryItem storyItem2 = sl8Var.x.s1.a;
        long j2 = storyItem2.dialogId;
        ArrayList arrayList2 = qw3Var.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            aqbVar = (aqb) obj;
            if (aqbVar.g && storyItem2.id == aqbVar.f && j2 == aqbVar.e) {
                TLRPC.MessageMedia messageMedia = storyItem2.media;
                TLRPC.Document document = messageMedia.document;
                arrayList = arrayList2;
                storyItem = storyItem2;
                if ((document == null || document.id == aqbVar.H) && ((photo = messageMedia.photo) == null || photo.id == aqbVar.I)) {
                    aqbVar.h = true;
                    break;
                }
            } else {
                arrayList = arrayList2;
                storyItem = storyItem2;
            }
            storyItem2 = storyItem;
            arrayList2 = arrayList;
        }
        aqbVar = null;
        if (aqbVar == null || aqbVar.u || (file = aqbVar.L) == null || !file.exists()) {
            aqbVar = aqb.n(sl8Var.x.s1.f(), sl8Var.x.s1.a);
            aqbVar.e = sl8Var.x.f1;
        }
        aqb g = aqbVar.g();
        if (sl8Var.x.u0()) {
            xl8 xl8Var = sl8Var.x;
            g.J0 = xl8Var.f1;
            g.L0 = ep7.o5(xl8Var.s1.a.media);
            onb onbVar = kubVar.R0;
            if (onbVar instanceof inb) {
                g.K0 = ((inb) onbVar).E;
            }
        }
        D.S(mtb.d(kubVar), g, j);
        D.U = new jl8(sl8Var, (byte) 2);
        D.V = new kl8(sl8Var, vl8Var, (byte) 1);
    }

    private final void d() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        yvc yvcVar = (yvc) this.e;
        xl8 xl8Var = ((sl8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            ep7.s1(xl8Var.g2).k4(tL_stories_stories.users, false);
            ep7.s1(xl8Var.g2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    yvcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        yvcVar.a(null);
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        p07 p07Var = (p07) this.d;
        String str = (String) this.b;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (p07Var.g != null) {
            try {
                new File(p07Var.g).delete();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        p07Var.d = -1L;
        p07Var.g = str;
        p07Var.e = null;
        p07Var.f = null;
        photoViewer.s5.b.setLoading(false);
        ps8 ps8Var = photoViewer.d;
        if (ps8Var != null) {
            ps8Var.X(photoViewer.R4);
        }
        wq8 wq8Var = photoViewer.k1;
        if (wq8Var != null) {
            wq8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.R0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        p07 p07Var = (p07) this.e;
        String str = (String) this.b;
        Drawable[] drawableArr = PhotoViewer.i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((p07) this.d).I);
        if (decodeFile == null) {
            cm.f3(new hp8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(p07Var.I, iArr, 0L);
        int max = Math.max(iArr[1], p07Var.F);
        int max2 = Math.max(iArr[2], p07Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(cm.M(26.0f), cm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            cm.f3(new j37((Object) photoViewer, (Object) p07Var, (Object) createBitmap2, str, (byte) 22));
        } catch (Exception e) {
            pj4.g(e, true);
            cm.f3(new hp8(photoViewer, (byte) 5));
        }
    }

    private final void g() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        bq8 bq8Var = (bq8) this.e;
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
                bq8Var.run();
            }
        }
    }

    private final void h() {
        TLObject tLObject = (TLObject) this.c;
        ztc ztcVar = (ztc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((pq8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            ep7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = ep7.s1(photoViewer.X).X1(Long.valueOf(ztcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    ztcVar.v(X1);
                    ztcVar.u(true);
                }
            }
        }
    }

    private final void i() {
        f29 f29Var = (f29) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        aqb aqbVar = (aqb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        tn0 tn0Var = f29Var.K;
        Bitmap bitmap = f29Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            f29Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        f29Var.a = bitmap2;
        if (aqbVar != null && !aqbVar.c && aqbVar.K && bitmap2 != null) {
            aqbVar.k0 = bitmap2.getWidth();
            aqbVar.l0 = f29Var.a.getHeight();
            aqbVar.z();
        }
        if (zArr[0] && aqbVar != null && tn0Var != null && f29Var.a != null) {
            tn0Var.e();
            tn0Var.f(aqbVar.b(0.2f, f29Var.a), false);
            zrb zrbVar = f29Var.w;
            if (zrbVar != null) {
                zrbVar.run();
            }
        }
        f29Var.r();
        f29Var.invalidate();
    }

    private final void j() {
        ((PrivacyControlActivity) this.b).L0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.run():void");
    }

    public j37(u80 u80Var, AtomicInteger atomicInteger, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        this.b = u80Var;
        this.e = atomicInteger;
        this.c = arrayList;
        this.d = arrayList2;
    }

    public j37(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public j37(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
        this.e = obj3;
    }

    public j37(PhotoViewer photoViewer, p07 p07Var, p07 p07Var2, String str) {
        this.a = (byte) 23;
        this.c = photoViewer;
        this.d = p07Var;
        this.e = p07Var2;
        this.b = str;
    }
}
