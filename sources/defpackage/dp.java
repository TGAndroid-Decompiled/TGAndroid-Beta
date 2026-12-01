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
                this.a = new fo3((byte) 6);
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
        int c = ewb.c(context, 2130968728);
        return new ColorStateList(new int[][]{ewb.b, ewb.d, ewb.c, ewb.f}, new int[]{ewb.b(context, 2130968726), yn2.k(c, i), yn2.k(c, i), i});
    }

    public static z27 e(z74 z74Var, pr5 pr5Var, z27 z27Var, zwb zwbVar) {
        Object l;
        int i;
        cxb y0 = z74Var.y0();
        int A = z74Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!z74Var.m() && !y0.p()) {
            i = y0.f(A, zwbVar, false).b(jhc.T(z74Var.k()) - zwbVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < pr5Var.size(); i3++) {
            z27 z27Var2 = (z27) pr5Var.get(i3);
            if (i(z27Var2, l, z74Var.m(), z74Var.k0(), z74Var.L(), i2)) {
                return z27Var2;
            }
        }
        if (!pr5Var.isEmpty() || z27Var == null || !i(z27Var, l, z74Var.m(), z74Var.k0(), z74Var.L(), i2)) {
            return null;
        }
        return z27Var;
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

    public static boolean i(z27 z27Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = z27Var.a;
        int i4 = z27Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || z27Var.c != i2) {
            if (z || i4 != -1 || z27Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = ks3.a;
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

    public final void a(jp jpVar, z27 z27Var, cxb cxbVar) {
        if (z27Var != null) {
            if (cxbVar.b(z27Var.a) != -1) {
                jpVar.x(z27Var, cxbVar);
                return;
            }
            cxb cxbVar2 = (cxb) ((he9) this.c).get(z27Var);
            if (cxbVar2 != null) {
                jpVar.x(z27Var, cxbVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((ng6) this.c);
        ((LocationManager) this.b).removeUpdates((ng6) this.d);
        this.f = null;
        this.e = null;
    }

    public final ir6 f(ir6 ir6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (ir6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ir6 ir6Var2 = (ir6) arrayList.get(i);
                if (ir6Var2 == ir6Var || (ir6Var2.a == ir6Var.a && ir6Var2.b == ir6Var.b)) {
                    return ir6Var2;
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
            ColorStateList d = ewb.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = ewb.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = ewb.e;
                iArr2[1] = ewb.c(context, 2130968727);
                iArr[2] = ewb.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = ewb.b;
                iArr2[0] = ewb.b(context, 2130968734);
                iArr[1] = ewb.e;
                iArr2[1] = ewb.c(context, 2130968727);
                iArr[2] = ewb.f;
                iArr2[2] = ewb.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, ewb.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, ewb.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return ewb.d(context, 2130968729);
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
        si5 si5Var = (si5) ((n19) this.e).get();
        te3 te3Var = (te3) ((n19) this.d).get();
        if (si5Var != null && te3Var != null) {
            int a = ((nc3) si5Var).a();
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (ng6) this.c);
        } catch (Exception e) {
            ae4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (ng6) this.d);
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            ae4.g(e3, true);
        }
        w0a w0aVar = (w0a) this.e;
        if (w0aVar != null) {
            gl.r(w0aVar);
        }
        w0a w0aVar2 = new w0a(this, (byte) 19);
        this.e = w0aVar2;
        gl.e3(w0aVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        w0a w0aVar = (w0a) this.e;
        if (w0aVar != null) {
            gl.r(w0aVar);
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
                ofFloat.addUpdateListener(new s9b(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new s9b(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new s9b(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(kw4 kw4Var, cw4 cw4Var) {
        ir6 ir6Var;
        if (kw4Var != null && kw4Var != ((kw4) this.b)) {
            this.b = kw4Var;
            ((fo3) this.a).U(kw4Var, cw4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(kw4Var.h, identityHashMap);
            this.e = t(kw4Var.i, identityHashMap);
            this.c = identityHashMap;
            iv4 iv4Var = kw4Var.e;
            if (iv4Var != null) {
                ir6Var = (ir6) identityHashMap.get(iv4Var);
            } else {
                ir6Var = null;
            }
            this.f = ir6Var;
            iv4 iv4Var2 = kw4Var.f;
            if (iv4Var2 != null) {
                ir6 ir6Var2 = (ir6) identityHashMap.get(iv4Var2);
            }
            iv4 iv4Var3 = kw4Var.g;
            if (iv4Var3 != null) {
                ir6 ir6Var3 = (ir6) identityHashMap.get(iv4Var3);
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

    public final void s(cxb cxbVar) {
        pr5 pr5Var;
        jp jpVar = new jp(4);
        if (((pr5) this.b).isEmpty()) {
            a(jpVar, (z27) this.e, cxbVar);
            if (!Objects.equals((z27) this.f, (z27) this.e)) {
                a(jpVar, (z27) this.f, cxbVar);
            }
            if (!Objects.equals((z27) this.d, (z27) this.e) && !Objects.equals((z27) this.d, (z27) this.f)) {
                a(jpVar, (z27) this.d, cxbVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((pr5) this.b).size();
                pr5Var = (pr5) this.b;
                if (i >= size) {
                    break;
                }
                a(jpVar, (z27) pr5Var.get(i), cxbVar);
                i++;
            }
            if (!pr5Var.contains((z27) this.d)) {
                a(jpVar, (z27) this.d, cxbVar);
            }
        }
        this.c = jpVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            iv4 iv4Var = (iv4) list.get(i);
            ir6 ir6Var = (ir6) ((IdentityHashMap) this.c).get(iv4Var);
            if (ir6Var == null) {
                ir6Var = new ir6(iv4Var, (fo3) this.a);
            }
            identityHashMap.put(iv4Var, ir6Var);
            arrayList.add(ir6Var);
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

    public dp(tp6 tp6Var, MediaFormat mediaFormat, kq4 kq4Var, Surface surface, MediaCrypto mediaCrypto, ml6 ml6Var) {
        this.a = tp6Var;
        this.b = mediaFormat;
        this.c = kq4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = ml6Var;
    }

    public dp(jca jcaVar) {
        this.c = new ng6(this, (byte) 1);
        this.d = new ng6(this, (byte) 1);
        this.a = jcaVar;
    }
}
