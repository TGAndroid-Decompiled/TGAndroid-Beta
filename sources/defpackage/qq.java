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
public class qq implements lc4 {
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
                this.a = new nk4((byte) 3);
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
        int c = bpe.c(context, 2130968728);
        return new ColorStateList(new int[][]{bpe.b, bpe.d, bpe.c, bpe.f}, new int[]{bpe.b(context, 2130968726), so2.l(c, i), so2.l(c, i), i});
    }

    public static h77 g(fa4 fa4Var, fv5 fv5Var, h77 h77Var, aqe aqeVar) {
        Object l;
        int i;
        dqe y0 = fa4Var.y0();
        int A = fa4Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!fa4Var.m() && !y0.p()) {
            i = y0.f(A, aqeVar, false).b(lbf.X(fa4Var.k()) - aqeVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < fv5Var.size(); i3++) {
            h77 h77Var2 = (h77) fv5Var.get(i3);
            if (k(h77Var2, l, fa4Var.m(), fa4Var.k0(), fa4Var.L(), i2)) {
                return h77Var2;
            }
        }
        if (!fv5Var.isEmpty() || h77Var == null || !k(h77Var, l, fa4Var.m(), fa4Var.k0(), fa4Var.L(), i2)) {
            return null;
        }
        return h77Var;
    }

    public static LayerDrawable i(pn9 pn9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = pn9Var.g(context, 2131230846);
        Drawable g2 = pn9Var.g(context, 2131230847);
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

    public static boolean k(h77 h77Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = h77Var.a;
        int i4 = h77Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || h77Var.c != i2) {
            if (z || i4 != -1 || h77Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void o(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = tu3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = rq.b;
        }
        PorterDuff.Mode mode2 = rq.b;
        synchronized (rq.class) {
            h = pn9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        ((TextView) this.b).setAlpha(nm.V1(0.5f, 1.0f, ((fo0) this.e).e));
        ((zv1) this.f).c(this);
    }

    public final void a(wq wqVar, h77 h77Var, dqe dqeVar) {
        if (h77Var != null) {
            if (dqeVar.b(h77Var.a) != -1) {
                wqVar.x(h77Var, dqeVar);
                return;
            }
            dqe dqeVar2 = (dqe) ((lj9) this.c).get(h77Var);
            if (dqeVar2 != null) {
                wqVar.x(h77Var, dqeVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((xk6) this.c);
        ((LocationManager) this.b).removeUpdates((xk6) this.d);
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
        zoe zoeVar = (zoe) this.f;
        ImageReceiver imageReceiver = zoeVar.T;
        float f9 = zoeVar.e;
        db7 db7Var = zoeVar.W;
        db7 db7Var2 = zoeVar.V;
        float f10 = zoeVar.d;
        float f11 = zoeVar.c;
        byte b2 = zoeVar.O;
        RectF rectF = zoeVar.w;
        if (!zoeVar.d0 && zoeVar.H == null) {
            f2 = f9;
            f3 = f10;
        } else {
            hg2 hg2Var = zoeVar.K;
            x24 x24Var = (x24) hg2Var.a.f.get(hg2Var.c);
            if (zoeVar.K.a.m()) {
                i = yle.u0(yle.xi, zoeVar.y);
            } else {
                i = x24Var.j;
            }
            paint3.setColor(i);
            paint3.setAlpha((int) (zoeVar.Q * f * 255.0f));
            f2 = f9;
            f3 = f10;
            float z = sh4.z(1.0f, zoeVar.Q, nm.M(4.0f), paint3.getStrokeWidth() * 0.5f);
            rectF.set(z, z, zoeVar.getWidth() - z, zoeVar.getHeight() - z);
            float f12 = zoeVar.a;
            canvas.drawRoundRect(rectF, f12, f12, paint3);
        }
        int i2 = (int) (f * 255.0f);
        paint.setAlpha(i2);
        paint2.setAlpha(i2);
        rectF.set(f11, f11, zoeVar.getWidth() - f11, zoeVar.getHeight() - f11);
        y24 y24Var = zoeVar.K.a;
        if (y24Var != null) {
            if (y24Var.m()) {
                zoeVar.K.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    zoeVar.K.getClass();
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
                    M = 0.12f * zoeVar.getMeasuredHeight();
                    f5 = 5.0f;
                    rectF.set(zoeVar.getMeasuredWidth() - (zoeVar.getMeasuredWidth() * 0.65f), M, zoeVar.getMeasuredWidth() - (zoeVar.getMeasuredWidth() * 0.1f), zoeVar.getMeasuredHeight() * 0.32f);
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
                    db7Var2.setBounds((int) rectF.left, ((int) rectF.top) - nm.M(2.0f), nm.M(4.0f) + ((int) rectF.right), nm.M(2.0f) + ((int) rectF.bottom));
                    db7Var2.Q = (int) (rectF.height() * 0.5f);
                    db7Var2.c(canvas, paint);
                } else {
                    f7 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, paint);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(zoeVar.getMeasuredWidth() * 0.1f, zoeVar.getMeasuredHeight() * 0.35f, zoeVar.getMeasuredWidth() * 0.65f, zoeVar.getMeasuredHeight() * 0.55f);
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
                    db7Var.setBounds(((int) rectF.left) - nm.M(4.0f), ((int) rectF.top) - nm.M(f7), (int) rectF.right, nm.M(f7) + ((int) rectF.bottom));
                    db7Var.Q = (int) (rectF.height() * 0.5f);
                    db7Var.c(canvas, paint2);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, paint2);
                if (zoeVar.b0 != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f7) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f7);
                    rectF.set(height - nm.M(8.0f), centerY - nm.M(8.0f), height + nm.M(8.0f), nm.M(8.0f) + centerY);
                    imageReceiver.i0(rectF);
                    imageReceiver.g(canvas);
                    Drawable drawable = (Drawable) this.e;
                    if (drawable == null) {
                        drawable = zoeVar.getContext().getDrawable(2131231982).mutate();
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
        if (zoeVar.a0 == null) {
            float f13 = zoeVar.b;
            canvas.drawRoundRect(rectF, f13, f13, zoeVar.s);
            canvas.save();
            StaticLayout b3 = zoe.b(zoeVar);
            canvas.translate((zoeVar.getWidth() - b3.getWidth()) * 0.5f, nm.M(18.0f));
            b3.draw(canvas);
            canvas.restore();
        }
    }

    public final void f(Canvas canvas, float f) {
        y24 y24Var;
        int[] iArr;
        int i;
        zoe zoeVar = (zoe) this.f;
        float f2 = zoeVar.b;
        Paint paint = zoeVar.r;
        if (((Drawable) this.d) != null) {
            canvas.save();
            canvas.clipPath(zoe.a(zoeVar));
            Drawable drawable = (Drawable) this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = ((Drawable) this.d).getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > zoeVar.getWidth() / zoeVar.getHeight()) {
                    int width = (int) ((zoeVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - zoeVar.getWidth()) / 2;
                    ((Drawable) this.d).setBounds(width2, 0, width + width2, zoeVar.getHeight());
                } else {
                    int height = (int) ((zoeVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (zoeVar.getHeight() - height) / 2;
                    ((Drawable) this.d).setBounds(0, height2, zoeVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, zoeVar.getWidth(), zoeVar.getHeight());
            }
            ((Drawable) this.d).setAlpha((int) (255.0f * f));
            ((Drawable) this.d).draw(canvas);
            Drawable drawable2 = (Drawable) this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof bp7) && (i = (iArr = ((bp7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = zoeVar.c;
                RectF rectF = nm.P;
                rectF.set(f3, f3, zoeVar.getWidth() - f3, zoeVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        hg2 hg2Var = zoeVar.K;
        if (hg2Var != null && (y24Var = hg2Var.a) != null && y24Var.m() && zoeVar.R != null) {
            return;
        }
        canvas.drawRoundRect(zoeVar.w, f2, f2, zoeVar.s);
    }

    public final rv6 h(rv6 rv6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (rv6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                rv6 rv6Var2 = (rv6) arrayList.get(i);
                if (rv6Var2 == rv6Var || (rv6Var2.a == rv6Var.a && rv6Var2.b == rv6Var.b)) {
                    return rv6Var2;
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
            ColorStateList d = bpe.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = bpe.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = bpe.e;
                iArr2[1] = bpe.c(context, 2130968727);
                iArr[2] = bpe.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = bpe.b;
                iArr2[0] = bpe.b(context, 2130968734);
                iArr[1] = bpe.e;
                iArr2[1] = bpe.c(context, 2130968727);
                iArr[2] = bpe.f;
                iArr2[2] = bpe.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, bpe.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, bpe.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return bpe.d(context, 2130968729);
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
        en4 en4Var = (en4) this.a;
        en4Var.a();
        bundle.putString("gmp_app_id", en4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((nn7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((nn7) this.b).a());
        nn7 nn7Var = (nn7) this.b;
        synchronized (nn7Var) {
            if (((String) nn7Var.e) == null) {
                nn7Var.f();
            }
            str2 = (String) nn7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        en4 en4Var2 = (en4) this.a;
        en4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(en4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            en4 en4Var3 = (en4) this.a;
            en4Var3.a();
            bundle.putString("Goog-Api-Key", en4Var3.c.a);
        }
        try {
            String str4 = ((bc0) Tasks.await(((mn4) ((nn4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((mn4) ((nn4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        hm5 hm5Var = (hm5) ((f79) this.e).get();
        ig3 ig3Var = (ig3) ((f79) this.d).get();
        if (hm5Var != null && ig3Var != null) {
            int a = ((yd3) hm5Var).a();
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
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (xk6) this.c);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (xk6) this.d);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            ug4.g(e3, true);
        }
        l8a l8aVar = (l8a) this.e;
        if (l8aVar != null) {
            nm.r(l8aVar);
        }
        l8a l8aVar2 = new l8a(this, (byte) 13);
        this.e = l8aVar2;
        nm.i3(l8aVar2, 5000L);
    }

    public void q() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        l8a l8aVar = (l8a) this.e;
        if (l8aVar != null) {
            nm.r(l8aVar);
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
                ofFloat.addUpdateListener(new leb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new leb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new leb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean s(oz4 oz4Var, gz4 gz4Var) {
        rv6 rv6Var;
        if (oz4Var != null && oz4Var != ((oz4) this.b)) {
            this.b = oz4Var;
            ((nk4) this.a).q2(oz4Var, gz4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = v(oz4Var.h, identityHashMap);
            this.e = v(oz4Var.i, identityHashMap);
            this.c = identityHashMap;
            my4 my4Var = oz4Var.e;
            if (my4Var != null) {
                rv6Var = (rv6) identityHashMap.get(my4Var);
            } else {
                rv6Var = null;
            }
            this.f = rv6Var;
            my4 my4Var2 = oz4Var.f;
            if (my4Var2 != null) {
                rv6 rv6Var2 = (rv6) identityHashMap.get(my4Var2);
            }
            my4 my4Var3 = oz4Var.g;
            if (my4Var3 != null) {
                rv6 rv6Var3 = (rv6) identityHashMap.get(my4Var3);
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

    public final void u(dqe dqeVar) {
        fv5 fv5Var;
        wq wqVar = new wq(4);
        if (((fv5) this.b).isEmpty()) {
            a(wqVar, (h77) this.e, dqeVar);
            if (!Objects.equals((h77) this.f, (h77) this.e)) {
                a(wqVar, (h77) this.f, dqeVar);
            }
            if (!Objects.equals((h77) this.d, (h77) this.e) && !Objects.equals((h77) this.d, (h77) this.f)) {
                a(wqVar, (h77) this.d, dqeVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((fv5) this.b).size();
                fv5Var = (fv5) this.b;
                if (i >= size) {
                    break;
                }
                a(wqVar, (h77) fv5Var.get(i), dqeVar);
                i++;
            }
            if (!fv5Var.contains((h77) this.d)) {
                a(wqVar, (h77) this.d, dqeVar);
            }
        }
        this.c = wqVar.d(true);
    }

    public final ArrayList v(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            my4 my4Var = (my4) list.get(i);
            rv6 rv6Var = (rv6) ((IdentityHashMap) this.c).get(my4Var);
            if (rv6Var == null) {
                rv6Var = new rv6(my4Var, (nk4) this.a);
            }
            identityHashMap.put(my4Var, rv6Var);
            arrayList.add(rv6Var);
        }
        return arrayList;
    }

    @Override
    public final void V(float f, int i) {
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

    public qq(pu6 pu6Var, MediaFormat mediaFormat, et4 et4Var, Surface surface, MediaCrypto mediaCrypto, yp6 yp6Var) {
        this.a = pu6Var;
        this.b = mediaFormat;
        this.c = et4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = yp6Var;
    }

    public qq(zv1 zv1Var) {
        this.f = zv1Var;
        i63 i63Var = i63.h;
        this.d = new fo0(0, this, i63Var, 320L, true);
        this.e = new fo0(1, this, i63Var, 320L, true);
    }

    public qq(zoe zoeVar) {
        this.f = zoeVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
    }

    public qq(kha khaVar) {
        this.c = new xk6(this, (byte) 1);
        this.d = new xk6(this, (byte) 1);
        this.a = khaVar;
    }
}
