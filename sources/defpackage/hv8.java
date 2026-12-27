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
public final class hv8 {
    public final ev8 a;
    public final rh3 b;
    public byte c = 0;
    public byte d = 0;
    public mu4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public hv8(rh3 rh3Var, ev8 ev8Var) {
        this.b = rh3Var;
        this.a = ev8Var;
    }

    public final void a(qhe qheVar) {
        mu4 mu4Var;
        if (this.c == 1 && (mu4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            mu4Var.O = true;
            mu4Var.d();
            an.i3(new en4(mu4Var, qheVar, (byte) 16), 100L);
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
        mu4 mu4Var = this.e;
        rh3 rh3Var = this.b;
        ev8 ev8Var = this.a;
        if (mu4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(ev8Var);
            vp8 vp8Var = new vp8(ev8Var, (byte) 16);
            if (!mu4Var.O) {
                mu4Var.O = true;
                mu4Var.d();
                z8b z8bVar = mu4Var.H;
                if (z8bVar != null) {
                    z8bVar.d();
                    mu4Var.I.d();
                }
                if (z3 && mu4Var.i) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(d93.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(mu4Var.k, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(mu4Var.k, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(mu4Var.k, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(mu4Var, vp8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    mu4Var.f(vp8Var);
                }
            }
            rh3Var.g(this, b);
            return;
        }
        ev8Var.e0();
        rh3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        mu4 mu4Var = this.e;
        if (mu4Var != null) {
            try {
                ImageView imageView = mu4Var.o;
                if (imageView != null && imageView.getVisibility() == 0 && (mu4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) mu4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                iv8 iv8Var = mu4Var.m;
                if (iv8Var != null && iv8Var.isAvailable()) {
                    return mu4Var.m.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                mk4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        mu4 mu4Var = this.e;
        if (mu4Var != null) {
            mu4Var.l();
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

    public final iv8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        rh3 rh3Var;
        ev8 ev8Var;
        int i;
        int i2;
        int i3;
        float f3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            rh3 rh3Var2 = this.b;
            ArrayList arrayList = (ArrayList) rh3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                hv8 hv8Var = (hv8) arrayList.get(size);
                if (hv8Var != this && hv8Var.g() && hv8Var.a.N() == this.a.N()) {
                    hv8Var.b();
                }
            }
            final mu4 mu4Var = new mu4(this, activity);
            this.e = mu4Var;
            RectF rectF = new RectF();
            ev8 ev8Var2 = mu4Var.b;
            boolean z2 = mu4Var.d;
            if (z2) {
                float M = an.M(126.0f);
                SharedPreferences sharedPreferences = ju4.c(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = mu4.p(f4, M);
                } else {
                    n = (an.q.x - M) - mu4.n();
                }
                if (f5 != -1.0f) {
                    e = mu4.e(f5, M);
                } else {
                    e = mu4.e(mu4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + an.m;
                rectF.set(n, f6, n + M, M + f6);
                mu4Var.E = 1.0f;
                mu4Var.D = 1.0f;
            } else {
                mu4.k(rectF, ev8Var2.R(), ev8Var2.q0());
                mu4Var.D = ju4.c(z2).a.getFloat("scale_factor", 1.0f);
                Point point = an.q;
                mu4Var.E = (Math.min(point.x, point.y) - (mu4.n() * 2.0f)) / mu4Var.i();
            }
            mu4Var.B = (int) rectF.width();
            mu4Var.C = (int) rectF.height();
            mu4Var.F = rectF.left;
            mu4Var.G = rectF.top - an.m;
            int R = ev8Var2.R();
            int q0 = ev8Var2.q0();
            if (R > 0 && q0 > 0) {
                f = q0 / R;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            yje yjeVar = mu4Var.J;
            yjeVar.q = f2;
            yjeVar.a();
            z8b z8bVar = new z8b(mu4Var, mu4.X);
            a9b a9bVar = new a9b();
            a9bVar.a(0.75f);
            a9bVar.b(650.0f);
            z8bVar.m = a9bVar;
            z8bVar.a(new fz3() {
                @Override
                public final void a(z8b z8bVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    mu4 mu4Var2 = mu4Var;
                    switch (b2) {
                        case 0:
                            ju4.c(mu4Var2.d).a.edit().putFloat("x", f7).apply();
                            mu4Var2.a.b.d();
                            return;
                        default:
                            ju4.c(mu4Var2.d).a.edit().putFloat("y", f7).apply();
                            mu4Var2.a.b.d();
                            return;
                    }
                }
            });
            mu4Var.H = z8bVar;
            z8b z8bVar2 = new z8b(mu4Var, mu4.Y);
            a9b a9bVar2 = new a9b();
            a9bVar2.a(0.75f);
            a9bVar2.b(650.0f);
            z8bVar2.m = a9bVar2;
            z8bVar2.a(new fz3() {
                @Override
                public final void a(z8b z8bVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    mu4 mu4Var2 = mu4Var;
                    switch (b2) {
                        case 0:
                            ju4.c(mu4Var2.d).a.edit().putFloat("x", f7).apply();
                            mu4Var2.a.b.d();
                            return;
                        default:
                            ju4.c(mu4Var2.d).a.edit().putFloat("y", f7).apply();
                            mu4Var2.a.b.d();
                            return;
                    }
                }
            });
            mu4Var.I = z8bVar2;
            Activity activity2 = mu4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new f83(mu4Var, (byte) 1));
            mu4Var.t = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            mu4Var.t.setStylusScaleEnabled(false);
            mu4Var.u = new bl3(activity2, new iu4(mu4Var, scaledTouchSlop));
            mu4Var.l = new eu4(mu4Var, activity2, (byte) 1);
            lu4 lu4Var = new lu4(mu4Var, activity2);
            mu4Var.k = lu4Var;
            lu4Var.addView(mu4Var.l, tzg.c(-1.0f, -1));
            eu4 eu4Var = mu4Var.l;
            if (z2) {
                eu4Var.setOutlineProvider(joe.a);
            } else {
                sk skVar = joe.a;
                eu4Var.setOutlineProvider(new hoe(0, an.M(10.0f)));
                qsd.h(ord.Pg, null, mu4Var.l);
            }
            eu4 eu4Var2 = mu4Var.l;
            boolean z3 = mu4Var.e;
            eu4Var2.setClipToOutline(!z3);
            ImageView imageView = new ImageView(activity2);
            mu4Var.o = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            mu4Var.o.setVisibility(8);
            mu4Var.l.addView(mu4Var.o, tzg.c(-1.0f, -1));
            if (z2) {
                ku4 ku4Var = new ku4(mu4Var, activity2);
                mu4Var.s = ku4Var;
                mu4Var.l.addView(ku4Var, tzg.c(-1.0f, -1));
                rh3Var = rh3Var2;
                f3 = -1.0f;
                ev8Var = ev8Var2;
                i3 = -1;
            } else {
                yjeVar.n = new zo4(mu4Var, (byte) 1);
                mu4Var.p = new eu4(mu4Var, activity2, (byte) 0);
                eu4 eu4Var3 = mu4Var.p;
                Objects.requireNonNull(eu4Var3);
                mu4Var.K = new dha(new bp4(eu4Var3, (byte) 6), true);
                mu4Var.p.setWillNotDraw(false);
                mu4Var.p.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                mu4Var.p.addView(view, tzg.c(-1.0f, -1));
                int M2 = an.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232578);
                int i4 = ord.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qsd.s(imageView2, i4, null, mode);
                rh3Var = rh3Var2;
                int i5 = ord.c6;
                ev8Var = ev8Var2;
                e4a d0 = ord.d0(ord.v0(null, i5, false), 1, -1);
                msd M3 = qsd.M(i5);
                imageView2.setBackground(d0);
                qsd.j(imageView2, d0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        mu4 mu4Var2 = mu4Var;
                        switch (b2) {
                            case 0:
                                mu4Var2.a.c(true, true);
                                return;
                            case 1:
                                hv8 hv8Var2 = mu4Var2.a;
                                if (hv8Var2.c == 1) {
                                    rh3 rh3Var3 = hv8Var2.b;
                                    vp8 vp8Var = new vp8(hv8Var2, (byte) 17);
                                    if (rh3Var3.b && (launchActivity = (LaunchActivity) rh3Var3.f) != null && !an.J1(launchActivity)) {
                                        vp8Var.run();
                                        return;
                                    }
                                    ((ArrayList) rh3Var3.d).add(vp8Var);
                                    if (((LaunchActivity) rh3Var3.f) != null && !rh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            mk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                mu4Var2.r();
                                return;
                        }
                    }
                });
                mu4Var.p.addView(imageView2, tzg.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232579);
                qsd.s(imageView3, i4, null, mode);
                e4a d02 = ord.d0(ord.v0(null, i5, false), 1, -1);
                msd M4 = qsd.M(i5);
                imageView3.setBackground(d02);
                qsd.j(imageView3, d02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        mu4 mu4Var2 = mu4Var;
                        switch (b2) {
                            case 0:
                                mu4Var2.a.c(true, true);
                                return;
                            case 1:
                                hv8 hv8Var2 = mu4Var2.a;
                                if (hv8Var2.c == 1) {
                                    rh3 rh3Var3 = hv8Var2.b;
                                    vp8 vp8Var = new vp8(hv8Var2, (byte) 17);
                                    if (rh3Var3.b && (launchActivity = (LaunchActivity) rh3Var3.f) != null && !an.J1(launchActivity)) {
                                        vp8Var.run();
                                        return;
                                    }
                                    ((ArrayList) rh3Var3.d).add(vp8Var);
                                    if (((LaunchActivity) rh3Var3.f) != null && !rh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            mk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                mu4Var2.r();
                                return;
                        }
                    }
                });
                mu4Var.p.addView(imageView3, tzg.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                mu4Var.q = imageView4;
                qsd.s(imageView4, i4, null, mode);
                qsd.R(mu4Var.q, ord.d0(ord.v0(null, i5, false), 1, -1), null, qsd.M(i5), null);
                mu4Var.q.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        mu4 mu4Var2 = mu4Var;
                        switch (b2) {
                            case 0:
                                mu4Var2.a.c(true, true);
                                return;
                            case 1:
                                hv8 hv8Var2 = mu4Var2.a;
                                if (hv8Var2.c == 1) {
                                    rh3 rh3Var3 = hv8Var2.b;
                                    vp8 vp8Var = new vp8(hv8Var2, (byte) 17);
                                    if (rh3Var3.b && (launchActivity = (LaunchActivity) rh3Var3.f) != null && !an.J1(launchActivity)) {
                                        vp8Var.run();
                                        return;
                                    }
                                    ((ArrayList) rh3Var3.d).add(vp8Var);
                                    if (((LaunchActivity) rh3Var3.f) != null && !rh3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rh3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            mk4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                mu4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = mu4Var.q;
                if (ev8Var.F0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                mu4Var.p.addView(mu4Var.q, tzg.e(38, 38, 17));
                dd ddVar = new dd(mu4Var, activity2);
                mu4Var.r = ddVar;
                if (ev8Var.F0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ddVar.setVisibility(i2);
                i3 = -1;
                f3 = -1.0f;
                mu4Var.p.addView(mu4Var.r, tzg.c(-1.0f, -1));
                mu4Var.l.addView(mu4Var.p, tzg.c(-1.0f, -1));
            }
            View J = ev8Var.J();
            mu4Var.n = J;
            if (J != null) {
                an.F2(J);
                mu4Var.l.addView(mu4Var.n, 0, tzg.c(f3, i3));
            } else {
                iv8 iv8Var = new iv8(activity2);
                mu4Var.m = iv8Var;
                if (z2 && !z3) {
                    iv8Var.setScaleX(1.0166667f);
                    mu4Var.m.setScaleY(1.0166667f);
                }
                mu4Var.l.addView(mu4Var.m, 0, tzg.c(-1.0f, -1));
            }
            if (bitmap != null && mu4Var.m != null) {
                mu4Var.o.setImageBitmap(bitmap);
                mu4Var.o.setVisibility(0);
                mu4Var.m.setFirstFrameCallback(new cu4(mu4Var, (byte) 3));
            }
            mu4Var.a();
            if (z) {
                mu4Var.k.setAlpha(0.0f);
                mu4Var.k.setScaleX(0.1f);
                mu4Var.k.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(d93.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(mu4Var.k, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(mu4Var.k, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(mu4Var.k, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            mu4Var.l();
            iv8 iv8Var2 = mu4Var.m;
            this.c = b;
            rh3Var.d();
            return iv8Var2;
        }
        yaf.f(this.c, "startFloating in state ");
        return null;
    }
}
