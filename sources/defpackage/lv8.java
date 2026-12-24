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
public final class lv8 {
    public final iv8 a;
    public final zh3 b;
    public byte c = 0;
    public byte d = 0;
    public su4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public lv8(zh3 zh3Var, iv8 iv8Var) {
        this.b = zh3Var;
        this.a = iv8Var;
    }

    public final void a(kyc kycVar) {
        su4 su4Var;
        if (this.c == 1 && (su4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            su4Var.O = true;
            su4Var.d();
            cn.h3(new ln4(su4Var, kycVar, (byte) 16), 100L);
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
        su4 su4Var = this.e;
        zh3 zh3Var = this.b;
        iv8 iv8Var = this.a;
        if (su4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(iv8Var);
            aq8 aq8Var = new aq8(iv8Var, (byte) 16);
            if (!su4Var.O) {
                su4Var.O = true;
                su4Var.d();
                g9b g9bVar = su4Var.H;
                if (g9bVar != null) {
                    g9bVar.d();
                    su4Var.I.d();
                }
                if (z3 && su4Var.i) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(m93.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(su4Var.k, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(su4Var.k, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(su4Var.k, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(su4Var, aq8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    su4Var.f(aq8Var);
                }
            }
            zh3Var.g(this, b);
            return;
        }
        iv8Var.h0();
        zh3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        su4 su4Var = this.e;
        if (su4Var != null) {
            try {
                ImageView imageView = su4Var.o;
                if (imageView != null && imageView.getVisibility() == 0 && (su4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) su4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                mv8 mv8Var = su4Var.m;
                if (mv8Var != null && mv8Var.isAvailable()) {
                    return su4Var.m.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                tk4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        su4 su4Var = this.e;
        if (su4Var != null) {
            su4Var.l();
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

    public final mv8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        zh3 zh3Var;
        iv8 iv8Var;
        int i;
        int i2;
        int i3;
        float f3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            zh3 zh3Var2 = this.b;
            ArrayList arrayList = (ArrayList) zh3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                lv8 lv8Var = (lv8) arrayList.get(size);
                if (lv8Var != this && lv8Var.g() && lv8Var.a.T() == this.a.T()) {
                    lv8Var.b();
                }
            }
            final su4 su4Var = new su4(this, activity);
            this.e = su4Var;
            RectF rectF = new RectF();
            iv8 iv8Var2 = su4Var.b;
            boolean z2 = su4Var.d;
            if (z2) {
                float M = cn.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) up4.A(true).b;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = su4.p(f4, M);
                } else {
                    n = (cn.q.x - M) - su4.n();
                }
                if (f5 != -1.0f) {
                    e = su4.e(f5, M);
                } else {
                    e = su4.e(su4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + cn.m;
                rectF.set(n, f6, n + M, M + f6);
                su4Var.E = 1.0f;
                su4Var.D = 1.0f;
            } else {
                su4.k(rectF, iv8Var2.Y(), iv8Var2.p0());
                su4Var.D = ((SharedPreferences) up4.A(z2).b).getFloat("scale_factor", 1.0f);
                Point point = cn.q;
                su4Var.E = (Math.min(point.x, point.y) - (su4.n() * 2.0f)) / su4Var.i();
            }
            su4Var.B = (int) rectF.width();
            su4Var.C = (int) rectF.height();
            su4Var.F = rectF.left;
            su4Var.G = rectF.top - cn.m;
            int Y = iv8Var2.Y();
            int p0 = iv8Var2.p0();
            if (Y > 0 && p0 > 0) {
                f = p0 / Y;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            t0d t0dVar = su4Var.J;
            t0dVar.q = f2;
            t0dVar.a();
            g9b g9bVar = new g9b(su4Var, su4.X);
            h9b h9bVar = new h9b();
            h9bVar.a(0.75f);
            h9bVar.b(650.0f);
            g9bVar.m = h9bVar;
            g9bVar.a(new lz3() {
                @Override
                public final void a(g9b g9bVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    su4 su4Var2 = su4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) up4.A(su4Var2.d).b).edit().putFloat("x", f7).apply();
                            su4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) up4.A(su4Var2.d).b).edit().putFloat("y", f7).apply();
                            su4Var2.a.b.d();
                            return;
                    }
                }
            });
            su4Var.H = g9bVar;
            g9b g9bVar2 = new g9b(su4Var, su4.Y);
            h9b h9bVar2 = new h9b();
            h9bVar2.a(0.75f);
            h9bVar2.b(650.0f);
            g9bVar2.m = h9bVar2;
            g9bVar2.a(new lz3() {
                @Override
                public final void a(g9b g9bVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    su4 su4Var2 = su4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) up4.A(su4Var2.d).b).edit().putFloat("x", f7).apply();
                            su4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) up4.A(su4Var2.d).b).edit().putFloat("y", f7).apply();
                            su4Var2.a.b.d();
                            return;
                    }
                }
            });
            su4Var.I = g9bVar2;
            Activity activity2 = su4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new o83(su4Var, (byte) 1));
            su4Var.t = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            su4Var.t.setStylusScaleEnabled(false);
            su4Var.u = new oo4(activity2, new pu4(su4Var, scaledTouchSlop));
            su4Var.l = new lu4(su4Var, activity2, (byte) 1);
            ru4 ru4Var = new ru4(su4Var, activity2);
            su4Var.k = ru4Var;
            ru4Var.addView(su4Var.l, mgf.c(-1.0f, -1));
            lu4 lu4Var = su4Var.l;
            if (z2) {
                lu4Var.setOutlineProvider(d5d.a);
            } else {
                tk tkVar = d5d.a;
                lu4Var.setOutlineProvider(new b5d(0, cn.M(10.0f)));
                n9c.h(l8c.Pg, null, su4Var.l);
            }
            lu4 lu4Var2 = su4Var.l;
            boolean z3 = su4Var.e;
            lu4Var2.setClipToOutline(!z3);
            ImageView imageView = new ImageView(activity2);
            su4Var.o = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            su4Var.o.setVisibility(8);
            su4Var.l.addView(su4Var.o, mgf.c(-1.0f, -1));
            if (z2) {
                qu4 qu4Var = new qu4(su4Var, activity2);
                su4Var.s = qu4Var;
                su4Var.l.addView(qu4Var, mgf.c(-1.0f, -1));
                zh3Var = zh3Var2;
                f3 = -1.0f;
                iv8Var = iv8Var2;
                i3 = -1;
            } else {
                t0dVar.n = new ei3(su4Var);
                su4Var.p = new lu4(su4Var, activity2, (byte) 0);
                lu4 lu4Var3 = su4Var.p;
                Objects.requireNonNull(lu4Var3);
                su4Var.K = new lha(new dp4(lu4Var3, (byte) 7), true);
                su4Var.p.setWillNotDraw(false);
                su4Var.p.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                su4Var.p.addView(view, mgf.c(-1.0f, -1));
                int M2 = cn.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232578);
                int i4 = l8c.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                n9c.s(imageView2, i4, null, mode);
                zh3Var = zh3Var2;
                int i5 = l8c.c6;
                iv8Var = iv8Var2;
                l4a d0 = l8c.d0(l8c.v0(null, i5, false), 1, -1);
                j9c M3 = n9c.M(i5);
                imageView2.setBackground(d0);
                n9c.j(imageView2, d0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        su4 su4Var2 = su4Var;
                        switch (b2) {
                            case 0:
                                su4Var2.a.c(true, true);
                                return;
                            case 1:
                                lv8 lv8Var2 = su4Var2.a;
                                if (lv8Var2.c == 1) {
                                    zh3 zh3Var3 = lv8Var2.b;
                                    aq8 aq8Var = new aq8(lv8Var2, (byte) 17);
                                    if (zh3Var3.b && (launchActivity = (LaunchActivity) zh3Var3.f) != null && !cn.J1(launchActivity)) {
                                        aq8Var.run();
                                        return;
                                    }
                                    ((ArrayList) zh3Var3.d).add(aq8Var);
                                    if (((LaunchActivity) zh3Var3.f) != null && !zh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) zh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            tk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                su4Var2.r();
                                return;
                        }
                    }
                });
                su4Var.p.addView(imageView2, mgf.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232579);
                n9c.s(imageView3, i4, null, mode);
                l4a d02 = l8c.d0(l8c.v0(null, i5, false), 1, -1);
                j9c M4 = n9c.M(i5);
                imageView3.setBackground(d02);
                n9c.j(imageView3, d02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        su4 su4Var2 = su4Var;
                        switch (b2) {
                            case 0:
                                su4Var2.a.c(true, true);
                                return;
                            case 1:
                                lv8 lv8Var2 = su4Var2.a;
                                if (lv8Var2.c == 1) {
                                    zh3 zh3Var3 = lv8Var2.b;
                                    aq8 aq8Var = new aq8(lv8Var2, (byte) 17);
                                    if (zh3Var3.b && (launchActivity = (LaunchActivity) zh3Var3.f) != null && !cn.J1(launchActivity)) {
                                        aq8Var.run();
                                        return;
                                    }
                                    ((ArrayList) zh3Var3.d).add(aq8Var);
                                    if (((LaunchActivity) zh3Var3.f) != null && !zh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) zh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            tk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                su4Var2.r();
                                return;
                        }
                    }
                });
                su4Var.p.addView(imageView3, mgf.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                su4Var.q = imageView4;
                n9c.s(imageView4, i4, null, mode);
                n9c.R(su4Var.q, l8c.d0(l8c.v0(null, i5, false), 1, -1), null, n9c.M(i5), null);
                su4Var.q.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        su4 su4Var2 = su4Var;
                        switch (b2) {
                            case 0:
                                su4Var2.a.c(true, true);
                                return;
                            case 1:
                                lv8 lv8Var2 = su4Var2.a;
                                if (lv8Var2.c == 1) {
                                    zh3 zh3Var3 = lv8Var2.b;
                                    aq8 aq8Var = new aq8(lv8Var2, (byte) 17);
                                    if (zh3Var3.b && (launchActivity = (LaunchActivity) zh3Var3.f) != null && !cn.J1(launchActivity)) {
                                        aq8Var.run();
                                        return;
                                    }
                                    ((ArrayList) zh3Var3.d).add(aq8Var);
                                    if (((LaunchActivity) zh3Var3.f) != null && !zh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) zh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            tk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                su4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = su4Var.q;
                if (iv8Var.E0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                su4Var.p.addView(su4Var.q, mgf.e(38, 38, 17));
                dd ddVar = new dd(su4Var, activity2);
                su4Var.r = ddVar;
                if (iv8Var.E0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ddVar.setVisibility(i2);
                i3 = -1;
                f3 = -1.0f;
                su4Var.p.addView(su4Var.r, mgf.c(-1.0f, -1));
                su4Var.l.addView(su4Var.p, mgf.c(-1.0f, -1));
            }
            View Q = iv8Var.Q();
            su4Var.n = Q;
            if (Q != null) {
                cn.F2(Q);
                su4Var.l.addView(su4Var.n, 0, mgf.c(f3, i3));
            } else {
                mv8 mv8Var = new mv8(activity2);
                su4Var.m = mv8Var;
                if (z2 && !z3) {
                    mv8Var.setScaleX(1.0166667f);
                    su4Var.m.setScaleY(1.0166667f);
                }
                su4Var.l.addView(su4Var.m, 0, mgf.c(-1.0f, -1));
            }
            if (bitmap != null && su4Var.m != null) {
                su4Var.o.setImageBitmap(bitmap);
                su4Var.o.setVisibility(0);
                su4Var.m.setFirstFrameCallback(new ju4(su4Var, (byte) 3));
            }
            su4Var.a();
            if (z) {
                su4Var.k.setAlpha(0.0f);
                su4Var.k.setScaleX(0.1f);
                su4Var.k.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(m93.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(su4Var.k, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(su4Var.k, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(su4Var.k, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            su4Var.l();
            mv8 mv8Var2 = su4Var.m;
            this.c = b;
            zh3Var.d();
            return mv8Var2;
        }
        uod.g(this.c, "startFloating in state ");
        return null;
    }
}
