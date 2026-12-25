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
public class fr implements fg4 {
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
                this.a = new sp4((byte) 4);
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
        int c = lac.c(context, 2130968728);
        return new ColorStateList(new int[][]{lac.b, lac.d, lac.c, lac.f}, new int[]{lac.b(context, 2130968726), mr2.l(c, i), mr2.l(c, i), i});
    }

    public static qc7 e(yd4 yd4Var, x06 x06Var, qc7 qc7Var, ibc ibcVar) {
        Object l;
        int i;
        lbc y0 = yd4Var.y0();
        int A = yd4Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!yd4Var.m() && !y0.p()) {
            i = y0.f(A, ibcVar, false).b(swc.X(yd4Var.k()) - ibcVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < x06Var.size(); i3++) {
            qc7 qc7Var2 = (qc7) x06Var.get(i3);
            if (i(qc7Var2, l, yd4Var.m(), yd4Var.k0(), yd4Var.L(), i2)) {
                return qc7Var2;
            }
        }
        if (!x06Var.isEmpty() || qc7Var == null || !i(qc7Var, l, yd4Var.m(), yd4Var.k0(), yd4Var.L(), i2)) {
            return null;
        }
        return qc7Var;
    }

    public static LayerDrawable g(hu9 hu9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = hu9Var.g(context, 2131230846);
        Drawable g2 = hu9Var.g(context, 2131230847);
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

    public static boolean i(qc7 qc7Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = qc7Var.a;
        int i4 = qc7Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || qc7Var.c != i2) {
            if (z || i4 != -1 || qc7Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = xx3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = gr.b;
        }
        PorterDuff.Mode mode2 = gr.b;
        synchronized (gr.class) {
            h = hu9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(lr lrVar, qc7 qc7Var, lbc lbcVar) {
        if (qc7Var != null) {
            if (lbcVar.b(qc7Var.a) != -1) {
                lrVar.x(qc7Var, lbcVar);
                return;
            }
            lbc lbcVar2 = (lbc) ((eq9) this.c).get(qc7Var);
            if (lbcVar2 != null) {
                lrVar.x(qc7Var, lbcVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((nq6) this.c);
        ((LocationManager) this.b).removeUpdates((nq6) this.d);
        this.f = null;
        this.e = null;
    }

    public final b17 f(b17 b17Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (b17Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                b17 b17Var2 = (b17) arrayList.get(i);
                if (b17Var2 == b17Var || (b17Var2.a == b17Var.a && b17Var2.b == b17Var.b)) {
                    return b17Var2;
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
            ColorStateList d = lac.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = lac.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = lac.e;
                iArr2[1] = lac.c(context, 2130968727);
                iArr[2] = lac.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = lac.b;
                iArr2[0] = lac.b(context, 2130968734);
                iArr[1] = lac.e;
                iArr2[1] = lac.c(context, 2130968727);
                iArr[2] = lac.f;
                iArr2[2] = lac.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, lac.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, lac.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return lac.d(context, 2130968729);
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
        fr4 fr4Var = (fr4) this.a;
        fr4Var.a();
        bundle.putString("gmp_app_id", fr4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((bt7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((bt7) this.b).a());
        bt7 bt7Var = (bt7) this.b;
        synchronized (bt7Var) {
            if (((String) bt7Var.e) == null) {
                bt7Var.f();
            }
            str2 = (String) bt7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        fr4 fr4Var2 = (fr4) this.a;
        fr4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(fr4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            fr4 fr4Var3 = (fr4) this.a;
            fr4Var3.a();
            bundle.putString("Goog-Api-Key", fr4Var3.c.a);
        }
        try {
            String str4 = ((tc0) Tasks.await(((nr4) ((or4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((nr4) ((or4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        zr5 zr5Var = (zr5) ((od9) this.e).get();
        jj3 jj3Var = (jj3) ((od9) this.d).get();
        if (zr5Var != null && jj3Var != null) {
            int a = ((ah3) zr5Var).a();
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
                bundle.putString("Firebase-Client", jj3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (nq6) this.c);
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (nq6) this.d);
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            rk4.g(e3, true);
        }
        kia kiaVar = (kia) this.e;
        if (kiaVar != null) {
            cn.r(kiaVar);
        }
        kia kiaVar2 = new kia(this, (byte) 10);
        this.e = kiaVar2;
        cn.h3(kiaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        kia kiaVar = (kia) this.e;
        if (kiaVar != null) {
            cn.r(kiaVar);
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
                ofFloat.addUpdateListener(new inb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new inb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new inb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(r35 r35Var, j35 j35Var) {
        b17 b17Var;
        if (r35Var != null && r35Var != ((r35) this.b)) {
            this.b = r35Var;
            ((sp4) this.a).E(r35Var, j35Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(r35Var.h, identityHashMap);
            this.e = t(r35Var.i, identityHashMap);
            this.c = identityHashMap;
            p25 p25Var = r35Var.e;
            if (p25Var != null) {
                b17Var = (b17) identityHashMap.get(p25Var);
            } else {
                b17Var = null;
            }
            this.f = b17Var;
            p25 p25Var2 = r35Var.f;
            if (p25Var2 != null) {
                b17 b17Var2 = (b17) identityHashMap.get(p25Var2);
            }
            p25 p25Var3 = r35Var.g;
            if (p25Var3 != null) {
                b17 b17Var3 = (b17) identityHashMap.get(p25Var3);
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

    public final void s(lbc lbcVar) {
        x06 x06Var;
        lr lrVar = new lr(4);
        if (((x06) this.b).isEmpty()) {
            a(lrVar, (qc7) this.e, lbcVar);
            if (!Objects.equals((qc7) this.f, (qc7) this.e)) {
                a(lrVar, (qc7) this.f, lbcVar);
            }
            if (!Objects.equals((qc7) this.d, (qc7) this.e) && !Objects.equals((qc7) this.d, (qc7) this.f)) {
                a(lrVar, (qc7) this.d, lbcVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((x06) this.b).size();
                x06Var = (x06) this.b;
                if (i >= size) {
                    break;
                }
                a(lrVar, (qc7) x06Var.get(i), lbcVar);
                i++;
            }
            if (!x06Var.contains((qc7) this.d)) {
                a(lrVar, (qc7) this.d, lbcVar);
            }
        }
        this.c = lrVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            p25 p25Var = (p25) list.get(i);
            b17 b17Var = (b17) ((IdentityHashMap) this.c).get(p25Var);
            if (b17Var == null) {
                b17Var = new b17(p25Var, (sp4) this.a);
            }
            identityHashMap.put(p25Var, b17Var);
            arrayList.add(b17Var);
        }
        return arrayList;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        ((TextView) this.b).setAlpha(cn.V1(0.5f, 1.0f, ((ep0) this.e).e));
        ((xx1) this.f).c(this);
    }

    @Override
    public final void u0(float f, int i) {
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

    public fr(zz6 zz6Var, MediaFormat mediaFormat, gx4 gx4Var, Surface surface, MediaCrypto mediaCrypto, pv6 pv6Var) {
        this.a = zz6Var;
        this.b = mediaFormat;
        this.c = gx4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = pv6Var;
    }

    public fr(xx1 xx1Var) {
        this.f = xx1Var;
        k93 k93Var = k93.h;
        this.d = new ep0(0, this, k93Var, 320L, true);
        this.e = new ep0(1, this, k93Var, 320L, true);
    }

    public fr(apa apaVar) {
        this.c = new nq6(this, (byte) 1);
        this.d = new nq6(this, (byte) 1);
        this.a = apaVar;
    }
}
