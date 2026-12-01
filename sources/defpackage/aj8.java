package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class aj8 {
    public final xi8 a;
    public final ld3 b;
    public byte c = 0;
    public byte d = 0;
    public xn4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public aj8(ld3 ld3Var, xi8 xi8Var) {
        this.b = ld3Var;
        this.a = xi8Var;
    }

    public final void a(shc shcVar) {
        xn4 xn4Var;
        if (this.c == 1 && (xn4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            xn4Var.N = true;
            xn4Var.d();
            gl.e3(new oh4(xn4Var, shcVar, (byte) 7), 100L);
            this.b.d();
        }
    }

    public final void b() {
        c(true, false);
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        byte b = this.c;
        if (b == 3) {
            return;
        }
        this.c = (byte) 3;
        this.f = z2;
        xn4 xn4Var = this.e;
        ld3 ld3Var = this.b;
        xi8 xi8Var = this.a;
        if (xn4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(xi8Var);
            a78 a78Var = new a78(xi8Var, (byte) 27);
            if (!xn4Var.N) {
                xn4Var.N = true;
                xn4Var.d();
                tua tuaVar = xn4Var.G;
                if (tuaVar != null) {
                    tuaVar.d();
                    xn4Var.H.d();
                }
                if (z3 && xn4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(q53.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(xn4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(xn4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(xn4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(xn4Var, a78Var, (byte) 21));
                    animatorSet.start();
                } else {
                    xn4Var.f(a78Var);
                }
            }
            ld3Var.g(this, b);
            return;
        }
        xi8Var.d0();
        ld3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        xn4 xn4Var = this.e;
        if (xn4Var != null) {
            try {
                ImageView imageView = xn4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (xn4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) xn4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                bj8 bj8Var = xn4Var.l;
                if (bj8Var != null && bj8Var.isAvailable()) {
                    return xn4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                ae4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        xn4 xn4Var = this.e;
        if (xn4Var != null) {
            xn4Var.l();
        }
        this.b.d();
    }

    public final boolean f() {
        if (this.c != 3) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if (this.e != null) {
            byte b = this.c;
            if (b == 1 || (b == 2 && this.d == 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h() {
        byte b = this.c;
        if (b == 3) {
            return;
        }
        if (b != 0) {
            b();
            return;
        }
        this.c = (byte) 3;
        this.b.g(this, 0);
    }

    public final bj8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        ld3 ld3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            ld3 ld3Var2 = this.b;
            ArrayList arrayList = (ArrayList) ld3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                aj8 aj8Var = (aj8) arrayList.get(size);
                if (aj8Var != this && aj8Var.g() && aj8Var.a.O() == this.a.O()) {
                    aj8Var.b();
                }
            }
            final xn4 xn4Var = new xn4(this, activity);
            this.e = xn4Var;
            RectF rectF = new RectF();
            xi8 xi8Var = xn4Var.b;
            boolean z2 = xn4Var.d;
            if (z2) {
                float M = gl.M(126.0f);
                SharedPreferences sharedPreferences = tn4.b(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = xn4.p(f4, M);
                } else {
                    n = (gl.q.x - M) - xn4.n();
                }
                if (f5 != -1.0f) {
                    e = xn4.e(f5, M);
                } else {
                    e = xn4.e(xn4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + gl.m;
                rectF.set(n, f6, n + M, M + f6);
                xn4Var.D = 1.0f;
                xn4Var.C = 1.0f;
            } else {
                xn4.k(rectF, xi8Var.R(), xi8Var.n0());
                xn4Var.C = tn4.b(z2).a.getFloat("scale_factor", 1.0f);
                Point point = gl.q;
                xn4Var.D = (Math.min(point.x, point.y) - (xn4.n() * 2.0f)) / xn4Var.i();
            }
            xn4Var.A = (int) rectF.width();
            xn4Var.B = (int) rectF.height();
            xn4Var.E = rectF.left;
            xn4Var.F = rectF.top - gl.m;
            int R = xi8Var.R();
            int n0 = xi8Var.n0();
            if (R > 0 && n0 > 0) {
                f = n0 / R;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            vjc vjcVar = xn4Var.I;
            vjcVar.q = f2;
            vjcVar.a();
            tua tuaVar = new tua(xn4Var, xn4.W);
            uua uuaVar = new uua();
            uuaVar.a(0.75f);
            uuaVar.b(650.0f);
            tuaVar.m = uuaVar;
            tuaVar.a(new yt3() {
                @Override
                public final void a(tua tuaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    xn4 xn4Var2 = xn4Var;
                    switch (b2) {
                        case 0:
                            tn4.b(xn4Var2.d).a.edit().putFloat("x", f7).apply();
                            xn4Var2.a.b.d();
                            return;
                        default:
                            tn4.b(xn4Var2.d).a.edit().putFloat("y", f7).apply();
                            xn4Var2.a.b.d();
                            return;
                    }
                }
            });
            xn4Var.G = tuaVar;
            tua tuaVar2 = new tua(xn4Var, xn4.X);
            uua uuaVar2 = new uua();
            uuaVar2.a(0.75f);
            uuaVar2.b(650.0f);
            tuaVar2.m = uuaVar2;
            tuaVar2.a(new yt3() {
                @Override
                public final void a(tua tuaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    xn4 xn4Var2 = xn4Var;
                    switch (b2) {
                        case 0:
                            tn4.b(xn4Var2.d).a.edit().putFloat("x", f7).apply();
                            xn4Var2.a.b.d();
                            return;
                        default:
                            tn4.b(xn4Var2.d).a.edit().putFloat("y", f7).apply();
                            xn4Var2.a.b.d();
                            return;
                    }
                }
            });
            xn4Var.H = tuaVar2;
            Activity activity2 = xn4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new s43(xn4Var, (byte) 1));
            xn4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            xn4Var.s.setStylusScaleEnabled(false);
            xn4Var.t = new uh4(activity2, new sn4(xn4Var, scaledTouchSlop));
            xn4Var.k = new on4(xn4Var, activity2, (byte) 1);
            wn4 wn4Var = new wn4(xn4Var, activity2);
            xn4Var.j = wn4Var;
            wn4Var.addView(xn4Var.k, uxe.c(-1.0f, -1));
            on4 on4Var = xn4Var.k;
            if (z2) {
                on4Var.setOutlineProvider(bnc.a);
            } else {
                xi xiVar = bnc.a;
                on4Var.setOutlineProvider(new zmc(0, gl.M(10.0f)));
                aub.h(ctb.Xg, null, xn4Var.k);
            }
            xn4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            xn4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            xn4Var.n.setVisibility(8);
            xn4Var.k.addView(xn4Var.n, uxe.c(-1.0f, -1));
            if (z2) {
                un4 un4Var = new un4(xn4Var, activity2);
                xn4Var.r = un4Var;
                xn4Var.k.addView(un4Var, uxe.c(-1.0f, -1));
                ld3Var = ld3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                vjcVar.n = new mi4(xn4Var, (byte) 1);
                xn4Var.o = new on4(xn4Var, activity2, (byte) 0);
                on4 on4Var2 = xn4Var.o;
                Objects.requireNonNull(on4Var2);
                xn4Var.J = new w3a(new ql4(on4Var2, (byte) 1), true);
                xn4Var.o.setWillNotDraw(false);
                xn4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                xn4Var.o.addView(view, uxe.c(-1.0f, -1));
                int M2 = gl.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232566);
                int i4 = ctb.Yg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                aub.s(imageView2, i4, null, mode);
                int i5 = ctb.i6;
                ld3Var = ld3Var2;
                rf0 f0 = ctb.f0(ctb.w0(null, i5, false), 1, -1);
                wtb M3 = aub.M(i5);
                imageView2.setBackground(f0);
                aub.j(imageView2, f0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        xn4 xn4Var2 = xn4Var;
                        switch (b2) {
                            case 0:
                                xn4Var2.a.c(true, true);
                                return;
                            case 1:
                                aj8 aj8Var2 = xn4Var2.a;
                                if (aj8Var2.c == 1) {
                                    ld3 ld3Var3 = aj8Var2.b;
                                    a78 a78Var = new a78(aj8Var2, (byte) 28);
                                    if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                        a78Var.run();
                                        return;
                                    }
                                    ((ArrayList) ld3Var3.d).add(a78Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ae4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                xn4Var2.r();
                                return;
                        }
                    }
                });
                xn4Var.o.addView(imageView2, uxe.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232567);
                aub.s(imageView3, i4, null, mode);
                rf0 f02 = ctb.f0(ctb.w0(null, i5, false), 1, -1);
                wtb M4 = aub.M(i5);
                imageView3.setBackground(f02);
                aub.j(imageView3, f02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        xn4 xn4Var2 = xn4Var;
                        switch (b2) {
                            case 0:
                                xn4Var2.a.c(true, true);
                                return;
                            case 1:
                                aj8 aj8Var2 = xn4Var2.a;
                                if (aj8Var2.c == 1) {
                                    ld3 ld3Var3 = aj8Var2.b;
                                    a78 a78Var = new a78(aj8Var2, (byte) 28);
                                    if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                        a78Var.run();
                                        return;
                                    }
                                    ((ArrayList) ld3Var3.d).add(a78Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ae4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                xn4Var2.r();
                                return;
                        }
                    }
                });
                xn4Var.o.addView(imageView3, uxe.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                xn4Var.p = imageView4;
                aub.s(imageView4, i4, null, mode);
                aub.R(xn4Var.p, ctb.f0(ctb.w0(null, i5, false), 1, -1), null, aub.M(i5), null);
                xn4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        xn4 xn4Var2 = xn4Var;
                        switch (b2) {
                            case 0:
                                xn4Var2.a.c(true, true);
                                return;
                            case 1:
                                aj8 aj8Var2 = xn4Var2.a;
                                if (aj8Var2.c == 1) {
                                    ld3 ld3Var3 = aj8Var2.b;
                                    a78 a78Var = new a78(aj8Var2, (byte) 28);
                                    if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                        a78Var.run();
                                        return;
                                    }
                                    ((ArrayList) ld3Var3.d).add(a78Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ae4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                xn4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = xn4Var.p;
                if (xi8Var.B0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                xn4Var.o.addView(xn4Var.p, uxe.e(38, 38, 17));
                vn4 vn4Var = new vn4(xn4Var, activity2);
                xn4Var.q = vn4Var;
                if (xi8Var.B0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                vn4Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                xn4Var.o.addView(xn4Var.q, uxe.c(-1.0f, -1));
                xn4Var.k.addView(xn4Var.o, uxe.c(-1.0f, -1));
            }
            View L = xi8Var.L();
            xn4Var.m = L;
            if (L != null) {
                gl.C2(L);
                xn4Var.k.addView(xn4Var.m, 0, uxe.c(f3, i3));
            } else {
                bj8 bj8Var = new bj8(activity2);
                xn4Var.l = bj8Var;
                if (z2) {
                    bj8Var.setScaleX(1.0166667f);
                    xn4Var.l.setScaleY(1.0166667f);
                }
                xn4Var.k.addView(xn4Var.l, 0, uxe.c(-1.0f, -1));
            }
            if (bitmap != null && xn4Var.l != null) {
                xn4Var.n.setImageBitmap(bitmap);
                xn4Var.n.setVisibility(0);
                xn4Var.l.setFirstFrameCallback(new mn4(xn4Var, (byte) 3));
            }
            xn4Var.a();
            if (z) {
                xn4Var.j.setAlpha(0.0f);
                xn4Var.j.setScaleX(0.1f);
                xn4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(q53.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(xn4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(xn4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(xn4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            xn4Var.l();
            bj8 bj8Var2 = xn4Var.l;
            this.c = b;
            ld3Var.d();
            return bj8Var2;
        }
        s5d.g(this.c, "startFloating in state ");
        return null;
    }
}
