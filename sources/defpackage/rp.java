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
public class rp {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public rp(byte b) {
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
                this.a = new ap3((byte) 7);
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
        int c = pyb.c(context, 2130968728);
        return new ColorStateList(new int[][]{pyb.b, pyb.d, pyb.c, pyb.f}, new int[]{pyb.b(context, 2130968726), mo2.k(c, i), mo2.k(c, i), i});
    }

    public static d47 e(t84 t84Var, rs5 rs5Var, d47 d47Var, kzb kzbVar) {
        Object l;
        int i;
        nzb y0 = t84Var.y0();
        int A = t84Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!t84Var.m() && !y0.p()) {
            i = y0.f(A, kzbVar, false).b(wjc.T(t84Var.k()) - kzbVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < rs5Var.size(); i3++) {
            d47 d47Var2 = (d47) rs5Var.get(i3);
            if (i(d47Var2, l, t84Var.m(), t84Var.k0(), t84Var.L(), i2)) {
                return d47Var2;
            }
        }
        if (!rs5Var.isEmpty() || d47Var == null || !i(d47Var, l, t84Var.m(), t84Var.k0(), t84Var.L(), i2)) {
            return null;
        }
        return d47Var;
    }

    public static LayerDrawable g(mk9 mk9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = mk9Var.g(context, 2131230846);
        Drawable g2 = mk9Var.g(context, 2131230847);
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

    public static boolean i(d47 d47Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = d47Var.a;
        int i4 = d47Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || d47Var.c != i2) {
            if (z || i4 != -1 || d47Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = ft3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = sp.b;
        }
        PorterDuff.Mode mode2 = sp.b;
        synchronized (sp.class) {
            h = mk9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(xp xpVar, d47 d47Var, nzb nzbVar) {
        if (d47Var != null) {
            if (nzbVar.b(d47Var.a) != -1) {
                xpVar.x(d47Var, nzbVar);
                return;
            }
            nzb nzbVar2 = (nzb) ((dg9) this.c).get(d47Var);
            if (nzbVar2 != null) {
                xpVar.x(d47Var, nzbVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((sh6) this.c);
        ((LocationManager) this.b).removeUpdates((sh6) this.d);
        this.f = null;
        this.e = null;
    }

    public final ms6 f(ms6 ms6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (ms6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ms6 ms6Var2 = (ms6) arrayList.get(i);
                if (ms6Var2 == ms6Var || (ms6Var2.a == ms6Var.a && ms6Var2.b == ms6Var.b)) {
                    return ms6Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return es.e(context, 2131099669);
        }
        if (i == 2131230849) {
            return es.e(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = pyb.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = pyb.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = pyb.e;
                iArr2[1] = pyb.c(context, 2130968727);
                iArr[2] = pyb.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = pyb.b;
                iArr2[0] = pyb.b(context, 2130968734);
                iArr[1] = pyb.e;
                iArr2[1] = pyb.c(context, 2130968727);
                iArr[2] = pyb.f;
                iArr2[2] = pyb.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, pyb.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, pyb.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return pyb.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return es.e(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return es.e(context, 2131099667);
                }
                if (i == 2131230841) {
                    return es.e(context, 2131099670);
                }
                return null;
            }
            return es.e(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = pl.P;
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
        ml4 ml4Var = (ml4) this.a;
        ml4Var.a();
        bundle.putString("gmp_app_id", ml4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((kk7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((kk7) this.b).a());
        kk7 kk7Var = (kk7) this.b;
        synchronized (kk7Var) {
            if (((String) kk7Var.e) == null) {
                kk7Var.f();
            }
            str2 = (String) kk7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        ml4 ml4Var2 = (ml4) this.a;
        ml4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(ml4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            ml4 ml4Var3 = (ml4) this.a;
            ml4Var3.a();
            bundle.putString("Goog-Api-Key", ml4Var3.c.a);
        }
        try {
            String str4 = ((xa0) Tasks.await(((ul4) ((vl4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((ul4) ((vl4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        vj5 vj5Var = (vj5) ((m39) this.e).get();
        mf3 mf3Var = (mf3) ((m39) this.d).get();
        if (vj5Var != null && mf3Var != null) {
            int a = ((gd3) vj5Var).a();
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (sh6) this.c);
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (sh6) this.d);
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            ef4.g(e3, true);
        }
        ax9 ax9Var = (ax9) this.e;
        if (ax9Var != null) {
            pl.r(ax9Var);
        }
        ax9 ax9Var2 = new ax9(this, (byte) 25);
        this.e = ax9Var2;
        pl.f3(ax9Var2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        ax9 ax9Var = (ax9) this.e;
        if (ax9Var != null) {
            pl.r(ax9Var);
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
                ofFloat.addUpdateListener(new ybb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new ybb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new ybb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(nx4 nx4Var, fx4 fx4Var) {
        ms6 ms6Var;
        if (nx4Var != null && nx4Var != ((nx4) this.b)) {
            this.b = nx4Var;
            ((ap3) this.a).c0(nx4Var, fx4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(nx4Var.h, identityHashMap);
            this.e = t(nx4Var.i, identityHashMap);
            this.c = identityHashMap;
            kw4 kw4Var = nx4Var.e;
            if (kw4Var != null) {
                ms6Var = (ms6) identityHashMap.get(kw4Var);
            } else {
                ms6Var = null;
            }
            this.f = ms6Var;
            kw4 kw4Var2 = nx4Var.f;
            if (kw4Var2 != null) {
                ms6 ms6Var2 = (ms6) identityHashMap.get(kw4Var2);
            }
            kw4 kw4Var3 = nx4Var.g;
            if (kw4Var3 != null) {
                ms6 ms6Var3 = (ms6) identityHashMap.get(kw4Var3);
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

    public final void s(nzb nzbVar) {
        rs5 rs5Var;
        xp xpVar = new xp(4);
        if (((rs5) this.b).isEmpty()) {
            a(xpVar, (d47) this.e, nzbVar);
            if (!Objects.equals((d47) this.f, (d47) this.e)) {
                a(xpVar, (d47) this.f, nzbVar);
            }
            if (!Objects.equals((d47) this.d, (d47) this.e) && !Objects.equals((d47) this.d, (d47) this.f)) {
                a(xpVar, (d47) this.d, nzbVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((rs5) this.b).size();
                rs5Var = (rs5) this.b;
                if (i >= size) {
                    break;
                }
                a(xpVar, (d47) rs5Var.get(i), nzbVar);
                i++;
            }
            if (!rs5Var.contains((d47) this.d)) {
                a(xpVar, (d47) this.d, nzbVar);
            }
        }
        this.c = xpVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            kw4 kw4Var = (kw4) list.get(i);
            ms6 ms6Var = (ms6) ((IdentityHashMap) this.c).get(kw4Var);
            if (ms6Var == null) {
                ms6Var = new ms6(kw4Var, (ap3) this.a);
            }
            identityHashMap.put(kw4Var, ms6Var);
            arrayList.add(ms6Var);
        }
        return arrayList;
    }

    public rp(int i, int i2) {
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

    public rp(yq6 yq6Var, MediaFormat mediaFormat, mr4 mr4Var, Surface surface, MediaCrypto mediaCrypto, rm6 rm6Var) {
        this.a = yq6Var;
        this.b = mediaFormat;
        this.c = mr4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = rm6Var;
    }

    public rp(gea geaVar) {
        this.c = new sh6(this, (byte) 1);
        this.d = new sh6(this, (byte) 1);
        this.a = geaVar;
    }
}
