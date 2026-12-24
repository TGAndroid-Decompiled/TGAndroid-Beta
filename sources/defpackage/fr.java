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
import android.widget.TextView;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.a;
public class fr implements hg4 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public fr(byte b) {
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
            case 5:
                this.a = new up4((byte) 4);
                this.c = new IdentityHashMap();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 9:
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
        int c = ubc.c(context, 2130968728);
        return new ColorStateList(new int[][]{ubc.b, ubc.d, ubc.c, ubc.f}, new int[]{ubc.b(context, 2130968726), or2.l(c, i), or2.l(c, i), i});
    }

    public static fd7 e(ae4 ae4Var, b16 b16Var, fd7 fd7Var, tcc tccVar) {
        Object l;
        int i;
        wcc y0 = ae4Var.y0();
        int A = ae4Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!ae4Var.m() && !y0.p()) {
            i = y0.f(A, tccVar, false).b(ayc.X(ae4Var.k()) - tccVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < b16Var.size(); i3++) {
            fd7 fd7Var2 = (fd7) b16Var.get(i3);
            if (i(fd7Var2, l, ae4Var.m(), ae4Var.k0(), ae4Var.L(), i2)) {
                return fd7Var2;
            }
        }
        if (!b16Var.isEmpty() || fd7Var == null || !i(fd7Var, l, ae4Var.m(), ae4Var.k0(), ae4Var.L(), i2)) {
            return null;
        }
        return fd7Var;
    }

    public static LayerDrawable g(hv9 hv9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = hv9Var.g(context, 2131230846);
        Drawable g2 = hv9Var.g(context, 2131230847);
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

    public static boolean i(fd7 fd7Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = fd7Var.a;
        int i4 = fd7Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || fd7Var.c != i2) {
            if (z || i4 != -1 || fd7Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = zx3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = gr.b;
        }
        PorterDuff.Mode mode2 = gr.b;
        synchronized (gr.class) {
            h = hv9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(lr lrVar, fd7 fd7Var, wcc wccVar) {
        if (fd7Var != null) {
            if (wccVar.b(fd7Var.a) != -1) {
                lrVar.x(fd7Var, wccVar);
                return;
            }
            wcc wccVar2 = (wcc) ((er9) this.c).get(fd7Var);
            if (wccVar2 != null) {
                lrVar.x(fd7Var, wccVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((qq6) this.c);
        ((LocationManager) this.b).removeUpdates((qq6) this.d);
        this.f = null;
        this.e = null;
    }

    public final q17 f(q17 q17Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (q17Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                q17 q17Var2 = (q17) arrayList.get(i);
                if (q17Var2 == q17Var || (q17Var2.a == q17Var.a && q17Var2.b == q17Var.b)) {
                    return q17Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return ue.g(context, 2131099669);
        }
        if (i == 2131230849) {
            return ue.g(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = ubc.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = ubc.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = ubc.e;
                iArr2[1] = ubc.c(context, 2130968727);
                iArr[2] = ubc.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = ubc.b;
                iArr2[0] = ubc.b(context, 2130968734);
                iArr[1] = ubc.e;
                iArr2[1] = ubc.c(context, 2130968727);
                iArr[2] = ubc.f;
                iArr2[2] = ubc.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, ubc.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, ubc.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return ubc.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return ue.g(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return ue.g(context, 2131099667);
                }
                if (i == 2131230841) {
                    return ue.g(context, 2131099670);
                }
                return null;
            }
            return ue.g(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = cn.P;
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
        hr4 hr4Var = (hr4) this.a;
        hr4Var.a();
        bundle.putString("gmp_app_id", hr4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((pt7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((pt7) this.b).a());
        pt7 pt7Var = (pt7) this.b;
        synchronized (pt7Var) {
            if (((String) pt7Var.e) == null) {
                pt7Var.f();
            }
            str2 = (String) pt7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        hr4 hr4Var2 = (hr4) this.a;
        hr4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(hr4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            hr4 hr4Var3 = (hr4) this.a;
            hr4Var3.a();
            bundle.putString("Goog-Api-Key", hr4Var3.c.a);
        }
        try {
            String str4 = ((tc0) Tasks.await(((pr4) ((qr4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((pr4) ((qr4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        ds5 ds5Var = (ds5) ((ne9) this.e).get();
        lj3 lj3Var = (lj3) ((ne9) this.d).get();
        if (ds5Var != null && lj3Var != null) {
            int a = ((ch3) ds5Var).a();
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
                bundle.putString("Firebase-Client", lj3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (qq6) this.c);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (qq6) this.d);
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            tk4.g(e3, true);
        }
        fka fkaVar = (fka) this.e;
        if (fkaVar != null) {
            cn.r(fkaVar);
        }
        fka fkaVar2 = new fka(this, (byte) 8);
        this.e = fkaVar2;
        cn.h3(fkaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        fka fkaVar = (fka) this.e;
        if (fkaVar != null) {
            cn.r(fkaVar);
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
                ofFloat.addUpdateListener(new hob(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new hob(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new hob(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(t35 t35Var, l35 l35Var) {
        q17 q17Var;
        if (t35Var != null && t35Var != ((t35) this.b)) {
            this.b = t35Var;
            ((up4) this.a).E(t35Var, l35Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(t35Var.h, identityHashMap);
            this.e = t(t35Var.i, identityHashMap);
            this.c = identityHashMap;
            r25 r25Var = t35Var.e;
            if (r25Var != null) {
                q17Var = (q17) identityHashMap.get(r25Var);
            } else {
                q17Var = null;
            }
            this.f = q17Var;
            r25 r25Var2 = t35Var.f;
            if (r25Var2 != null) {
                q17 q17Var2 = (q17) identityHashMap.get(r25Var2);
            }
            r25 r25Var3 = t35Var.g;
            if (r25Var3 != null) {
                q17 q17Var3 = (q17) identityHashMap.get(r25Var3);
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

    public final void s(wcc wccVar) {
        b16 b16Var;
        lr lrVar = new lr(4);
        if (((b16) this.b).isEmpty()) {
            a(lrVar, (fd7) this.e, wccVar);
            if (!Objects.equals((fd7) this.f, (fd7) this.e)) {
                a(lrVar, (fd7) this.f, wccVar);
            }
            if (!Objects.equals((fd7) this.d, (fd7) this.e) && !Objects.equals((fd7) this.d, (fd7) this.f)) {
                a(lrVar, (fd7) this.d, wccVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((b16) this.b).size();
                b16Var = (b16) this.b;
                if (i >= size) {
                    break;
                }
                a(lrVar, (fd7) b16Var.get(i), wccVar);
                i++;
            }
            if (!b16Var.contains((fd7) this.d)) {
                a(lrVar, (fd7) this.d, wccVar);
            }
        }
        this.c = lrVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            r25 r25Var = (r25) list.get(i);
            q17 q17Var = (q17) ((IdentityHashMap) this.c).get(r25Var);
            if (q17Var == null) {
                q17Var = new q17(r25Var, (up4) this.a);
            }
            identityHashMap.put(r25Var, q17Var);
            arrayList.add(q17Var);
        }
        return arrayList;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        ((TextView) this.b).setAlpha(cn.V1(0.5f, 1.0f, ((fp0) this.e).e));
        ((zx1) this.f).c(this);
    }

    @Override
    public final void v0(float f, int i) {
    }

    public fr(int i, int i2) {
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

    public fr(o07 o07Var, MediaFormat mediaFormat, ix4 ix4Var, Surface surface, MediaCrypto mediaCrypto, sv6 sv6Var) {
        this.a = o07Var;
        this.b = mediaFormat;
        this.c = ix4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = sv6Var;
    }

    public fr(zx1 zx1Var) {
        this.f = zx1Var;
        m93 m93Var = m93.h;
        this.d = new fp0(0, this, m93Var, 320L, true);
        this.e = new fp0(1, this, m93Var, 320L, true);
    }

    public fr(aqa aqaVar) {
        this.c = new qq6(this, (byte) 1);
        this.d = new qq6(this, (byte) 1);
        this.a = aqaVar;
    }
}
