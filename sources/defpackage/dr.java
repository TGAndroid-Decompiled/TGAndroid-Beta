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
public class dr implements ag4 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dr(byte b) {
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
                this.a = new h35((byte) 0);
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
        int c = yud.c(context, 2130968728);
        return new ColorStateList(new int[][]{yud.b, yud.d, yud.c, yud.f}, new int[]{yud.b(context, 2130968726), gr2.l(c, i), gr2.l(c, i), i});
    }

    public static xc7 e(td4 td4Var, t06 t06Var, xc7 xc7Var, xvd xvdVar) {
        Object l;
        int i;
        awd y0 = td4Var.y0();
        int A = td4Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!td4Var.m() && !y0.p()) {
            i = y0.f(A, xvdVar, false).b(ghe.X(td4Var.j()) - xvdVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < t06Var.size(); i3++) {
            xc7 xc7Var2 = (xc7) t06Var.get(i3);
            if (i(xc7Var2, l, td4Var.m(), td4Var.k0(), td4Var.L(), i2)) {
                return xc7Var2;
            }
        }
        if (!t06Var.isEmpty() || xc7Var == null || !i(xc7Var, l, td4Var.m(), td4Var.k0(), td4Var.L(), i2)) {
            return null;
        }
        return xc7Var;
    }

    public static LayerDrawable g(cv9 cv9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = cv9Var.g(context, 2131230846);
        Drawable g2 = cv9Var.g(context, 2131230847);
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

    public static boolean i(xc7 xc7Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = xc7Var.a;
        int i4 = xc7Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || xc7Var.c != i2) {
            if (z || i4 != -1 || xc7Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = tx3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = er.b;
        }
        PorterDuff.Mode mode2 = er.b;
        synchronized (er.class) {
            h = cv9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        ((TextView) this.b).setAlpha(an.V1(0.5f, 1.0f, ((bp0) this.e).e));
        ((sx1) this.f).c(this);
    }

    public final void a(jr jrVar, xc7 xc7Var, awd awdVar) {
        if (xc7Var != null) {
            if (awdVar.b(xc7Var.a) != -1) {
                jrVar.x(xc7Var, awdVar);
                return;
            }
            awd awdVar2 = (awd) ((yq9) this.c).get(xc7Var);
            if (awdVar2 != null) {
                jrVar.x(xc7Var, awdVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((jq6) this.c);
        ((LocationManager) this.b).removeUpdates((jq6) this.d);
        this.f = null;
        this.e = null;
    }

    public final j17 f(j17 j17Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (j17Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                j17 j17Var2 = (j17) arrayList.get(i);
                if (j17Var2 == j17Var || (j17Var2.a == j17Var.a && j17Var2.b == j17Var.b)) {
                    return j17Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return te.g(context, 2131099669);
        }
        if (i == 2131230849) {
            return te.g(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = yud.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = yud.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = yud.e;
                iArr2[1] = yud.c(context, 2130968727);
                iArr[2] = yud.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = yud.b;
                iArr2[0] = yud.b(context, 2130968734);
                iArr[1] = yud.e;
                iArr2[1] = yud.c(context, 2130968727);
                iArr[2] = yud.f;
                iArr2[2] = yud.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, yud.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, yud.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return yud.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return te.g(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return te.g(context, 2131099667);
                }
                if (i == 2131230841) {
                    return te.g(context, 2131099670);
                }
                return null;
            }
            return te.g(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = an.P;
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
        yq4 yq4Var = (yq4) this.a;
        yq4Var.a();
        bundle.putString("gmp_app_id", yq4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((lt7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((lt7) this.b).a());
        lt7 lt7Var = (lt7) this.b;
        synchronized (lt7Var) {
            if (((String) lt7Var.e) == null) {
                lt7Var.f();
            }
            str2 = (String) lt7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        yq4 yq4Var2 = (yq4) this.a;
        yq4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(yq4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            yq4 yq4Var3 = (yq4) this.a;
            yq4Var3.a();
            bundle.putString("Goog-Api-Key", yq4Var3.c.a);
        }
        try {
            String str4 = ((rc0) Tasks.await(((gr4) ((hr4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((gr4) ((hr4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        ur5 ur5Var = (ur5) ((ke9) this.e).get();
        cj3 cj3Var = (cj3) ((ke9) this.d).get();
        if (ur5Var != null && cj3Var != null) {
            int a = ((ug3) ur5Var).a();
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
                bundle.putString("Firebase-Client", cj3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (jq6) this.c);
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (jq6) this.d);
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            mk4.g(e3, true);
        }
        yja yjaVar = (yja) this.e;
        if (yjaVar != null) {
            an.r(yjaVar);
        }
        yja yjaVar2 = new yja(this, (byte) 8);
        this.e = yjaVar2;
        an.i3(yjaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        yja yjaVar = (yja) this.e;
        if (yjaVar != null) {
            an.r(yjaVar);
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
                ofFloat.addUpdateListener(new aob(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new aob(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new aob(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(o35 o35Var, f35 f35Var) {
        j17 j17Var;
        if (o35Var != null && o35Var != ((o35) this.b)) {
            this.b = o35Var;
            ((h35) this.a).c(o35Var, f35Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(o35Var.h, identityHashMap);
            this.e = t(o35Var.i, identityHashMap);
            this.c = identityHashMap;
            l25 l25Var = o35Var.e;
            if (l25Var != null) {
                j17Var = (j17) identityHashMap.get(l25Var);
            } else {
                j17Var = null;
            }
            this.f = j17Var;
            l25 l25Var2 = o35Var.f;
            if (l25Var2 != null) {
                j17 j17Var2 = (j17) identityHashMap.get(l25Var2);
            }
            l25 l25Var3 = o35Var.g;
            if (l25Var3 != null) {
                j17 j17Var3 = (j17) identityHashMap.get(l25Var3);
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

    public final void s(awd awdVar) {
        t06 t06Var;
        jr jrVar = new jr(4);
        if (((t06) this.b).isEmpty()) {
            a(jrVar, (xc7) this.e, awdVar);
            if (!Objects.equals((xc7) this.f, (xc7) this.e)) {
                a(jrVar, (xc7) this.f, awdVar);
            }
            if (!Objects.equals((xc7) this.d, (xc7) this.e) && !Objects.equals((xc7) this.d, (xc7) this.f)) {
                a(jrVar, (xc7) this.d, awdVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((t06) this.b).size();
                t06Var = (t06) this.b;
                if (i >= size) {
                    break;
                }
                a(jrVar, (xc7) t06Var.get(i), awdVar);
                i++;
            }
            if (!t06Var.contains((xc7) this.d)) {
                a(jrVar, (xc7) this.d, awdVar);
            }
        }
        this.c = jrVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            l25 l25Var = (l25) list.get(i);
            j17 j17Var = (j17) ((IdentityHashMap) this.c).get(l25Var);
            if (j17Var == null) {
                j17Var = new j17(l25Var, (h35) this.a);
            }
            identityHashMap.put(l25Var, j17Var);
            arrayList.add(j17Var);
        }
        return arrayList;
    }

    @Override
    public final void e0(float f, int i) {
    }

    public dr(int i, int i2) {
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

    public dr(g07 g07Var, MediaFormat mediaFormat, cx4 cx4Var, Surface surface, MediaCrypto mediaCrypto, lv6 lv6Var) {
        this.a = g07Var;
        this.b = mediaFormat;
        this.c = cx4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = lv6Var;
    }

    public dr(sx1 sx1Var) {
        this.f = sx1Var;
        d93 d93Var = d93.h;
        this.d = new bp0(0, this, d93Var, 320L, true);
        this.e = new bp0(1, this, d93Var, 320L, true);
    }

    public dr(spa spaVar) {
        this.c = new jq6(this, (byte) 1);
        this.d = new jq6(this, (byte) 1);
        this.a = spaVar;
    }
}
