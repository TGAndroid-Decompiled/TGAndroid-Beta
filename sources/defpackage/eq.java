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
                this.a = new ci4((byte) 4);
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
        int c = eub.c(context, 2130968728);
        return new ColorStateList(new int[][]{eub.b, eub.d, eub.c, eub.f}, new int[]{eub.b(context, 2130968726), co2.l(c, i), co2.l(c, i), i});
    }

    public static s17 e(v74 v74Var, kq5 kq5Var, s17 s17Var, zub zubVar) {
        Object l;
        int i;
        cvb y0 = v74Var.y0();
        int A = v74Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!v74Var.m() && !y0.p()) {
            i = y0.f(A, zubVar, false).b(ifc.T(v74Var.k()) - zubVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < kq5Var.size(); i3++) {
            s17 s17Var2 = (s17) kq5Var.get(i3);
            if (i(s17Var2, l, v74Var.m(), v74Var.k0(), v74Var.L(), i2)) {
                return s17Var2;
            }
        }
        if (!kq5Var.isEmpty() || s17Var == null || !i(s17Var, l, v74Var.m(), v74Var.k0(), v74Var.L(), i2)) {
            return null;
        }
        return s17Var;
    }

    public static LayerDrawable g(pg9 pg9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = pg9Var.g(context, 2131230846);
        Drawable g2 = pg9Var.g(context, 2131230847);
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

    public static boolean i(s17 s17Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = s17Var.a;
        int i4 = s17Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || s17Var.c != i2) {
            if (z || i4 != -1 || s17Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = js3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = fq.b;
        }
        PorterDuff.Mode mode2 = fq.b;
        synchronized (fq.class) {
            h = pg9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kq kqVar, s17 s17Var, cvb cvbVar) {
        if (s17Var != null) {
            if (cvbVar.b(s17Var.a) != -1) {
                kqVar.x(s17Var, cvbVar);
                return;
            }
            cvb cvbVar2 = (cvb) ((gc9) this.c).get(s17Var);
            if (cvbVar2 != null) {
                kqVar.x(s17Var, cvbVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((ff6) this.c);
        ((LocationManager) this.b).removeUpdates((ff6) this.d);
        this.f = null;
        this.e = null;
    }

    public final bq6 f(bq6 bq6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (bq6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                bq6 bq6Var2 = (bq6) arrayList.get(i);
                if (bq6Var2 == bq6Var || (bq6Var2.a == bq6Var.a && bq6Var2.b == bq6Var.b)) {
                    return bq6Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return rs.e(context, 2131099669);
        }
        if (i == 2131230849) {
            return rs.e(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = eub.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = eub.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = eub.e;
                iArr2[1] = eub.c(context, 2130968727);
                iArr[2] = eub.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = eub.b;
                iArr2[0] = eub.b(context, 2130968734);
                iArr[1] = eub.e;
                iArr2[1] = eub.c(context, 2130968727);
                iArr[2] = eub.f;
                iArr2[2] = eub.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, eub.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, eub.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return eub.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return rs.e(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return rs.e(context, 2131099667);
                }
                if (i == 2131230841) {
                    return rs.e(context, 2131099670);
                }
                return null;
            }
            return rs.e(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = hm.P;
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
        oj4 oj4Var = (oj4) this.a;
        oj4Var.a();
        bundle.putString("gmp_app_id", oj4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((xh7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((xh7) this.b).a());
        xh7 xh7Var = (xh7) this.b;
        synchronized (xh7Var) {
            if (((String) xh7Var.e) == null) {
                xh7Var.f();
            }
            str2 = (String) xh7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        oj4 oj4Var2 = (oj4) this.a;
        oj4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(oj4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            oj4 oj4Var3 = (oj4) this.a;
            oj4Var3.a();
            bundle.putString("Goog-Api-Key", oj4Var3.c.a);
        }
        try {
            String str4 = ((za0) Tasks.await(((wj4) ((xj4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((wj4) ((xj4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        lh5 lh5Var = (lh5) ((kz8) this.e).get();
        ve3 ve3Var = (ve3) ((kz8) this.d).get();
        if (lh5Var != null && ve3Var != null) {
            int a = ((pc3) lh5Var).a();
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
                bundle.putString("Firebase-Client", ve3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (ff6) this.c);
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (ff6) this.d);
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            fd4.g(e3, true);
        }
        xy9 xy9Var = (xy9) this.e;
        if (xy9Var != null) {
            hm.r(xy9Var);
        }
        xy9 xy9Var2 = new xy9(this, (byte) 18);
        this.e = xy9Var2;
        hm.d3(xy9Var2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        xy9 xy9Var = (xy9) this.e;
        if (xy9Var != null) {
            hm.r(xy9Var);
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
                ofFloat.addUpdateListener(new o7b(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new o7b(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new o7b(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(nv4 nv4Var, fv4 fv4Var) {
        bq6 bq6Var;
        if (nv4Var != null && nv4Var != ((nv4) this.b)) {
            this.b = nv4Var;
            ((ci4) this.a).Z(nv4Var, fv4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(nv4Var.h, identityHashMap);
            this.e = t(nv4Var.i, identityHashMap);
            this.c = identityHashMap;
            lu4 lu4Var = nv4Var.e;
            if (lu4Var != null) {
                bq6Var = (bq6) identityHashMap.get(lu4Var);
            } else {
                bq6Var = null;
            }
            this.f = bq6Var;
            lu4 lu4Var2 = nv4Var.f;
            if (lu4Var2 != null) {
                bq6 bq6Var2 = (bq6) identityHashMap.get(lu4Var2);
            }
            lu4 lu4Var3 = nv4Var.g;
            if (lu4Var3 != null) {
                bq6 bq6Var3 = (bq6) identityHashMap.get(lu4Var3);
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

    public final void s(cvb cvbVar) {
        kq5 kq5Var;
        kq kqVar = new kq(4);
        if (((kq5) this.b).isEmpty()) {
            a(kqVar, (s17) this.e, cvbVar);
            if (!Objects.equals((s17) this.f, (s17) this.e)) {
                a(kqVar, (s17) this.f, cvbVar);
            }
            if (!Objects.equals((s17) this.d, (s17) this.e) && !Objects.equals((s17) this.d, (s17) this.f)) {
                a(kqVar, (s17) this.d, cvbVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((kq5) this.b).size();
                kq5Var = (kq5) this.b;
                if (i >= size) {
                    break;
                }
                a(kqVar, (s17) kq5Var.get(i), cvbVar);
                i++;
            }
            if (!kq5Var.contains((s17) this.d)) {
                a(kqVar, (s17) this.d, cvbVar);
            }
        }
        this.c = kqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            lu4 lu4Var = (lu4) list.get(i);
            bq6 bq6Var = (bq6) ((IdentityHashMap) this.c).get(lu4Var);
            if (bq6Var == null) {
                bq6Var = new bq6(lu4Var, (ci4) this.a);
            }
            identityHashMap.put(lu4Var, bq6Var);
            arrayList.add(bq6Var);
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

    public eq(lo6 lo6Var, MediaFormat mediaFormat, np4 np4Var, Surface surface, MediaCrypto mediaCrypto, fk6 fk6Var) {
        this.a = lo6Var;
        this.b = mediaFormat;
        this.c = np4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = fk6Var;
    }

    public eq(faa faaVar) {
        this.c = new ff6(this, (byte) 1);
        this.d = new ff6(this, (byte) 1);
        this.a = faaVar;
    }
}
