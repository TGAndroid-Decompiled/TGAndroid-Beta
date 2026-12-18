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
public class fq {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public fq(byte b) {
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
                this.a = new br4((byte) 2);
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
        int c = s9c.c(context, 2130968728);
        return new ColorStateList(new int[][]{s9c.b, s9c.d, s9c.c, s9c.f}, new int[]{s9c.b(context, 2130968726), lq2.k(c, i), lq2.k(c, i), i});
    }

    public static sb7 e(vc4 vc4Var, uz5 uz5Var, sb7 sb7Var, rac racVar) {
        Object l;
        int i;
        uac y0 = vc4Var.y0();
        int A = vc4Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!vc4Var.m() && !y0.p()) {
            i = y0.f(A, racVar, false).b(ovc.X(vc4Var.k()) - racVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < uz5Var.size(); i3++) {
            sb7 sb7Var2 = (sb7) uz5Var.get(i3);
            if (i(sb7Var2, l, vc4Var.m(), vc4Var.k0(), vc4Var.L(), i2)) {
                return sb7Var2;
            }
        }
        if (!uz5Var.isEmpty() || sb7Var == null || !i(sb7Var, l, vc4Var.m(), vc4Var.k0(), vc4Var.L(), i2)) {
            return null;
        }
        return sb7Var;
    }

    public static LayerDrawable g(qt9 qt9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = qt9Var.g(context, 2131230846);
        Drawable g2 = qt9Var.g(context, 2131230847);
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

    public static boolean i(sb7 sb7Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = sb7Var.a;
        int i4 = sb7Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || sb7Var.c != i2) {
            if (z || i4 != -1 || sb7Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = sw3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = gq.b;
        }
        PorterDuff.Mode mode2 = gq.b;
        synchronized (gq.class) {
            h = qt9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(lq lqVar, sb7 sb7Var, uac uacVar) {
        if (sb7Var != null) {
            if (uacVar.b(sb7Var.a) != -1) {
                lqVar.x(sb7Var, uacVar);
                return;
            }
            uac uacVar2 = (uac) ((mp9) this.c).get(sb7Var);
            if (uacVar2 != null) {
                lqVar.x(sb7Var, uacVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((hp6) this.c);
        ((LocationManager) this.b).removeUpdates((hp6) this.d);
        this.f = null;
        this.e = null;
    }

    public final f07 f(f07 f07Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (f07Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                f07 f07Var2 = (f07) arrayList.get(i);
                if (f07Var2 == f07Var || (f07Var2.a == f07Var.a && f07Var2.b == f07Var.b)) {
                    return f07Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return ud.g(context, 2131099669);
        }
        if (i == 2131230849) {
            return ud.g(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = s9c.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = s9c.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = s9c.e;
                iArr2[1] = s9c.c(context, 2130968727);
                iArr[2] = s9c.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = s9c.b;
                iArr2[0] = s9c.b(context, 2130968734);
                iArr[1] = s9c.e;
                iArr2[1] = s9c.c(context, 2130968727);
                iArr[2] = s9c.f;
                iArr2[2] = s9c.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, s9c.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, s9c.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return s9c.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return ud.g(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return ud.g(context, 2131099667);
                }
                if (i == 2131230841) {
                    return ud.g(context, 2131099670);
                }
                return null;
            }
            return ud.g(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = cm.P;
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
        aq4 aq4Var = (aq4) this.a;
        aq4Var.a();
        bundle.putString("gmp_app_id", aq4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((ds7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((ds7) this.b).a());
        ds7 ds7Var = (ds7) this.b;
        synchronized (ds7Var) {
            if (((String) ds7Var.e) == null) {
                ds7Var.f();
            }
            str2 = (String) ds7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        aq4 aq4Var2 = (aq4) this.a;
        aq4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(aq4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            aq4 aq4Var3 = (aq4) this.a;
            aq4Var3.a();
            bundle.putString("Goog-Api-Key", aq4Var3.c.a);
        }
        try {
            String str4 = ((tb0) Tasks.await(((iq4) ((jq4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((iq4) ((jq4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        wq5 wq5Var = (wq5) ((vc9) this.e).get();
        gi3 gi3Var = (gi3) ((vc9) this.d).get();
        if (wq5Var != null && gi3Var != null) {
            int a = ((yf3) wq5Var).a();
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
                bundle.putString("Firebase-Client", gi3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (hp6) this.c);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (hp6) this.d);
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            pj4.g(e3, true);
        }
        cla claVar = (cla) this.e;
        if (claVar != null) {
            cm.r(claVar);
        }
        cla claVar2 = new cla(this, (byte) 4);
        this.e = claVar2;
        cm.g3(claVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        cla claVar = (cla) this.e;
        if (claVar != null) {
            cm.r(claVar);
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
                ofFloat.addUpdateListener(new kmb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new kmb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new kmb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(p25 p25Var, h25 h25Var) {
        f07 f07Var;
        if (p25Var != null && p25Var != ((p25) this.b)) {
            this.b = p25Var;
            ((br4) this.a).D(p25Var, h25Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(p25Var.h, identityHashMap);
            this.e = t(p25Var.i, identityHashMap);
            this.c = identityHashMap;
            n15 n15Var = p25Var.e;
            if (n15Var != null) {
                f07Var = (f07) identityHashMap.get(n15Var);
            } else {
                f07Var = null;
            }
            this.f = f07Var;
            n15 n15Var2 = p25Var.f;
            if (n15Var2 != null) {
                f07 f07Var2 = (f07) identityHashMap.get(n15Var2);
            }
            n15 n15Var3 = p25Var.g;
            if (n15Var3 != null) {
                f07 f07Var3 = (f07) identityHashMap.get(n15Var3);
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

    public final void s(uac uacVar) {
        uz5 uz5Var;
        lq lqVar = new lq(4);
        if (((uz5) this.b).isEmpty()) {
            a(lqVar, (sb7) this.e, uacVar);
            if (!Objects.equals((sb7) this.f, (sb7) this.e)) {
                a(lqVar, (sb7) this.f, uacVar);
            }
            if (!Objects.equals((sb7) this.d, (sb7) this.e) && !Objects.equals((sb7) this.d, (sb7) this.f)) {
                a(lqVar, (sb7) this.d, uacVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((uz5) this.b).size();
                uz5Var = (uz5) this.b;
                if (i >= size) {
                    break;
                }
                a(lqVar, (sb7) uz5Var.get(i), uacVar);
                i++;
            }
            if (!uz5Var.contains((sb7) this.d)) {
                a(lqVar, (sb7) this.d, uacVar);
            }
        }
        this.c = lqVar.d(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            n15 n15Var = (n15) list.get(i);
            f07 f07Var = (f07) ((IdentityHashMap) this.c).get(n15Var);
            if (f07Var == null) {
                f07Var = new f07(n15Var, (br4) this.a);
            }
            identityHashMap.put(n15Var, f07Var);
            arrayList.add(f07Var);
        }
        return arrayList;
    }

    public fq(int i, int i2) {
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

    public fq(dz6 dz6Var, MediaFormat mediaFormat, ew4 ew4Var, Surface surface, MediaCrypto mediaCrypto, iu6 iu6Var) {
        this.a = dz6Var;
        this.b = mediaFormat;
        this.c = ew4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = iu6Var;
    }

    public fq(joa joaVar) {
        this.c = new hp6(this, (byte) 1);
        this.d = new hp6(this, (byte) 1);
        this.a = joaVar;
    }
}
