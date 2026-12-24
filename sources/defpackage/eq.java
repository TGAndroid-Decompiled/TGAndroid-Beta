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
public class eq implements nb4 {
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
            case 5:
                this.a = new en4((byte) 2);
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
        int c = x3c.c(context, 2130968728);
        return new ColorStateList(new int[][]{x3c.b, x3c.d, x3c.c, x3c.f}, new int[]{x3c.b(context, 2130968726), fp2.l(c, i), fp2.l(c, i), i});
    }

    public static f77 e(o94 o94Var, lv5 lv5Var, f77 f77Var, v4c v4cVar) {
        Object l;
        int i;
        y4c y0 = o94Var.y0();
        int A = o94Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!o94Var.m() && !y0.p()) {
            i = y0.f(A, v4cVar, false).b(spc.T(o94Var.k()) - v4cVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < lv5Var.size(); i3++) {
            f77 f77Var2 = (f77) lv5Var.get(i3);
            if (i(f77Var2, l, o94Var.m(), o94Var.k0(), o94Var.L(), i2)) {
                return f77Var2;
            }
        }
        if (!lv5Var.isEmpty() || f77Var == null || !i(f77Var, l, o94Var.m(), o94Var.k0(), o94Var.L(), i2)) {
            return null;
        }
        return f77Var;
    }

    public static LayerDrawable g(po9 po9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = po9Var.g(context, 2131230846);
        Drawable g2 = po9Var.g(context, 2131230847);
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

    public static boolean i(f77 f77Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = f77Var.a;
        int i4 = f77Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || f77Var.c != i2) {
            if (z || i4 != -1 || f77Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = fu3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = fq.b;
        }
        PorterDuff.Mode mode2 = fq.b;
        synchronized (fq.class) {
            h = po9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(kq kqVar, f77 f77Var, y4c y4cVar) {
        if (f77Var != null) {
            if (y4cVar.b(f77Var.a) != -1) {
                kqVar.x(f77Var, y4cVar);
                return;
            }
            y4c y4cVar2 = (y4c) ((lk9) this.c).get(f77Var);
            if (y4cVar2 != null) {
                kqVar.x(f77Var, y4cVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((ok6) this.c);
        ((LocationManager) this.b).removeUpdates((ok6) this.d);
        this.f = null;
        this.e = null;
    }

    public final mv6 f(mv6 mv6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (mv6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                mv6 mv6Var2 = (mv6) arrayList.get(i);
                if (mv6Var2 == mv6Var || (mv6Var2.a == mv6Var.a && mv6Var2.b == mv6Var.b)) {
                    return mv6Var2;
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
            ColorStateList d = x3c.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = x3c.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = x3c.e;
                iArr2[1] = x3c.c(context, 2130968727);
                iArr[2] = x3c.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = x3c.b;
                iArr2[0] = x3c.b(context, 2130968734);
                iArr[1] = x3c.e;
                iArr2[1] = x3c.c(context, 2130968727);
                iArr[2] = x3c.f;
                iArr2[2] = x3c.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, x3c.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, x3c.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return x3c.d(context, 2130968729);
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
        dm4 dm4Var = (dm4) this.a;
        dm4Var.a();
        bundle.putString("gmp_app_id", dm4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((on7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((on7) this.b).a());
        on7 on7Var = (on7) this.b;
        synchronized (on7Var) {
            if (((String) on7Var.e) == null) {
                on7Var.f();
            }
            str2 = (String) on7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        dm4 dm4Var2 = (dm4) this.a;
        dm4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(dm4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            dm4 dm4Var3 = (dm4) this.a;
            dm4Var3.a();
            bundle.putString("Goog-Api-Key", dm4Var3.c.a);
        }
        try {
            String str4 = ((ib0) Tasks.await(((km4) ((lm4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((km4) ((lm4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        pm5 pm5Var = (pm5) ((x79) this.e).get();
        fg3 fg3Var = (fg3) ((x79) this.d).get();
        if (pm5Var != null && fg3Var != null) {
            int a = ((xd3) pm5Var).a();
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
                bundle.putString("Firebase-Client", fg3Var.a());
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (ok6) this.c);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (ok6) this.d);
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            zf4.g(e3, true);
        }
        jha jhaVar = (jha) this.e;
        if (jhaVar != null) {
            bm.r(jhaVar);
        }
        jha jhaVar2 = new jha(this, (byte) 1);
        this.e = jhaVar2;
        bm.h3(jhaVar2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        jha jhaVar = (jha) this.e;
        if (jhaVar != null) {
            bm.r(jhaVar);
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
                ofFloat.addUpdateListener(new mgb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new mgb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new mgb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(sy4 sy4Var, ky4 ky4Var) {
        mv6 mv6Var;
        if (sy4Var != null && sy4Var != ((sy4) this.b)) {
            this.b = sy4Var;
            ((en4) this.a).Y(sy4Var, ky4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(sy4Var.h, identityHashMap);
            this.e = t(sy4Var.i, identityHashMap);
            this.c = identityHashMap;
            px4 px4Var = sy4Var.e;
            if (px4Var != null) {
                mv6Var = (mv6) identityHashMap.get(px4Var);
            } else {
                mv6Var = null;
            }
            this.f = mv6Var;
            px4 px4Var2 = sy4Var.f;
            if (px4Var2 != null) {
                mv6 mv6Var2 = (mv6) identityHashMap.get(px4Var2);
            }
            px4 px4Var3 = sy4Var.g;
            if (px4Var3 != null) {
                mv6 mv6Var3 = (mv6) identityHashMap.get(px4Var3);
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

    public final void s(y4c y4cVar) {
        lv5 lv5Var;
        kq kqVar = new kq(4);
        if (((lv5) this.b).isEmpty()) {
            a(kqVar, (f77) this.e, y4cVar);
            if (!Objects.equals((f77) this.f, (f77) this.e)) {
                a(kqVar, (f77) this.f, y4cVar);
            }
            if (!Objects.equals((f77) this.d, (f77) this.e) && !Objects.equals((f77) this.d, (f77) this.f)) {
                a(kqVar, (f77) this.d, y4cVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((lv5) this.b).size();
                lv5Var = (lv5) this.b;
                if (i >= size) {
                    break;
                }
                a(kqVar, (f77) lv5Var.get(i), y4cVar);
                i++;
            }
            if (!lv5Var.contains((f77) this.d)) {
                a(kqVar, (f77) this.d, y4cVar);
            }
        }
        this.c = kqVar.d(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            px4 px4Var = (px4) list.get(i);
            mv6 mv6Var = (mv6) ((IdentityHashMap) this.c).get(px4Var);
            if (mv6Var == null) {
                mv6Var = new mv6(px4Var, (en4) this.a);
            }
            identityHashMap.put(px4Var, mv6Var);
            arrayList.add(mv6Var);
        }
        return arrayList;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        ((TextView) this.b).setAlpha(bm.V1(0.5f, 1.0f, ((mn0) this.e).e));
        ((aw1) this.f).c(this);
    }

    @Override
    public final void o0(float f, int i) {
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

    public eq(ku6 ku6Var, MediaFormat mediaFormat, is4 is4Var, Surface surface, MediaCrypto mediaCrypto, qp6 qp6Var) {
        this.a = ku6Var;
        this.b = mediaFormat;
        this.c = is4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = qp6Var;
    }

    public eq(aw1 aw1Var) {
        this.f = aw1Var;
        a73 a73Var = a73.h;
        this.d = new mn0(0, this, a73Var, 320L, true);
        this.e = new mn0(1, this, a73Var, 320L, true);
    }

    public eq(lia liaVar) {
        this.c = new ok6(this, (byte) 1);
        this.d = new ok6(this, (byte) 1);
        this.a = liaVar;
    }
}
