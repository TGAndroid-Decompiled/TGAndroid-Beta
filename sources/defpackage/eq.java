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
        int c = n1c.c(context, 2130968728);
        return new ColorStateList(new int[][]{n1c.b, n1c.d, n1c.c, n1c.f}, new int[]{n1c.b(context, 2130968726), hp2.k(c, i), hp2.k(c, i), i});
    }

    public static c67 e(r94 r94Var, bv5 bv5Var, c67 c67Var, i2c i2cVar) {
        Object l;
        int i;
        l2c y0 = r94Var.y0();
        int A = r94Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!r94Var.j() && !y0.p()) {
            i = y0.f(A, i2cVar, false).b(smc.T(r94Var.n()) - i2cVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < bv5Var.size(); i3++) {
            c67 c67Var2 = (c67) bv5Var.get(i3);
            if (i(c67Var2, l, r94Var.j(), r94Var.k0(), r94Var.L(), i2)) {
                return c67Var2;
            }
        }
        if (!bv5Var.isEmpty() || c67Var == null || !i(c67Var, l, r94Var.j(), r94Var.k0(), r94Var.L(), i2)) {
            return null;
        }
        return c67Var;
    }

    public static LayerDrawable g(sm9 sm9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = sm9Var.g(context, 2131230846);
        Drawable g2 = sm9Var.g(context, 2131230847);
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

    public static boolean i(c67 c67Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = c67Var.a;
        int i4 = c67Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || c67Var.c != i2) {
            if (z || i4 != -1 || c67Var.e != i3) {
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
            h = sm9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kq kqVar, c67 c67Var, l2c l2cVar) {
        if (c67Var != null) {
            if (l2cVar.b(c67Var.a) != -1) {
                kqVar.w(c67Var, l2cVar);
                return;
            }
            l2c l2cVar2 = (l2c) ((qi9) this.c).get(c67Var);
            if (l2cVar2 != null) {
                kqVar.w(c67Var, l2cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((ck6) this.c);
        ((LocationManager) this.b).removeUpdates((ck6) this.d);
        this.f = null;
        this.e = null;
    }

    public final lu6 f(lu6 lu6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (lu6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                lu6 lu6Var2 = (lu6) arrayList.get(i);
                if (lu6Var2 == lu6Var || (lu6Var2.a == lu6Var.a && lu6Var2.b == lu6Var.b)) {
                    return lu6Var2;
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
            ColorStateList d = n1c.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = n1c.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = n1c.e;
                iArr2[1] = n1c.c(context, 2130968727);
                iArr[2] = n1c.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = n1c.b;
                iArr2[0] = n1c.b(context, 2130968734);
                iArr[1] = n1c.e;
                iArr2[1] = n1c.c(context, 2130968727);
                iArr[2] = n1c.f;
                iArr2[2] = n1c.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, n1c.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, n1c.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return n1c.d(context, 2130968729);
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
        bundle.putString("gmsv", Integer.toString(((mm7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((mm7) this.b).a());
        mm7 mm7Var = (mm7) this.b;
        synchronized (mm7Var) {
            if (((String) mm7Var.e) == null) {
                mm7Var.f();
            }
            str2 = (String) mm7Var.e;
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
        em5 em5Var = (em5) ((d69) this.e).get();
        ig3 ig3Var = (ig3) ((d69) this.d).get();
        if (em5Var != null && ig3Var != null) {
            int a = ((de3) em5Var).a();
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (ck6) this.c);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (ck6) this.d);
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
        bfa bfaVar = (bfa) this.e;
        if (bfaVar != null) {
            bm.r(bfaVar);
        }
        bfa bfaVar2 = new bfa(this, (byte) 3);
        this.e = bfaVar2;
        bm.g3(bfaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        bfa bfaVar = (bfa) this.e;
        if (bfaVar != null) {
            bm.r(bfaVar);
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
                ofFloat.addUpdateListener(new reb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new reb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new reb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(oy4 oy4Var, gy4 gy4Var) {
        lu6 lu6Var;
        if (oy4Var != null && oy4Var != ((oy4) this.b)) {
            this.b = oy4Var;
            ((pd3) this.a).P(oy4Var, gy4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(oy4Var.h, identityHashMap);
            this.e = t(oy4Var.i, identityHashMap);
            this.c = identityHashMap;
            kx4 kx4Var = oy4Var.e;
            if (kx4Var != null) {
                lu6Var = (lu6) identityHashMap.get(kx4Var);
            } else {
                lu6Var = null;
            }
            this.f = lu6Var;
            kx4 kx4Var2 = oy4Var.f;
            if (kx4Var2 != null) {
                lu6 lu6Var2 = (lu6) identityHashMap.get(kx4Var2);
            }
            kx4 kx4Var3 = oy4Var.g;
            if (kx4Var3 != null) {
                lu6 lu6Var3 = (lu6) identityHashMap.get(kx4Var3);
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

    public final void s(l2c l2cVar) {
        bv5 bv5Var;
        kq kqVar = new kq(4);
        if (((bv5) this.b).isEmpty()) {
            a(kqVar, (c67) this.e, l2cVar);
            if (!Objects.equals((c67) this.f, (c67) this.e)) {
                a(kqVar, (c67) this.f, l2cVar);
            }
            if (!Objects.equals((c67) this.d, (c67) this.e) && !Objects.equals((c67) this.d, (c67) this.f)) {
                a(kqVar, (c67) this.d, l2cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((bv5) this.b).size();
                bv5Var = (bv5) this.b;
                if (i >= size) {
                    break;
                }
                a(kqVar, (c67) bv5Var.get(i), l2cVar);
                i++;
            }
            if (!bv5Var.contains((c67) this.d)) {
                a(kqVar, (c67) this.d, l2cVar);
            }
        }
        this.c = kqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            kx4 kx4Var = (kx4) list.get(i);
            lu6 lu6Var = (lu6) ((IdentityHashMap) this.c).get(kx4Var);
            if (lu6Var == null) {
                lu6Var = new lu6(kx4Var, (pd3) this.a);
            }
            identityHashMap.put(kx4Var, lu6Var);
            arrayList.add(lu6Var);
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

    public eq(it6 it6Var, MediaFormat mediaFormat, is4 is4Var, Surface surface, MediaCrypto mediaCrypto, cp6 cp6Var) {
        this.a = it6Var;
        this.b = mediaFormat;
        this.c = is4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = cp6Var;
    }

    public eq(pga pgaVar) {
        this.c = new ck6(this, (byte) 1);
        this.d = new ck6(this, (byte) 1);
        this.a = pgaVar;
    }
}
