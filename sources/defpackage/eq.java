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
        int c = l1c.c(context, 2130968728);
        return new ColorStateList(new int[][]{l1c.b, l1c.d, l1c.c, l1c.f}, new int[]{l1c.b(context, 2130968726), hp2.k(c, i), hp2.k(c, i), i});
    }

    public static a67 e(r94 r94Var, zu5 zu5Var, a67 a67Var, g2c g2cVar) {
        Object l;
        int i;
        j2c y0 = r94Var.y0();
        int A = r94Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!r94Var.j() && !y0.p()) {
            i = y0.f(A, g2cVar, false).b(pmc.T(r94Var.n()) - g2cVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < zu5Var.size(); i3++) {
            a67 a67Var2 = (a67) zu5Var.get(i3);
            if (i(a67Var2, l, r94Var.j(), r94Var.k0(), r94Var.L(), i2)) {
                return a67Var2;
            }
        }
        if (!zu5Var.isEmpty() || a67Var == null || !i(a67Var, l, r94Var.j(), r94Var.k0(), r94Var.L(), i2)) {
            return null;
        }
        return a67Var;
    }

    public static LayerDrawable g(qm9 qm9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = qm9Var.g(context, 2131230846);
        Drawable g2 = qm9Var.g(context, 2131230847);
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

    public static boolean i(a67 a67Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = a67Var.a;
        int i4 = a67Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || a67Var.c != i2) {
            if (z || i4 != -1 || a67Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = cu3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = fq.b;
        }
        PorterDuff.Mode mode2 = fq.b;
        synchronized (fq.class) {
            h = qm9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kq kqVar, a67 a67Var, j2c j2cVar) {
        if (a67Var != null) {
            if (j2cVar.b(a67Var.a) != -1) {
                kqVar.w(a67Var, j2cVar);
                return;
            }
            j2c j2cVar2 = (j2c) ((oi9) this.c).get(a67Var);
            if (j2cVar2 != null) {
                kqVar.w(a67Var, j2cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((ak6) this.c);
        ((LocationManager) this.b).removeUpdates((ak6) this.d);
        this.f = null;
        this.e = null;
    }

    public final ju6 f(ju6 ju6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (ju6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ju6 ju6Var2 = (ju6) arrayList.get(i);
                if (ju6Var2 == ju6Var || (ju6Var2.a == ju6Var.a && ju6Var2.b == ju6Var.b)) {
                    return ju6Var2;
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
            ColorStateList d = l1c.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = l1c.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = l1c.e;
                iArr2[1] = l1c.c(context, 2130968727);
                iArr[2] = l1c.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = l1c.b;
                iArr2[0] = l1c.b(context, 2130968734);
                iArr[1] = l1c.e;
                iArr2[1] = l1c.c(context, 2130968727);
                iArr[2] = l1c.f;
                iArr2[2] = l1c.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, l1c.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, l1c.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return l1c.d(context, 2130968729);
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
        jm4 jm4Var = (jm4) this.a;
        jm4Var.a();
        bundle.putString("gmp_app_id", jm4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((km7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((km7) this.b).a());
        km7 km7Var = (km7) this.b;
        synchronized (km7Var) {
            if (((String) km7Var.e) == null) {
                km7Var.f();
            }
            str2 = (String) km7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        jm4 jm4Var2 = (jm4) this.a;
        jm4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(jm4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            jm4 jm4Var3 = (jm4) this.a;
            jm4Var3.a();
            bundle.putString("Goog-Api-Key", jm4Var3.c.a);
        }
        try {
            String str4 = ((ib0) Tasks.await(((rm4) ((sm4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((rm4) ((sm4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        cm5 cm5Var = (cm5) ((b69) this.e).get();
        ig3 ig3Var = (ig3) ((b69) this.d).get();
        if (cm5Var != null && ig3Var != null) {
            int a = ((de3) cm5Var).a();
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (ak6) this.c);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (ak6) this.d);
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            cg4.g(e3, true);
        }
        afa afaVar = (afa) this.e;
        if (afaVar != null) {
            bm.r(afaVar);
        }
        afa afaVar2 = new afa(this, (byte) 2);
        this.e = afaVar2;
        bm.g3(afaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        afa afaVar = (afa) this.e;
        if (afaVar != null) {
            bm.r(afaVar);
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
                ofFloat.addUpdateListener(new peb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new peb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new peb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(my4 my4Var, ey4 ey4Var) {
        ju6 ju6Var;
        if (my4Var != null && my4Var != ((my4) this.b)) {
            this.b = my4Var;
            ((pd3) this.a).P(my4Var, ey4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(my4Var.h, identityHashMap);
            this.e = t(my4Var.i, identityHashMap);
            this.c = identityHashMap;
            ix4 ix4Var = my4Var.e;
            if (ix4Var != null) {
                ju6Var = (ju6) identityHashMap.get(ix4Var);
            } else {
                ju6Var = null;
            }
            this.f = ju6Var;
            ix4 ix4Var2 = my4Var.f;
            if (ix4Var2 != null) {
                ju6 ju6Var2 = (ju6) identityHashMap.get(ix4Var2);
            }
            ix4 ix4Var3 = my4Var.g;
            if (ix4Var3 != null) {
                ju6 ju6Var3 = (ju6) identityHashMap.get(ix4Var3);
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

    public final void s(j2c j2cVar) {
        zu5 zu5Var;
        kq kqVar = new kq(4);
        if (((zu5) this.b).isEmpty()) {
            a(kqVar, (a67) this.e, j2cVar);
            if (!Objects.equals((a67) this.f, (a67) this.e)) {
                a(kqVar, (a67) this.f, j2cVar);
            }
            if (!Objects.equals((a67) this.d, (a67) this.e) && !Objects.equals((a67) this.d, (a67) this.f)) {
                a(kqVar, (a67) this.d, j2cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((zu5) this.b).size();
                zu5Var = (zu5) this.b;
                if (i >= size) {
                    break;
                }
                a(kqVar, (a67) zu5Var.get(i), j2cVar);
                i++;
            }
            if (!zu5Var.contains((a67) this.d)) {
                a(kqVar, (a67) this.d, j2cVar);
            }
        }
        this.c = kqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ix4 ix4Var = (ix4) list.get(i);
            ju6 ju6Var = (ju6) ((IdentityHashMap) this.c).get(ix4Var);
            if (ju6Var == null) {
                ju6Var = new ju6(ix4Var, (pd3) this.a);
            }
            identityHashMap.put(ix4Var, ju6Var);
            arrayList.add(ju6Var);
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

    public eq(gt6 gt6Var, MediaFormat mediaFormat, is4 is4Var, Surface surface, MediaCrypto mediaCrypto, ap6 ap6Var) {
        this.a = gt6Var;
        this.b = mediaFormat;
        this.c = is4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = ap6Var;
    }

    public eq(nga ngaVar) {
        this.c = new ak6(this, (byte) 1);
        this.d = new ak6(this, (byte) 1);
        this.a = ngaVar;
    }
}
