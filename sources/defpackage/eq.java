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
public class eq {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public eq(byte b) {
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
                this.a = new pd3((byte) 9);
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
        int c = c1c.c(context, 2130968728);
        return new ColorStateList(new int[][]{c1c.b, c1c.d, c1c.c, c1c.f}, new int[]{c1c.b(context, 2130968726), hp2.k(c, i), hp2.k(c, i), i});
    }

    public static w57 e(o94 o94Var, wu5 wu5Var, w57 w57Var, x1c x1cVar) {
        Object l;
        int i;
        a2c y0 = o94Var.y0();
        int A = o94Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!o94Var.j() && !y0.p()) {
            i = y0.f(A, x1cVar, false).b(gmc.T(o94Var.n()) - x1cVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < wu5Var.size(); i3++) {
            w57 w57Var2 = (w57) wu5Var.get(i3);
            if (i(w57Var2, l, o94Var.j(), o94Var.k0(), o94Var.L(), i2)) {
                return w57Var2;
            }
        }
        if (!wu5Var.isEmpty() || w57Var == null || !i(w57Var, l, o94Var.j(), o94Var.k0(), o94Var.L(), i2)) {
            return null;
        }
        return w57Var;
    }

    public static LayerDrawable g(mm9 mm9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = mm9Var.g(context, 2131230846);
        Drawable g2 = mm9Var.g(context, 2131230847);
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

    public static boolean i(w57 w57Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = w57Var.a;
        int i4 = w57Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || w57Var.c != i2) {
            if (z || i4 != -1 || w57Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = zt3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = fq.b;
        }
        PorterDuff.Mode mode2 = fq.b;
        synchronized (fq.class) {
            h = mm9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kq kqVar, w57 w57Var, a2c a2cVar) {
        if (w57Var != null) {
            if (a2cVar.b(w57Var.a) != -1) {
                kqVar.w(w57Var, a2cVar);
                return;
            }
            a2c a2cVar2 = (a2c) ((ki9) this.c).get(w57Var);
            if (a2cVar2 != null) {
                kqVar.w(w57Var, a2cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((xj6) this.c);
        ((LocationManager) this.b).removeUpdates((xj6) this.d);
        this.f = null;
        this.e = null;
    }

    public final gu6 f(gu6 gu6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (gu6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                gu6 gu6Var2 = (gu6) arrayList.get(i);
                if (gu6Var2 == gu6Var || (gu6Var2.a == gu6Var.a && gu6Var2.b == gu6Var.b)) {
                    return gu6Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return td.e(context, 2131099669);
        }
        if (i == 2131230849) {
            return td.e(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = c1c.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = c1c.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = c1c.e;
                iArr2[1] = c1c.c(context, 2130968727);
                iArr[2] = c1c.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = c1c.b;
                iArr2[0] = c1c.b(context, 2130968734);
                iArr[1] = c1c.e;
                iArr2[1] = c1c.c(context, 2130968727);
                iArr[2] = c1c.f;
                iArr2[2] = c1c.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, c1c.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, c1c.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return c1c.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return td.e(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return td.e(context, 2131099667);
                }
                if (i == 2131230841) {
                    return td.e(context, 2131099670);
                }
                return null;
            }
            return td.e(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = bm.P;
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
        gm4 gm4Var = (gm4) this.a;
        gm4Var.a();
        bundle.putString("gmp_app_id", gm4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((gm7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((gm7) this.b).a());
        gm7 gm7Var = (gm7) this.b;
        synchronized (gm7Var) {
            if (((String) gm7Var.e) == null) {
                gm7Var.f();
            }
            str2 = (String) gm7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        gm4 gm4Var2 = (gm4) this.a;
        gm4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(gm4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            gm4 gm4Var3 = (gm4) this.a;
            gm4Var3.a();
            bundle.putString("Goog-Api-Key", gm4Var3.c.a);
        }
        try {
            String str4 = ((ib0) Tasks.await(((om4) ((pm4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((om4) ((pm4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        zl5 zl5Var = (zl5) ((x59) this.e).get();
        ig3 ig3Var = (ig3) ((x59) this.d).get();
        if (zl5Var != null && ig3Var != null) {
            int a = ((de3) zl5Var).a();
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
                bundle.putString("Firebase-Client", ig3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (xj6) this.c);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (xj6) this.d);
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            zf4.g(e3, true);
        }
        wea weaVar = (wea) this.e;
        if (weaVar != null) {
            bm.r(weaVar);
        }
        wea weaVar2 = new wea(this, (byte) 2);
        this.e = weaVar2;
        bm.g3(weaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        wea weaVar = (wea) this.e;
        if (weaVar != null) {
            bm.r(weaVar);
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
                ofFloat.addUpdateListener(new leb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new leb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new leb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(jy4 jy4Var, by4 by4Var) {
        gu6 gu6Var;
        if (jy4Var != null && jy4Var != ((jy4) this.b)) {
            this.b = jy4Var;
            ((pd3) this.a).P(jy4Var, by4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(jy4Var.h, identityHashMap);
            this.e = t(jy4Var.i, identityHashMap);
            this.c = identityHashMap;
            fx4 fx4Var = jy4Var.e;
            if (fx4Var != null) {
                gu6Var = (gu6) identityHashMap.get(fx4Var);
            } else {
                gu6Var = null;
            }
            this.f = gu6Var;
            fx4 fx4Var2 = jy4Var.f;
            if (fx4Var2 != null) {
                gu6 gu6Var2 = (gu6) identityHashMap.get(fx4Var2);
            }
            fx4 fx4Var3 = jy4Var.g;
            if (fx4Var3 != null) {
                gu6 gu6Var3 = (gu6) identityHashMap.get(fx4Var3);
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

    public final void s(a2c a2cVar) {
        wu5 wu5Var;
        kq kqVar = new kq(4);
        if (((wu5) this.b).isEmpty()) {
            a(kqVar, (w57) this.e, a2cVar);
            if (!Objects.equals((w57) this.f, (w57) this.e)) {
                a(kqVar, (w57) this.f, a2cVar);
            }
            if (!Objects.equals((w57) this.d, (w57) this.e) && !Objects.equals((w57) this.d, (w57) this.f)) {
                a(kqVar, (w57) this.d, a2cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((wu5) this.b).size();
                wu5Var = (wu5) this.b;
                if (i >= size) {
                    break;
                }
                a(kqVar, (w57) wu5Var.get(i), a2cVar);
                i++;
            }
            if (!wu5Var.contains((w57) this.d)) {
                a(kqVar, (w57) this.d, a2cVar);
            }
        }
        this.c = kqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            fx4 fx4Var = (fx4) list.get(i);
            gu6 gu6Var = (gu6) ((IdentityHashMap) this.c).get(fx4Var);
            if (gu6Var == null) {
                gu6Var = new gu6(fx4Var, (pd3) this.a);
            }
            identityHashMap.put(fx4Var, gu6Var);
            arrayList.add(gu6Var);
        }
        return arrayList;
    }

    public eq(int i, int i2) {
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

    public eq(dt6 dt6Var, MediaFormat mediaFormat, fs4 fs4Var, Surface surface, MediaCrypto mediaCrypto, xo6 xo6Var) {
        this.a = dt6Var;
        this.b = mediaFormat;
        this.c = fs4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = xo6Var;
    }

    public eq(jga jgaVar) {
        this.c = new xj6(this, (byte) 1);
        this.d = new xj6(this, (byte) 1);
        this.a = jgaVar;
    }
}
