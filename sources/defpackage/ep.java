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
public class ep {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ep(byte b) {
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
                this.a = new zh4((byte) 4);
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
        int c = zub.c(context, 2130968728);
        return new ColorStateList(new int[][]{zub.b, zub.d, zub.c, zub.f}, new int[]{zub.b(context, 2130968726), fn2.k(c, i), fn2.k(c, i), i});
    }

    public static a27 e(d74 d74Var, sq5 sq5Var, a27 a27Var, uvb uvbVar) {
        Object l;
        int i;
        xvb y0 = d74Var.y0();
        int A = d74Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!d74Var.m() && !y0.p()) {
            i = y0.f(A, uvbVar, false).b(egc.T(d74Var.k()) - uvbVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < sq5Var.size(); i3++) {
            a27 a27Var2 = (a27) sq5Var.get(i3);
            if (i(a27Var2, l, d74Var.m(), d74Var.k0(), d74Var.L(), i2)) {
                return a27Var2;
            }
        }
        if (!sq5Var.isEmpty() || a27Var == null || !i(a27Var, l, d74Var.m(), d74Var.k0(), d74Var.L(), i2)) {
            return null;
        }
        return a27Var;
    }

    public static LayerDrawable g(mh9 mh9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = mh9Var.g(context, 2131230846);
        Drawable g2 = mh9Var.g(context, 2131230847);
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

    public static boolean i(a27 a27Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = a27Var.a;
        int i4 = a27Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || a27Var.c != i2) {
            if (z || i4 != -1 || a27Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = pr3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = fp.b;
        }
        PorterDuff.Mode mode2 = fp.b;
        synchronized (fp.class) {
            h = mh9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kp kpVar, a27 a27Var, xvb xvbVar) {
        if (a27Var != null) {
            if (xvbVar.b(a27Var.a) != -1) {
                kpVar.x(a27Var, xvbVar);
                return;
            }
            xvb xvbVar2 = (xvb) ((dd9) this.c).get(a27Var);
            if (xvbVar2 != null) {
                kpVar.x(a27Var, xvbVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((pf6) this.c);
        ((LocationManager) this.b).removeUpdates((pf6) this.d);
        this.f = null;
        this.e = null;
    }

    public final kq6 f(kq6 kq6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (kq6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                kq6 kq6Var2 = (kq6) arrayList.get(i);
                if (kq6Var2 == kq6Var || (kq6Var2.a == kq6Var.a && kq6Var2.b == kq6Var.b)) {
                    return kq6Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return rr.e(context, 2131099669);
        }
        if (i == 2131230849) {
            return rr.e(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = zub.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = zub.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = zub.e;
                iArr2[1] = zub.c(context, 2130968727);
                iArr[2] = zub.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = zub.b;
                iArr2[0] = zub.b(context, 2130968734);
                iArr[1] = zub.e;
                iArr2[1] = zub.c(context, 2130968727);
                iArr[2] = zub.f;
                iArr2[2] = zub.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, zub.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, zub.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return zub.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return rr.e(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return rr.e(context, 2131099667);
                }
                if (i == 2131230841) {
                    return rr.e(context, 2131099670);
                }
                return null;
            }
            return rr.e(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = hl.P;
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
        mj4 mj4Var = (mj4) this.a;
        mj4Var.a();
        bundle.putString("gmp_app_id", mj4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((ei7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((ei7) this.b).a());
        ei7 ei7Var = (ei7) this.b;
        synchronized (ei7Var) {
            if (((String) ei7Var.e) == null) {
                ei7Var.f();
            }
            str2 = (String) ei7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        mj4 mj4Var2 = (mj4) this.a;
        mj4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(mj4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            mj4 mj4Var3 = (mj4) this.a;
            mj4Var3.a();
            bundle.putString("Goog-Api-Key", mj4Var3.c.a);
        }
        try {
            String str4 = ((z90) Tasks.await(((uj4) ((vj4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((uj4) ((vj4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        uh5 uh5Var = (uh5) ((k09) this.e).get();
        yd3 yd3Var = (yd3) ((k09) this.d).get();
        if (uh5Var != null && yd3Var != null) {
            int a = ((tb3) uh5Var).a();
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
                bundle.putString("Firebase-Client", yd3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (pf6) this.c);
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (pf6) this.d);
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            ed4.g(e3, true);
        }
        q0a q0aVar = (q0a) this.e;
        if (q0aVar != null) {
            hl.r(q0aVar);
        }
        q0a q0aVar2 = new q0a(this, (byte) 17);
        this.e = q0aVar2;
        hl.e3(q0aVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        q0a q0aVar = (q0a) this.e;
        if (q0aVar != null) {
            hl.r(q0aVar);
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
                ofFloat.addUpdateListener(new o8b(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new o8b(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new o8b(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(nv4 nv4Var, fv4 fv4Var) {
        kq6 kq6Var;
        if (nv4Var != null && nv4Var != ((nv4) this.b)) {
            this.b = nv4Var;
            ((zh4) this.a).Z(nv4Var, fv4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(nv4Var.h, identityHashMap);
            this.e = t(nv4Var.i, identityHashMap);
            this.c = identityHashMap;
            lu4 lu4Var = nv4Var.e;
            if (lu4Var != null) {
                kq6Var = (kq6) identityHashMap.get(lu4Var);
            } else {
                kq6Var = null;
            }
            this.f = kq6Var;
            lu4 lu4Var2 = nv4Var.f;
            if (lu4Var2 != null) {
                kq6 kq6Var2 = (kq6) identityHashMap.get(lu4Var2);
            }
            lu4 lu4Var3 = nv4Var.g;
            if (lu4Var3 != null) {
                kq6 kq6Var3 = (kq6) identityHashMap.get(lu4Var3);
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

    public final void s(xvb xvbVar) {
        sq5 sq5Var;
        kp kpVar = new kp(4);
        if (((sq5) this.b).isEmpty()) {
            a(kpVar, (a27) this.e, xvbVar);
            if (!Objects.equals((a27) this.f, (a27) this.e)) {
                a(kpVar, (a27) this.f, xvbVar);
            }
            if (!Objects.equals((a27) this.d, (a27) this.e) && !Objects.equals((a27) this.d, (a27) this.f)) {
                a(kpVar, (a27) this.d, xvbVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((sq5) this.b).size();
                sq5Var = (sq5) this.b;
                if (i >= size) {
                    break;
                }
                a(kpVar, (a27) sq5Var.get(i), xvbVar);
                i++;
            }
            if (!sq5Var.contains((a27) this.d)) {
                a(kpVar, (a27) this.d, xvbVar);
            }
        }
        this.c = kpVar.d(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            lu4 lu4Var = (lu4) list.get(i);
            kq6 kq6Var = (kq6) ((IdentityHashMap) this.c).get(lu4Var);
            if (kq6Var == null) {
                kq6Var = new kq6(lu4Var, (zh4) this.a);
            }
            identityHashMap.put(lu4Var, kq6Var);
            arrayList.add(kq6Var);
        }
        return arrayList;
    }

    public ep(int i, int i2) {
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

    public ep(uo6 uo6Var, MediaFormat mediaFormat, np4 np4Var, Surface surface, MediaCrypto mediaCrypto, ok6 ok6Var) {
        this.a = uo6Var;
        this.b = mediaFormat;
        this.c = np4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = ok6Var;
    }

    public ep(gba gbaVar) {
        this.c = new pf6(this, (byte) 1);
        this.d = new pf6(this, (byte) 1);
        this.a = gbaVar;
    }
}
