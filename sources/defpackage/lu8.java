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
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class lu8 {
    public final iu8 a;
    public final xh3 b;
    public byte c = 0;
    public byte d = 0;
    public qu4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public lu8(xh3 xh3Var, iu8 iu8Var) {
        this.b = xh3Var;
        this.a = iu8Var;
    }

    public final void a(cxc cxcVar) {
        qu4 qu4Var;
        if (this.c == 1 && (qu4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            qu4Var.O = true;
            qu4Var.d();
            cn.h3(new jn4(qu4Var, cxcVar, (byte) 16), 100L);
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
        qu4 qu4Var = this.e;
        xh3 xh3Var = this.b;
        iu8 iu8Var = this.a;
        if (qu4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(iu8Var);
            uo8 uo8Var = new uo8(iu8Var, (byte) 18);
            if (!qu4Var.O) {
                qu4Var.O = true;
                qu4Var.d();
                h8b h8bVar = qu4Var.H;
                if (h8bVar != null) {
                    h8bVar.d();
                    qu4Var.I.d();
                }
                if (z3 && qu4Var.i) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(k93.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(qu4Var.k, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(qu4Var.k, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(qu4Var.k, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(qu4Var, uo8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    qu4Var.f(uo8Var);
                }
            }
            xh3Var.g(this, b);
            return;
        }
        iu8Var.g0();
        xh3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        qu4 qu4Var = this.e;
        if (qu4Var != null) {
            try {
                ImageView imageView = qu4Var.o;
                if (imageView != null && imageView.getVisibility() == 0 && (qu4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) qu4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                mu8 mu8Var = qu4Var.m;
                if (mu8Var != null && mu8Var.isAvailable()) {
                    return qu4Var.m.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                rk4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        qu4 qu4Var = this.e;
        if (qu4Var != null) {
            qu4Var.l();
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

    public final mu8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        xh3 xh3Var;
        int i;
        int i2;
        float f3;
        int i3;
        int i4;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            xh3 xh3Var2 = this.b;
            ArrayList arrayList = (ArrayList) xh3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                lu8 lu8Var = (lu8) arrayList.get(size);
                if (lu8Var != this && lu8Var.g() && lu8Var.a.T() == this.a.T()) {
                    lu8Var.b();
                }
            }
            final qu4 qu4Var = new qu4(this, activity);
            this.e = qu4Var;
            RectF rectF = new RectF();
            iu8 iu8Var = qu4Var.b;
            boolean z2 = qu4Var.d;
            if (z2) {
                float M = cn.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) sp4.A(true).b;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = qu4.p(f4, M);
                } else {
                    n = (cn.q.x - M) - qu4.n();
                }
                if (f5 != -1.0f) {
                    e = qu4.e(f5, M);
                } else {
                    e = qu4.e(qu4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + cn.m;
                rectF.set(n, f6, n + M, M + f6);
                qu4Var.E = 1.0f;
                qu4Var.D = 1.0f;
            } else {
                qu4.k(rectF, iu8Var.Y(), iu8Var.q0());
                qu4Var.D = ((SharedPreferences) sp4.A(z2).b).getFloat("scale_factor", 1.0f);
                Point point = cn.q;
                qu4Var.E = (Math.min(point.x, point.y) - (qu4.n() * 2.0f)) / qu4Var.i();
            }
            qu4Var.B = (int) rectF.width();
            qu4Var.C = (int) rectF.height();
            qu4Var.F = rectF.left;
            qu4Var.G = rectF.top - cn.m;
            int Y = iu8Var.Y();
            int q0 = iu8Var.q0();
            if (Y > 0 && q0 > 0) {
                f = q0 / Y;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            hzc hzcVar = qu4Var.J;
            hzcVar.q = f2;
            hzcVar.a();
            h8b h8bVar = new h8b(qu4Var, qu4.X);
            i8b i8bVar = new i8b();
            i8bVar.a(0.75f);
            i8bVar.b(650.0f);
            h8bVar.m = i8bVar;
            h8bVar.a(new jz3() {
                @Override
                public final void a(h8b h8bVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    qu4 qu4Var2 = qu4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) sp4.A(qu4Var2.d).b).edit().putFloat("x", f7).apply();
                            qu4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) sp4.A(qu4Var2.d).b).edit().putFloat("y", f7).apply();
                            qu4Var2.a.b.d();
                            return;
                    }
                }
            });
            qu4Var.H = h8bVar;
            h8b h8bVar2 = new h8b(qu4Var, qu4.Y);
            i8b i8bVar2 = new i8b();
            i8bVar2.a(0.75f);
            i8bVar2.b(650.0f);
            h8bVar2.m = i8bVar2;
            h8bVar2.a(new jz3() {
                @Override
                public final void a(h8b h8bVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    qu4 qu4Var2 = qu4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) sp4.A(qu4Var2.d).b).edit().putFloat("x", f7).apply();
                            qu4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) sp4.A(qu4Var2.d).b).edit().putFloat("y", f7).apply();
                            qu4Var2.a.b.d();
                            return;
                    }
                }
            });
            qu4Var.I = h8bVar2;
            Activity activity2 = qu4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new m83(qu4Var, (byte) 1));
            qu4Var.t = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            qu4Var.t.setStylusScaleEnabled(false);
            qu4Var.u = new mo4(activity2, new nu4(qu4Var, scaledTouchSlop));
            qu4Var.l = new ju4(qu4Var, activity2, (byte) 1);
            pu4 pu4Var = new pu4(qu4Var, activity2);
            qu4Var.k = pu4Var;
            pu4Var.addView(qu4Var.l, eff.c(-1.0f, -1));
            ju4 ju4Var = qu4Var.l;
            if (z2) {
                ju4Var.setOutlineProvider(s3d.a);
            } else {
                tk tkVar = s3d.a;
                ju4Var.setOutlineProvider(new q3d(0, cn.M(10.0f)));
                f8c.h(d7c.Pg, null, qu4Var.l);
            }
            ju4 ju4Var2 = qu4Var.l;
            boolean z3 = qu4Var.e;
            ju4Var2.setClipToOutline(!z3);
            ImageView imageView = new ImageView(activity2);
            qu4Var.o = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            qu4Var.o.setVisibility(8);
            qu4Var.l.addView(qu4Var.o, eff.c(-1.0f, -1));
            if (z2) {
                ou4 ou4Var = new ou4(qu4Var, activity2);
                qu4Var.s = ou4Var;
                qu4Var.l.addView(ou4Var, eff.c(-1.0f, -1));
                xh3Var = xh3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                hzcVar.n = new ci3(qu4Var);
                qu4Var.p = new ju4(qu4Var, activity2, (byte) 0);
                ju4 ju4Var3 = qu4Var.p;
                Objects.requireNonNull(ju4Var3);
                qu4Var.K = new lga(new yo4(ju4Var3, (byte) 8), true);
                qu4Var.p.setWillNotDraw(false);
                qu4Var.p.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                qu4Var.p.addView(view, eff.c(-1.0f, -1));
                int M2 = cn.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232578);
                int i5 = d7c.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                f8c.s(imageView2, i5, null, mode);
                int i6 = d7c.c6;
                xh3Var = xh3Var2;
                k3a d0 = d7c.d0(d7c.v0(null, i6, false), 1, -1);
                b8c M3 = f8c.M(i6);
                imageView2.setBackground(d0);
                f8c.j(imageView2, d0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        qu4 qu4Var2 = qu4Var;
                        switch (b2) {
                            case 0:
                                qu4Var2.a.c(true, true);
                                return;
                            case 1:
                                lu8 lu8Var2 = qu4Var2.a;
                                if (lu8Var2.c == 1) {
                                    xh3 xh3Var3 = lu8Var2.b;
                                    uo8 uo8Var = new uo8(lu8Var2, (byte) 19);
                                    if (xh3Var3.b && (launchActivity = (LaunchActivity) xh3Var3.f) != null && !cn.J1(launchActivity)) {
                                        uo8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xh3Var3.d).add(uo8Var);
                                    if (((LaunchActivity) xh3Var3.f) != null && !xh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            rk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                qu4Var2.r();
                                return;
                        }
                    }
                });
                qu4Var.p.addView(imageView2, eff.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232579);
                f8c.s(imageView3, i5, null, mode);
                k3a d02 = d7c.d0(d7c.v0(null, i6, false), 1, -1);
                b8c M4 = f8c.M(i6);
                imageView3.setBackground(d02);
                f8c.j(imageView3, d02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        qu4 qu4Var2 = qu4Var;
                        switch (b2) {
                            case 0:
                                qu4Var2.a.c(true, true);
                                return;
                            case 1:
                                lu8 lu8Var2 = qu4Var2.a;
                                if (lu8Var2.c == 1) {
                                    xh3 xh3Var3 = lu8Var2.b;
                                    uo8 uo8Var = new uo8(lu8Var2, (byte) 19);
                                    if (xh3Var3.b && (launchActivity = (LaunchActivity) xh3Var3.f) != null && !cn.J1(launchActivity)) {
                                        uo8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xh3Var3.d).add(uo8Var);
                                    if (((LaunchActivity) xh3Var3.f) != null && !xh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            rk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                qu4Var2.r();
                                return;
                        }
                    }
                });
                qu4Var.p.addView(imageView3, eff.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                qu4Var.q = imageView4;
                f8c.s(imageView4, i5, null, mode);
                f8c.R(qu4Var.q, d7c.d0(d7c.v0(null, i6, false), 1, -1), null, f8c.M(i6), null);
                qu4Var.q.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        qu4 qu4Var2 = qu4Var;
                        switch (b2) {
                            case 0:
                                qu4Var2.a.c(true, true);
                                return;
                            case 1:
                                lu8 lu8Var2 = qu4Var2.a;
                                if (lu8Var2.c == 1) {
                                    xh3 xh3Var3 = lu8Var2.b;
                                    uo8 uo8Var = new uo8(lu8Var2, (byte) 19);
                                    if (xh3Var3.b && (launchActivity = (LaunchActivity) xh3Var3.f) != null && !cn.J1(launchActivity)) {
                                        uo8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xh3Var3.d).add(uo8Var);
                                    if (((LaunchActivity) xh3Var3.f) != null && !xh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            rk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                qu4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = qu4Var.q;
                if (iu8Var.E0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                qu4Var.p.addView(qu4Var.q, eff.e(38, 38, 17));
                dd ddVar = new dd(qu4Var, activity2);
                qu4Var.r = ddVar;
                if (iu8Var.E0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ddVar.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                qu4Var.p.addView(qu4Var.r, eff.c(-1.0f, -1));
                qu4Var.l.addView(qu4Var.p, eff.c(-1.0f, -1));
            }
            View Q = iu8Var.Q();
            qu4Var.n = Q;
            if (Q != null) {
                cn.F2(Q);
                ju4 ju4Var4 = qu4Var.l;
                View view2 = qu4Var.n;
                FrameLayout.LayoutParams c = eff.c(f3, i3);
                i4 = 0;
                ju4Var4.addView(view2, 0, c);
            } else {
                mu8 mu8Var = new mu8(activity2);
                qu4Var.m = mu8Var;
                if (z2 && !z3) {
                    mu8Var.setScaleX(1.0166667f);
                    qu4Var.m.setScaleY(1.0166667f);
                }
                i4 = 0;
                qu4Var.l.addView(qu4Var.m, 0, eff.c(-1.0f, -1));
            }
            if (bitmap != null && qu4Var.m != null) {
                qu4Var.o.setImageBitmap(bitmap);
                qu4Var.o.setVisibility(i4);
                qu4Var.m.setFirstFrameCallback(new hu4(qu4Var, (byte) 3));
            }
            qu4Var.a();
            if (z) {
                qu4Var.k.setAlpha(0.0f);
                qu4Var.k.setScaleX(0.1f);
                qu4Var.k.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(k93.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(qu4Var.k, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(qu4Var.k, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(qu4Var.k, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            qu4Var.l();
            mu8 mu8Var2 = qu4Var.m;
            this.c = b;
            xh3Var.d();
            return mu8Var2;
        }
        pod.g(this.c, "startFloating in state ");
        return null;
    }
}
