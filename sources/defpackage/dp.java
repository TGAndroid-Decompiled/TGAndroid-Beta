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
public class dp {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dp(byte b) {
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
                this.a = new eo3((byte) 6);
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
        int c = gwb.c(context, 2130968728);
        return new ColorStateList(new int[][]{gwb.b, gwb.d, gwb.c, gwb.f}, new int[]{gwb.b(context, 2130968726), yn2.k(c, i), yn2.k(c, i), i});
    }

    public static y27 e(y74 y74Var, or5 or5Var, y27 y27Var, bxb bxbVar) {
        Object l;
        int i;
        exb y0 = y74Var.y0();
        int A = y74Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!y74Var.m() && !y0.p()) {
            i = y0.f(A, bxbVar, false).b(mhc.T(y74Var.k()) - bxbVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < or5Var.size(); i3++) {
            y27 y27Var2 = (y27) or5Var.get(i3);
            if (i(y27Var2, l, y74Var.m(), y74Var.k0(), y74Var.L(), i2)) {
                return y27Var2;
            }
        }
        if (!or5Var.isEmpty() || y27Var == null || !i(y27Var, l, y74Var.m(), y74Var.k0(), y74Var.L(), i2)) {
            return null;
        }
        return y27Var;
    }

    public static LayerDrawable g(qi9 qi9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = qi9Var.g(context, 2131230846);
        Drawable g2 = qi9Var.g(context, 2131230847);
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

    public static boolean i(y27 y27Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = y27Var.a;
        int i4 = y27Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || y27Var.c != i2) {
            if (z || i4 != -1 || y27Var.e != i3) {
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
            mode = ep.b;
        }
        PorterDuff.Mode mode2 = ep.b;
        synchronized (ep.class) {
            h = qi9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(jp jpVar, y27 y27Var, exb exbVar) {
        if (y27Var != null) {
            if (exbVar.b(y27Var.a) != -1) {
                jpVar.x(y27Var, exbVar);
                return;
            }
            exb exbVar2 = (exb) ((ie9) this.c).get(y27Var);
            if (exbVar2 != null) {
                jpVar.x(y27Var, exbVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((mg6) this.c);
        ((LocationManager) this.b).removeUpdates((mg6) this.d);
        this.f = null;
        this.e = null;
    }

    public final hr6 f(hr6 hr6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (hr6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                hr6 hr6Var2 = (hr6) arrayList.get(i);
                if (hr6Var2 == hr6Var || (hr6Var2.a == hr6Var.a && hr6Var2.b == hr6Var.b)) {
                    return hr6Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return qr.e(context, 2131099669);
        }
        if (i == 2131230849) {
            return qr.e(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = gwb.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = gwb.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = gwb.e;
                iArr2[1] = gwb.c(context, 2130968727);
                iArr[2] = gwb.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = gwb.b;
                iArr2[0] = gwb.b(context, 2130968734);
                iArr[1] = gwb.e;
                iArr2[1] = gwb.c(context, 2130968727);
                iArr[2] = gwb.f;
                iArr2[2] = gwb.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, gwb.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, gwb.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return gwb.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return qr.e(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return qr.e(context, 2131099667);
                }
                if (i == 2131230841) {
                    return qr.e(context, 2131099670);
                }
                return null;
            }
            return qr.e(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = gl.P;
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
        ik4 ik4Var = (ik4) this.a;
        ik4Var.a();
        bundle.putString("gmp_app_id", ik4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((fj7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((fj7) this.b).a());
        fj7 fj7Var = (fj7) this.b;
        synchronized (fj7Var) {
            if (((String) fj7Var.e) == null) {
                fj7Var.f();
            }
            str2 = (String) fj7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        ik4 ik4Var2 = (ik4) this.a;
        ik4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(ik4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            ik4 ik4Var3 = (ik4) this.a;
            ik4Var3.a();
            bundle.putString("Goog-Api-Key", ik4Var3.c.a);
        }
        try {
            String str4 = ((ja0) Tasks.await(((qk4) ((rk4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((qk4) ((rk4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        ri5 ri5Var = (ri5) ((o19) this.e).get();
        te3 te3Var = (te3) ((o19) this.d).get();
        if (ri5Var != null && te3Var != null) {
            int a = ((nc3) ri5Var).a();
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
                bundle.putString("Firebase-Client", te3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (mg6) this.c);
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (mg6) this.d);
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            zd4.g(e3, true);
        }
        n0a n0aVar = (n0a) this.e;
        if (n0aVar != null) {
            gl.r(n0aVar);
        }
        n0a n0aVar2 = new n0a(this, (byte) 21);
        this.e = n0aVar2;
        gl.e3(n0aVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        n0a n0aVar = (n0a) this.e;
        if (n0aVar != null) {
            gl.r(n0aVar);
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
                ofFloat.addUpdateListener(new t9b(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new t9b(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new t9b(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(jw4 jw4Var, bw4 bw4Var) {
        hr6 hr6Var;
        if (jw4Var != null && jw4Var != ((jw4) this.b)) {
            this.b = jw4Var;
            ((eo3) this.a).U(jw4Var, bw4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(jw4Var.h, identityHashMap);
            this.e = t(jw4Var.i, identityHashMap);
            this.c = identityHashMap;
            hv4 hv4Var = jw4Var.e;
            if (hv4Var != null) {
                hr6Var = (hr6) identityHashMap.get(hv4Var);
            } else {
                hr6Var = null;
            }
            this.f = hr6Var;
            hv4 hv4Var2 = jw4Var.f;
            if (hv4Var2 != null) {
                hr6 hr6Var2 = (hr6) identityHashMap.get(hv4Var2);
            }
            hv4 hv4Var3 = jw4Var.g;
            if (hv4Var3 != null) {
                hr6 hr6Var3 = (hr6) identityHashMap.get(hv4Var3);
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

    public final void s(exb exbVar) {
        or5 or5Var;
        jp jpVar = new jp(4);
        if (((or5) this.b).isEmpty()) {
            a(jpVar, (y27) this.e, exbVar);
            if (!Objects.equals((y27) this.f, (y27) this.e)) {
                a(jpVar, (y27) this.f, exbVar);
            }
            if (!Objects.equals((y27) this.d, (y27) this.e) && !Objects.equals((y27) this.d, (y27) this.f)) {
                a(jpVar, (y27) this.d, exbVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((or5) this.b).size();
                or5Var = (or5) this.b;
                if (i >= size) {
                    break;
                }
                a(jpVar, (y27) or5Var.get(i), exbVar);
                i++;
            }
            if (!or5Var.contains((y27) this.d)) {
                a(jpVar, (y27) this.d, exbVar);
            }
        }
        this.c = jpVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            hv4 hv4Var = (hv4) list.get(i);
            hr6 hr6Var = (hr6) ((IdentityHashMap) this.c).get(hv4Var);
            if (hr6Var == null) {
                hr6Var = new hr6(hv4Var, (eo3) this.a);
            }
            identityHashMap.put(hv4Var, hr6Var);
            arrayList.add(hr6Var);
        }
        return arrayList;
    }

    public dp(int i, int i2) {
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

    public dp(sp6 sp6Var, MediaFormat mediaFormat, jq4 jq4Var, Surface surface, MediaCrypto mediaCrypto, ll6 ll6Var) {
        this.a = sp6Var;
        this.b = mediaFormat;
        this.c = jq4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = ll6Var;
    }

    public dp(kca kcaVar) {
        this.c = new mg6(this, (byte) 1);
        this.d = new mg6(this, (byte) 1);
        this.a = kcaVar;
    }
}
