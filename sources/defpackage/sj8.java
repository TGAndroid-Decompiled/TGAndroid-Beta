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
public final class sj8 {
    public final oj8 a;
    public final ee3 b;
    public byte c = 0;
    public byte d = 0;
    public qo4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public sj8(ee3 ee3Var, oj8 oj8Var) {
        this.b = ee3Var;
        this.a = oj8Var;
    }

    public final void a(qic qicVar) {
        qo4 qo4Var;
        if (this.c == 1 && (qo4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            qo4Var.N = true;
            qo4Var.d();
            ol.e3(new ji4(qo4Var, qicVar, (byte) 7), 100L);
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
        qo4 qo4Var = this.e;
        ee3 ee3Var = this.b;
        oj8 oj8Var = this.a;
        if (qo4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(oj8Var);
            v58 v58Var = new v58(oj8Var, (byte) 29);
            if (!qo4Var.N) {
                qo4Var.N = true;
                qo4Var.d();
                nva nvaVar = qo4Var.G;
                if (nvaVar != null) {
                    nvaVar.d();
                    qo4Var.H.d();
                }
                if (z3 && qo4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(j63.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(qo4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(qo4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(qo4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(qo4Var, v58Var, (byte) 21));
                    animatorSet.start();
                } else {
                    qo4Var.f(v58Var);
                }
            }
            ee3Var.g(this, b);
            return;
        }
        oj8Var.e0();
        ee3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        qo4 qo4Var = this.e;
        if (qo4Var != null) {
            try {
                ImageView imageView = qo4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (qo4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) qo4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                tj8 tj8Var = qo4Var.l;
                if (tj8Var != null && tj8Var.isAvailable()) {
                    return qo4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                ve4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        qo4 qo4Var = this.e;
        if (qo4Var != null) {
            qo4Var.l();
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

    public final tj8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        ee3 ee3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            ee3 ee3Var2 = this.b;
            ArrayList arrayList = (ArrayList) ee3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                sj8 sj8Var = (sj8) arrayList.get(size);
                if (sj8Var != this && sj8Var.g() && sj8Var.a.P() == this.a.P()) {
                    sj8Var.b();
                }
            }
            final qo4 qo4Var = new qo4(this, activity);
            this.e = qo4Var;
            RectF rectF = new RectF();
            oj8 oj8Var = qo4Var.b;
            boolean z2 = qo4Var.d;
            if (z2) {
                float M = ol.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) zo3.F(true).b;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = qo4.p(f4, M);
                } else {
                    n = (ol.q.x - M) - qo4.n();
                }
                if (f5 != -1.0f) {
                    e = qo4.e(f5, M);
                } else {
                    e = qo4.e(qo4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + ol.m;
                rectF.set(n, f6, n + M, M + f6);
                qo4Var.D = 1.0f;
                qo4Var.C = 1.0f;
            } else {
                qo4.k(rectF, oj8Var.S(), oj8Var.o0());
                qo4Var.C = ((SharedPreferences) zo3.F(z2).b).getFloat("scale_factor", 1.0f);
                Point point = ol.q;
                qo4Var.D = (Math.min(point.x, point.y) - (qo4.n() * 2.0f)) / qo4Var.i();
            }
            qo4Var.A = (int) rectF.width();
            qo4Var.B = (int) rectF.height();
            qo4Var.E = rectF.left;
            qo4Var.F = rectF.top - ol.m;
            int S = oj8Var.S();
            int o0 = oj8Var.o0();
            if (S > 0 && o0 > 0) {
                f = o0 / S;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            tkc tkcVar = qo4Var.I;
            tkcVar.q = f2;
            tkcVar.a();
            nva nvaVar = new nva(qo4Var, qo4.W);
            ova ovaVar = new ova();
            ovaVar.a(0.75f);
            ovaVar.b(650.0f);
            nvaVar.m = ovaVar;
            nvaVar.a(new ru3() {
                @Override
                public final void a(nva nvaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    qo4 qo4Var2 = qo4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) zo3.F(qo4Var2.d).b).edit().putFloat("x", f7).apply();
                            qo4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) zo3.F(qo4Var2.d).b).edit().putFloat("y", f7).apply();
                            qo4Var2.a.b.d();
                            return;
                    }
                }
            });
            qo4Var.G = nvaVar;
            nva nvaVar2 = new nva(qo4Var, qo4.X);
            ova ovaVar2 = new ova();
            ovaVar2.a(0.75f);
            ovaVar2.b(650.0f);
            nvaVar2.m = ovaVar2;
            nvaVar2.a(new ru3() {
                @Override
                public final void a(nva nvaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    qo4 qo4Var2 = qo4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) zo3.F(qo4Var2.d).b).edit().putFloat("x", f7).apply();
                            qo4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) zo3.F(qo4Var2.d).b).edit().putFloat("y", f7).apply();
                            qo4Var2.a.b.d();
                            return;
                    }
                }
            });
            qo4Var.H = nvaVar2;
            Activity activity2 = qo4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new l53(qo4Var, (byte) 1));
            qo4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            qo4Var.s.setStylusScaleEnabled(false);
            qo4Var.t = new co4(activity2, new mo4(qo4Var, scaledTouchSlop));
            qo4Var.k = new io4(qo4Var, activity2, (byte) 1);
            po4 po4Var = new po4(qo4Var, activity2);
            qo4Var.j = po4Var;
            po4Var.addView(qo4Var.k, tye.c(-1.0f, -1));
            io4 io4Var = qo4Var.k;
            if (z2) {
                io4Var.setOutlineProvider(aoc.a);
            } else {
                fj fjVar = aoc.a;
                io4Var.setOutlineProvider(new ync(0, ol.M(10.0f)));
                vub.h(xtb.Xg, null, qo4Var.k);
            }
            qo4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            qo4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            qo4Var.n.setVisibility(8);
            qo4Var.k.addView(qo4Var.n, tye.c(-1.0f, -1));
            if (z2) {
                no4 no4Var = new no4(qo4Var, activity2);
                qo4Var.r = no4Var;
                qo4Var.k.addView(no4Var, tye.c(-1.0f, -1));
                ee3Var = ee3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                tkcVar.n = new gj4(qo4Var, (byte) 1);
                qo4Var.o = new io4(qo4Var, activity2, (byte) 0);
                io4 io4Var2 = qo4Var.o;
                Objects.requireNonNull(io4Var2);
                qo4Var.J = new n4a(new vl4(io4Var2, (byte) 2), true);
                qo4Var.o.setWillNotDraw(false);
                qo4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                qo4Var.o.addView(view, tye.c(-1.0f, -1));
                int M2 = ol.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232567);
                int i4 = xtb.Yg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vub.s(imageView2, i4, null, mode);
                int i5 = xtb.i6;
                ee3Var = ee3Var2;
                eg0 f0 = xtb.f0(xtb.w0(null, i5, false), 1, -1);
                rub M3 = vub.M(i5);
                imageView2.setBackground(f0);
                vub.j(imageView2, f0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        qo4 qo4Var2 = qo4Var;
                        switch (b2) {
                            case 0:
                                qo4Var2.a.c(true, true);
                                return;
                            case 1:
                                sj8 sj8Var2 = qo4Var2.a;
                                if (sj8Var2.c == 1) {
                                    ee3 ee3Var3 = sj8Var2.b;
                                    rj8 rj8Var = new rj8(sj8Var2, (byte) 0);
                                    if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !ol.G1(launchActivity)) {
                                        rj8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ee3Var3.d).add(rj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                qo4Var2.r();
                                return;
                        }
                    }
                });
                qo4Var.o.addView(imageView2, tye.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232568);
                vub.s(imageView3, i4, null, mode);
                eg0 f02 = xtb.f0(xtb.w0(null, i5, false), 1, -1);
                rub M4 = vub.M(i5);
                imageView3.setBackground(f02);
                vub.j(imageView3, f02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        qo4 qo4Var2 = qo4Var;
                        switch (b2) {
                            case 0:
                                qo4Var2.a.c(true, true);
                                return;
                            case 1:
                                sj8 sj8Var2 = qo4Var2.a;
                                if (sj8Var2.c == 1) {
                                    ee3 ee3Var3 = sj8Var2.b;
                                    rj8 rj8Var = new rj8(sj8Var2, (byte) 0);
                                    if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !ol.G1(launchActivity)) {
                                        rj8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ee3Var3.d).add(rj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                qo4Var2.r();
                                return;
                        }
                    }
                });
                qo4Var.o.addView(imageView3, tye.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                qo4Var.p = imageView4;
                vub.s(imageView4, i4, null, mode);
                vub.R(qo4Var.p, xtb.f0(xtb.w0(null, i5, false), 1, -1), null, vub.M(i5), null);
                qo4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        qo4 qo4Var2 = qo4Var;
                        switch (b2) {
                            case 0:
                                qo4Var2.a.c(true, true);
                                return;
                            case 1:
                                sj8 sj8Var2 = qo4Var2.a;
                                if (sj8Var2.c == 1) {
                                    ee3 ee3Var3 = sj8Var2.b;
                                    rj8 rj8Var = new rj8(sj8Var2, (byte) 0);
                                    if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !ol.G1(launchActivity)) {
                                        rj8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ee3Var3.d).add(rj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                qo4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = qo4Var.p;
                if (oj8Var.B0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                qo4Var.o.addView(qo4Var.p, tye.e(38, 38, 17));
                oo4 oo4Var = new oo4(qo4Var, activity2);
                qo4Var.q = oo4Var;
                if (oj8Var.B0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                oo4Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                qo4Var.o.addView(qo4Var.q, tye.c(-1.0f, -1));
                qo4Var.k.addView(qo4Var.o, tye.c(-1.0f, -1));
            }
            View M5 = oj8Var.M();
            qo4Var.m = M5;
            if (M5 != null) {
                ol.C2(M5);
                qo4Var.k.addView(qo4Var.m, 0, tye.c(f3, i3));
            } else {
                tj8 tj8Var = new tj8(activity2);
                qo4Var.l = tj8Var;
                if (z2) {
                    tj8Var.setScaleX(1.0166667f);
                    qo4Var.l.setScaleY(1.0166667f);
                }
                qo4Var.k.addView(qo4Var.l, 0, tye.c(-1.0f, -1));
            }
            if (bitmap != null && qo4Var.l != null) {
                qo4Var.n.setImageBitmap(bitmap);
                qo4Var.n.setVisibility(0);
                qo4Var.l.setFirstFrameCallback(new go4(qo4Var, (byte) 3));
            }
            qo4Var.a();
            if (z) {
                qo4Var.j.setAlpha(0.0f);
                qo4Var.j.setScaleX(0.1f);
                qo4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(j63.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(qo4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(qo4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(qo4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            qo4Var.l();
            tj8 tj8Var2 = qo4Var.l;
            this.c = b;
            ee3Var.d();
            return tj8Var2;
        }
        h7d.g(this.c, "startFloating in state ");
        return null;
    }
}
