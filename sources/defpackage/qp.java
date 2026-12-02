package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.a;
public class qp {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public qp(byte b) {
        switch (b) {
            case 1:
                Paint paint = new Paint(1);
                this.a = paint;
                this.d = new RectF();
                this.f = new Matrix();
                Bitmap createBitmap = Bitmap.createBitmap(30, 40, Bitmap.Config.ARGB_8888);
                this.c = createBitmap;
                this.b = new Canvas(createBitmap);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
                r();
                return;
            case 2:
                this.a = new RectF();
                this.b = new RectF();
                this.c = new RectF();
                this.d = new RectF();
                return;
            case 4:
                this.a = new xw4((byte) 0);
                this.c = new IdentityHashMap();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 8:
                this.a = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.f = new ArrayList();
                return;
            default:
                this.a = new int[]{2131230859, 2131230857, 2131230783};
                this.b = new int[]{2131230807, 2131230842, 2131230814, 2131230809, 2131230810, 2131230813, 2131230812};
                this.c = new int[]{2131230856, 2131230858, 2131230800, 2131230852, 2131230853, 2131230854, 2131230855};
                this.d = new int[]{2131230832, 2131230798, 2131230831};
                this.e = new int[]{2131230850, 2131230860};
                this.f = new int[]{2131230786, 2131230792, 2131230787, 2131230793};
                return;
        }
    }

    public static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList d(Context context, int i) {
        int c = zwb.c(context, 2130968728);
        return new ColorStateList(new int[][]{zwb.b, zwb.d, zwb.c, zwb.f}, new int[]{zwb.b(context, 2130968726), lo2.k(c, i), lo2.k(c, i), i});
    }

    public static s37 e(t84 t84Var, js5 js5Var, s37 s37Var, uxb uxbVar) {
        Object l;
        int i;
        xxb y0 = t84Var.y0();
        int A = t84Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!t84Var.m() && !y0.p()) {
            i = y0.f(A, uxbVar, false).b(hic.T(t84Var.k()) - uxbVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < js5Var.size(); i3++) {
            s37 s37Var2 = (s37) js5Var.get(i3);
            if (i(s37Var2, l, t84Var.m(), t84Var.k0(), t84Var.L(), i2)) {
                return s37Var2;
            }
        }
        if (!js5Var.isEmpty() || s37Var == null || !i(s37Var, l, t84Var.m(), t84Var.k0(), t84Var.L(), i2)) {
            return null;
        }
        return s37Var;
    }

    public static LayerDrawable g(gj9 gj9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = gj9Var.g(context, 2131230846);
        Drawable g2 = gj9Var.g(context, 2131230847);
        if ((g instanceof BitmapDrawable) && g.getIntrinsicWidth() == dimensionPixelSize && g.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) g;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            g.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((g2 instanceof BitmapDrawable) && g2.getIntrinsicWidth() == dimensionPixelSize && g2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) g2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            g2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setId(2, 16908301);
        return layerDrawable;
    }

    public static boolean i(s37 s37Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = s37Var.a;
        int i4 = s37Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || s37Var.c != i2) {
            if (z || i4 != -1 || s37Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = dt3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = rp.b;
        }
        PorterDuff.Mode mode2 = rp.b;
        synchronized (rp.class) {
            h = gj9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(wp wpVar, s37 s37Var, xxb xxbVar) {
        if (s37Var != null) {
            if (xxbVar.b(s37Var.a) != -1) {
                wpVar.x(s37Var, xxbVar);
                return;
            }
            xxb xxbVar2 = (xxb) ((ye9) this.c).get(s37Var);
            if (xxbVar2 != null) {
                wpVar.x(s37Var, xxbVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((hh6) this.c);
        ((LocationManager) this.b).removeUpdates((hh6) this.d);
        this.f = null;
        this.e = null;
    }

    public final bs6 f(bs6 bs6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (bs6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                bs6 bs6Var2 = (bs6) arrayList.get(i);
                if (bs6Var2 == bs6Var || (bs6Var2.a == bs6Var.a && bs6Var2.b == bs6Var.b)) {
                    return bs6Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return ds.e(context, 2131099669);
        }
        if (i == 2131230849) {
            return ds.e(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = zwb.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = zwb.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = zwb.e;
                iArr2[1] = zwb.c(context, 2130968727);
                iArr[2] = zwb.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = zwb.b;
                iArr2[0] = zwb.b(context, 2130968734);
                iArr[1] = zwb.e;
                iArr2[1] = zwb.c(context, 2130968727);
                iArr[2] = zwb.f;
                iArr2[2] = zwb.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, zwb.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, zwb.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return zwb.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return ds.e(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return ds.e(context, 2131099667);
                }
                if (i == 2131230841) {
                    return ds.e(context, 2131099670);
                }
                return null;
            }
            return ds.e(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = ol.P;
        rectF.set(f, f2, f3, f4);
        RectF rectF2 = (RectF) this.d;
        if (rectF2.top == rectF.top && rectF2.bottom == rectF.bottom && rectF2.left == rectF.left && rectF2.right == rectF.right) {
            return;
        }
        rectF2.set(rectF);
        r();
    }

    public final void k(String str, Bundle bundle, boolean z) {
        String str2;
        String str3;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        cl4 cl4Var = (cl4) this.a;
        cl4Var.a();
        bundle.putString("gmp_app_id", cl4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((zj7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((zj7) this.b).a());
        zj7 zj7Var = (zj7) this.b;
        synchronized (zj7Var) {
            if (((String) zj7Var.e) == null) {
                zj7Var.f();
            }
            str2 = (String) zj7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        cl4 cl4Var2 = (cl4) this.a;
        cl4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(cl4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            cl4 cl4Var3 = (cl4) this.a;
            cl4Var3.a();
            bundle.putString("Goog-Api-Key", cl4Var3.c.a);
        }
        try {
            String str4 = ((wa0) Tasks.await(((kl4) ((ll4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((kl4) ((ll4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        mj5 mj5Var = (mj5) ((f29) this.e).get();
        mf3 mf3Var = (mf3) ((f29) this.d).get();
        if (mj5Var != null && mf3Var != null) {
            int a = ((gd3) mj5Var).a();
            int i = 1;
            if (a != 1) {
                if (a != 1) {
                    if (a != 2) {
                        i = 3;
                        if (a != 3) {
                            if (a != 4) {
                                throw null;
                            }
                        } else {
                            i = 2;
                        }
                    }
                } else {
                    i = 0;
                }
                bundle.putString("Firebase-Client-Log-Type", Integer.toString(i));
                bundle.putString("Firebase-Client", mf3Var.a());
            }
        }
    }

    public final void l(float f, float f2, float f3, float f4) {
        Matrix matrix = (Matrix) this.f;
        matrix.reset();
        Bitmap bitmap = (Bitmap) this.c;
        matrix.postRotate(f4, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        matrix.postScale(f3, f3);
        matrix.postTranslate(f, f2);
        ((BitmapShader) this.e).setLocalMatrix(matrix);
    }

    public final void n() {
        LocationManager locationManager = (LocationManager) this.b;
        if (locationManager == null) {
            locationManager = (LocationManager) a.b.getSystemService("location");
            this.b = locationManager;
        }
        try {
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (hh6) this.c);
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (hh6) this.d);
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            ve4.g(e3, true);
        }
        f1a f1aVar = (f1a) this.e;
        if (f1aVar != null) {
            ol.r(f1aVar);
        }
        f1a f1aVar2 = new f1a(this, (byte) 20);
        this.e = f1aVar2;
        ol.e3(f1aVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        f1a f1aVar = (f1a) this.e;
        if (f1aVar != null) {
            ol.r(f1aVar);
        }
        c();
    }

    public final void p(boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.b;
        ArrayList arrayList3 = (ArrayList) this.a;
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ValueAnimator) arrayList3.get(i)).cancel();
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) ((ArrayList) this.d).get(i)).floatValue(), 0.0f);
                ofFloat.addUpdateListener(new mab(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new mab(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new mab(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(ex4 ex4Var, vw4 vw4Var) {
        bs6 bs6Var;
        if (ex4Var != null && ex4Var != ((ex4) this.b)) {
            this.b = ex4Var;
            ((xw4) this.a).c(ex4Var, vw4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(ex4Var.h, identityHashMap);
            this.e = t(ex4Var.i, identityHashMap);
            this.c = identityHashMap;
            bw4 bw4Var = ex4Var.e;
            if (bw4Var != null) {
                bs6Var = (bs6) identityHashMap.get(bw4Var);
            } else {
                bs6Var = null;
            }
            this.f = bs6Var;
            bw4 bw4Var2 = ex4Var.f;
            if (bw4Var2 != null) {
                bs6 bs6Var2 = (bs6) identityHashMap.get(bw4Var2);
            }
            bw4 bw4Var3 = ex4Var.g;
            if (bw4Var3 != null) {
                bs6 bs6Var3 = (bs6) identityHashMap.get(bw4Var3);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void r() {
        Bitmap bitmap = (Bitmap) this.c;
        RectF rectF = (RectF) this.d;
        Matrix matrix = (Matrix) this.f;
        BitmapShader bitmapShader = (BitmapShader) this.e;
        if (bitmapShader == null) {
            return;
        }
        float width = rectF.width() / bitmap.getWidth();
        float height = rectF.height() / bitmap.getHeight();
        matrix.reset();
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.preScale(width, height);
        bitmapShader.setLocalMatrix(matrix);
    }

    public final void s(xxb xxbVar) {
        js5 js5Var;
        wp wpVar = new wp(4);
        if (((js5) this.b).isEmpty()) {
            a(wpVar, (s37) this.e, xxbVar);
            if (!Objects.equals((s37) this.f, (s37) this.e)) {
                a(wpVar, (s37) this.f, xxbVar);
            }
            if (!Objects.equals((s37) this.d, (s37) this.e) && !Objects.equals((s37) this.d, (s37) this.f)) {
                a(wpVar, (s37) this.d, xxbVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((js5) this.b).size();
                js5Var = (js5) this.b;
                if (i >= size) {
                    break;
                }
                a(wpVar, (s37) js5Var.get(i), xxbVar);
                i++;
            }
            if (!js5Var.contains((s37) this.d)) {
                a(wpVar, (s37) this.d, xxbVar);
            }
        }
        this.c = wpVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            bw4 bw4Var = (bw4) list.get(i);
            bs6 bs6Var = (bs6) ((IdentityHashMap) this.c).get(bw4Var);
            if (bs6Var == null) {
                bs6Var = new bs6(bw4Var, (xw4) this.a);
            }
            identityHashMap.put(bw4Var, bs6Var);
            arrayList.add(bs6Var);
        }
        return arrayList;
    }

    public qp(int i, int i2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = new RectF();
        this.f = new Matrix();
        Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, i), Math.max(1, i2), Bitmap.Config.ARGB_8888);
        this.c = createBitmap;
        this.b = new Canvas(createBitmap);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
        this.e = bitmapShader;
        paint.setShader(bitmapShader);
        r();
    }

    public qp(mq6 mq6Var, MediaFormat mediaFormat, dr4 dr4Var, Surface surface, MediaCrypto mediaCrypto, gm6 gm6Var) {
        this.a = mq6Var;
        this.b = mediaFormat;
        this.c = dr4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = gm6Var;
    }

    public qp(zca zcaVar) {
        this.c = new hh6(this, (byte) 1);
        this.d = new hh6(this, (byte) 1);
        this.a = zcaVar;
    }
}
