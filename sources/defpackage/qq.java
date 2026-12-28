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
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.text.StaticLayout;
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
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
public class qq implements kc4 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public qq(byte b) {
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
                t();
                return;
            case 2:
                this.a = new RectF();
                this.b = new RectF();
                this.c = new RectF();
                this.d = new RectF();
                return;
            case 5:
                this.a = new mk4((byte) 3);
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
        int c = dme.c(context, 2130968728);
        return new ColorStateList(new int[][]{dme.b, dme.d, dme.c, dme.f}, new int[]{dme.b(context, 2130968726), ro2.l(c, i), ro2.l(c, i), i});
    }

    public static a67 g(ea4 ea4Var, dv5 dv5Var, a67 a67Var, zme zmeVar) {
        Object l;
        int i;
        cne y0 = ea4Var.y0();
        int A = ea4Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!ea4Var.m() && !y0.p()) {
            i = y0.f(A, zmeVar, false).b(t7f.X(ea4Var.k()) - zmeVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < dv5Var.size(); i3++) {
            a67 a67Var2 = (a67) dv5Var.get(i3);
            if (k(a67Var2, l, ea4Var.m(), ea4Var.k0(), ea4Var.L(), i2)) {
                return a67Var2;
            }
        }
        if (!dv5Var.isEmpty() || a67Var == null || !k(a67Var, l, ea4Var.m(), ea4Var.k0(), ea4Var.L(), i2)) {
            return null;
        }
        return a67Var;
    }

    public static LayerDrawable i(wl9 wl9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = wl9Var.g(context, 2131230846);
        Drawable g2 = wl9Var.g(context, 2131230847);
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

    public static boolean k(a67 a67Var, Object obj, boolean z, int i, int i2, int i3) {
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

    public static void o(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = su3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = rq.b;
        }
        PorterDuff.Mode mode2 = rq.b;
        synchronized (rq.class) {
            h = wl9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        ((TextView) this.b).setAlpha(nm.V1(0.5f, 1.0f, ((fo0) this.e).e));
        ((zv1) this.f).c(this);
    }

    public final void a(wq wqVar, a67 a67Var, cne cneVar) {
        if (a67Var != null) {
            if (cneVar.b(a67Var.a) != -1) {
                wqVar.x(a67Var, cneVar);
                return;
            }
            cne cneVar2 = (cne) ((th9) this.c).get(a67Var);
            if (cneVar2 != null) {
                wqVar.x(a67Var, cneVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((ck6) this.c);
        ((LocationManager) this.b).removeUpdates((ck6) this.d);
        this.f = null;
        this.e = null;
    }

    public final void e(Canvas canvas, float f) {
        int i;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        byte b;
        float f8;
        Paint paint = (Paint) this.b;
        Paint paint2 = (Paint) this.c;
        Paint paint3 = (Paint) this.a;
        bme bmeVar = (bme) this.f;
        ImageReceiver imageReceiver = bmeVar.T;
        float f9 = bmeVar.e;
        x97 x97Var = bmeVar.W;
        x97 x97Var2 = bmeVar.V;
        float f10 = bmeVar.d;
        float f11 = bmeVar.c;
        byte b2 = bmeVar.O;
        RectF rectF = bmeVar.w;
        if (!bmeVar.d0 && bmeVar.H == null) {
            f2 = f9;
            f3 = f10;
        } else {
            gg2 gg2Var = bmeVar.K;
            w24 w24Var = (w24) gg2Var.a.f.get(gg2Var.c);
            if (bmeVar.K.a.m()) {
                i = aje.u0(aje.xi, bmeVar.y);
            } else {
                i = w24Var.j;
            }
            paint3.setColor(i);
            paint3.setAlpha((int) (bmeVar.Q * f * 255.0f));
            f2 = f9;
            f3 = f10;
            float z = rh4.z(1.0f, bmeVar.Q, nm.M(4.0f), paint3.getStrokeWidth() * 0.5f);
            rectF.set(z, z, bmeVar.getWidth() - z, bmeVar.getHeight() - z);
            float f12 = bmeVar.a;
            canvas.drawRoundRect(rectF, f12, f12, paint3);
        }
        int i2 = (int) (f * 255.0f);
        paint.setAlpha(i2);
        paint2.setAlpha(i2);
        rectF.set(f11, f11, bmeVar.getWidth() - f11, bmeVar.getHeight() - f11);
        x24 x24Var = bmeVar.K.a;
        if (x24Var != null) {
            if (x24Var.m()) {
                bmeVar.K.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    bmeVar.K.getClass();
                    return;
                }
                float M = nm.M(8.0f) + f11;
                if (b2 == 3) {
                    f4 = 5.0f;
                } else {
                    f4 = 22.0f;
                }
                float M2 = nm.M(f4) + f11;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * bmeVar.getMeasuredHeight();
                    f5 = 5.0f;
                    rectF.set(bmeVar.getMeasuredWidth() - (bmeVar.getMeasuredWidth() * 0.65f), M, bmeVar.getMeasuredWidth() - (bmeVar.getMeasuredWidth() * 0.1f), bmeVar.getMeasuredHeight() * 0.32f);
                } else {
                    f5 = 5.0f;
                    if (b2 == 3) {
                        f6 = 1.2f;
                    } else {
                        f6 = 1.0f;
                    }
                    rectF.set(M2, M, (f6 * f2) + M2, M + f3);
                }
                if (b2 == 3) {
                    paint = paint2;
                }
                if (b2 != 0 && b2 != 3) {
                    f7 = 2.0f;
                    x97Var2.setBounds((int) rectF.left, ((int) rectF.top) - nm.M(2.0f), nm.M(4.0f) + ((int) rectF.right), nm.M(2.0f) + ((int) rectF.bottom));
                    x97Var2.Q = (int) (rectF.height() * 0.5f);
                    x97Var2.c(canvas, paint);
                } else {
                    f7 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, paint);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(bmeVar.getMeasuredWidth() * 0.1f, bmeVar.getMeasuredHeight() * 0.35f, bmeVar.getMeasuredWidth() * 0.65f, bmeVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f11 + nm.M(f5);
                    float M4 = f3 + nm.M(4.0f) + M;
                    b = 3;
                    if (b2 == 3) {
                        f8 = 0.8f;
                    } else {
                        f8 = 1.0f;
                    }
                    rectF.set(M3, M4, (f2 * f8) + M3, M4 + f3);
                }
                if (b2 != 0 && b2 != b) {
                    x97Var.setBounds(((int) rectF.left) - nm.M(4.0f), ((int) rectF.top) - nm.M(f7), (int) rectF.right, nm.M(f7) + ((int) rectF.bottom));
                    x97Var.Q = (int) (rectF.height() * 0.5f);
                    x97Var.c(canvas, paint2);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, paint2);
                if (bmeVar.b0 != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f7) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f7);
                    rectF.set(height - nm.M(8.0f), centerY - nm.M(8.0f), height + nm.M(8.0f), nm.M(8.0f) + centerY);
                    imageReceiver.i0(rectF);
                    imageReceiver.g(canvas);
                    Drawable drawable = (Drawable) this.e;
                    if (drawable == null) {
                        drawable = bmeVar.getContext().getDrawable(2131231982).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - nm.M(8.0f), i4 - nm.M(8.0f), nm.M(8.0f) + i3, nm.M(8.0f) + i4);
                    ((Drawable) this.e).draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (bmeVar.a0 == null) {
            float f13 = bmeVar.b;
            canvas.drawRoundRect(rectF, f13, f13, bmeVar.s);
            canvas.save();
            StaticLayout b3 = bme.b(bmeVar);
            canvas.translate((bmeVar.getWidth() - b3.getWidth()) * 0.5f, nm.M(18.0f));
            b3.draw(canvas);
            canvas.restore();
        }
    }

    public final void f(Canvas canvas, float f) {
        x24 x24Var;
        int[] iArr;
        int i;
        bme bmeVar = (bme) this.f;
        float f2 = bmeVar.b;
        Paint paint = bmeVar.r;
        if (((Drawable) this.d) != null) {
            canvas.save();
            canvas.clipPath(bme.a(bmeVar));
            Drawable drawable = (Drawable) this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = ((Drawable) this.d).getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > bmeVar.getWidth() / bmeVar.getHeight()) {
                    int width = (int) ((bmeVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - bmeVar.getWidth()) / 2;
                    ((Drawable) this.d).setBounds(width2, 0, width + width2, bmeVar.getHeight());
                } else {
                    int height = (int) ((bmeVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (bmeVar.getHeight() - height) / 2;
                    ((Drawable) this.d).setBounds(0, height2, bmeVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, bmeVar.getWidth(), bmeVar.getHeight());
            }
            ((Drawable) this.d).setAlpha((int) (255.0f * f));
            ((Drawable) this.d).draw(canvas);
            Drawable drawable2 = (Drawable) this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof wn7) && (i = (iArr = ((wn7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = bmeVar.c;
                RectF rectF = nm.P;
                rectF.set(f3, f3, bmeVar.getWidth() - f3, bmeVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        gg2 gg2Var = bmeVar.K;
        if (gg2Var != null && (x24Var = gg2Var.a) != null && x24Var.m() && bmeVar.R != null) {
            return;
        }
        canvas.drawRoundRect(bmeVar.w, f2, f2, bmeVar.s);
    }

    public final lu6 h(lu6 lu6Var) {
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

    public final ColorStateList j(Context context, int i) {
        if (i == 2131230803) {
            return pe.g(context, 2131099669);
        }
        if (i == 2131230849) {
            return pe.g(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = dme.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = dme.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = dme.e;
                iArr2[1] = dme.c(context, 2130968727);
                iArr[2] = dme.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = dme.b;
                iArr2[0] = dme.b(context, 2130968734);
                iArr[1] = dme.e;
                iArr2[1] = dme.c(context, 2130968727);
                iArr[2] = dme.f;
                iArr2[2] = dme.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, dme.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, dme.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return dme.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return pe.g(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return pe.g(context, 2131099667);
                }
                if (i == 2131230841) {
                    return pe.g(context, 2131099670);
                }
                return null;
            }
            return pe.g(context, 2131099671);
        }
    }

    public final void l(float f, float f2, float f3, float f4) {
        RectF rectF = nm.P;
        rectF.set(f, f2, f3, f4);
        RectF rectF2 = (RectF) this.d;
        if (rectF2.top == rectF.top && rectF2.bottom == rectF.bottom && rectF2.left == rectF.left && rectF2.right == rectF.right) {
            return;
        }
        rectF2.set(rectF);
        t();
    }

    public final void m(String str, Bundle bundle, boolean z) {
        String str2;
        String str3;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        dn4 dn4Var = (dn4) this.a;
        dn4Var.a();
        bundle.putString("gmp_app_id", dn4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((im7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((im7) this.b).a());
        im7 im7Var = (im7) this.b;
        synchronized (im7Var) {
            if (((String) im7Var.e) == null) {
                im7Var.f();
            }
            str2 = (String) im7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        dn4 dn4Var2 = (dn4) this.a;
        dn4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(dn4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            dn4 dn4Var3 = (dn4) this.a;
            dn4Var3.a();
            bundle.putString("Goog-Api-Key", dn4Var3.c.a);
        }
        try {
            String str4 = ((bc0) Tasks.await(((ln4) ((mn4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((ln4) ((mn4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        fm5 fm5Var = (fm5) ((n59) this.e).get();
        hg3 hg3Var = (hg3) ((n59) this.d).get();
        if (fm5Var != null && hg3Var != null) {
            int a = ((xd3) fm5Var).a();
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
                bundle.putString("Firebase-Client", hg3Var.a());
            }
        }
    }

    public final void n(float f, float f2, float f3, float f4) {
        Matrix matrix = (Matrix) this.f;
        matrix.reset();
        Bitmap bitmap = (Bitmap) this.c;
        matrix.postRotate(f4, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        matrix.postScale(f3, f3);
        matrix.postTranslate(f, f2);
        ((BitmapShader) this.e).setLocalMatrix(matrix);
    }

    public final void p() {
        LocationManager locationManager = (LocationManager) this.b;
        if (locationManager == null) {
            locationManager = (LocationManager) a.b.getSystemService("location");
            this.b = locationManager;
        }
        try {
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (ck6) this.c);
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (ck6) this.d);
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            tg4.g(e3, true);
        }
        i7a i7aVar = (i7a) this.e;
        if (i7aVar != null) {
            nm.r(i7aVar);
        }
        i7a i7aVar2 = new i7a(this, (byte) 11);
        this.e = i7aVar2;
        nm.i3(i7aVar2, 5000L);
    }

    public void q() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        i7a i7aVar = (i7a) this.e;
        if (i7aVar != null) {
            nm.r(i7aVar);
        }
        c();
    }

    public final void r(boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.b;
        ArrayList arrayList3 = (ArrayList) this.a;
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ValueAnimator) arrayList3.get(i)).cancel();
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) ((ArrayList) this.d).get(i)).floatValue(), 0.0f);
                ofFloat.addUpdateListener(new scb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new scb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new scb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean s(nz4 nz4Var, fz4 fz4Var) {
        lu6 lu6Var;
        if (nz4Var != null && nz4Var != ((nz4) this.b)) {
            this.b = nz4Var;
            ((mk4) this.a).q2(nz4Var, fz4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = v(nz4Var.h, identityHashMap);
            this.e = v(nz4Var.i, identityHashMap);
            this.c = identityHashMap;
            ly4 ly4Var = nz4Var.e;
            if (ly4Var != null) {
                lu6Var = (lu6) identityHashMap.get(ly4Var);
            } else {
                lu6Var = null;
            }
            this.f = lu6Var;
            ly4 ly4Var2 = nz4Var.f;
            if (ly4Var2 != null) {
                lu6 lu6Var2 = (lu6) identityHashMap.get(ly4Var2);
            }
            ly4 ly4Var3 = nz4Var.g;
            if (ly4Var3 != null) {
                lu6 lu6Var3 = (lu6) identityHashMap.get(ly4Var3);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void t() {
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

    public final void u(cne cneVar) {
        dv5 dv5Var;
        wq wqVar = new wq(4);
        if (((dv5) this.b).isEmpty()) {
            a(wqVar, (a67) this.e, cneVar);
            if (!Objects.equals((a67) this.f, (a67) this.e)) {
                a(wqVar, (a67) this.f, cneVar);
            }
            if (!Objects.equals((a67) this.d, (a67) this.e) && !Objects.equals((a67) this.d, (a67) this.f)) {
                a(wqVar, (a67) this.d, cneVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((dv5) this.b).size();
                dv5Var = (dv5) this.b;
                if (i >= size) {
                    break;
                }
                a(wqVar, (a67) dv5Var.get(i), cneVar);
                i++;
            }
            if (!dv5Var.contains((a67) this.d)) {
                a(wqVar, (a67) this.d, cneVar);
            }
        }
        this.c = wqVar.d(true);
    }

    public final ArrayList v(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ly4 ly4Var = (ly4) list.get(i);
            lu6 lu6Var = (lu6) ((IdentityHashMap) this.c).get(ly4Var);
            if (lu6Var == null) {
                lu6Var = new lu6(ly4Var, (mk4) this.a);
            }
            identityHashMap.put(ly4Var, lu6Var);
            arrayList.add(lu6Var);
        }
        return arrayList;
    }

    @Override
    public final void a0(float f, int i) {
    }

    public qq(int i, int i2) {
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
        t();
    }

    public qq(it6 it6Var, MediaFormat mediaFormat, dt4 dt4Var, Surface surface, MediaCrypto mediaCrypto, dp6 dp6Var) {
        this.a = it6Var;
        this.b = mediaFormat;
        this.c = dt4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = dp6Var;
    }

    public qq(zv1 zv1Var) {
        this.f = zv1Var;
        h63 h63Var = h63.h;
        this.d = new fo0(0, this, h63Var, 320L, true);
        this.e = new fo0(1, this, h63Var, 320L, true);
    }

    public qq(bme bmeVar) {
        this.f = bmeVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
    }

    public qq(rfa rfaVar) {
        this.c = new ck6(this, (byte) 1);
        this.d = new ck6(this, (byte) 1);
        this.a = rfaVar;
    }
}
