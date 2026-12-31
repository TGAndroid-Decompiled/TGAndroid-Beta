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
public final class vj8 {
    public final sj8 a;
    public final gd3 b;
    public byte c = 0;
    public byte d = 0;
    public do4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public vj8(gd3 gd3Var, sj8 sj8Var) {
        this.b = gd3Var;
        this.a = sj8Var;
    }

    public final void a(yjf yjfVar) {
        do4 do4Var;
        if (this.c == 1 && (do4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            do4Var.O = true;
            do4Var.d();
            pm.i3(new hh4(do4Var, yjfVar, (byte) 16), 100L);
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
        do4 do4Var = this.e;
        gd3 gd3Var = this.b;
        sj8 sj8Var = this.a;
        if (do4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(sj8Var);
            ke8 ke8Var = new ke8(sj8Var, (byte) 17);
            if (!do4Var.O) {
                do4Var.O = true;
                do4Var.d();
                ata ataVar = do4Var.H;
                if (ataVar != null) {
                    ataVar.d();
                    do4Var.I.d();
                }
                if (z3 && do4Var.i) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(t43.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(do4Var.k, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(do4Var.k, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(do4Var.k, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new w5(do4Var, ke8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    do4Var.f(ke8Var);
                }
            }
            gd3Var.g(this, b);
            return;
        }
        sj8Var.f0();
        gd3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        do4 do4Var = this.e;
        if (do4Var != null) {
            try {
                ImageView imageView = do4Var.o;
                if (imageView != null && imageView.getVisibility() == 0 && (do4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) do4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                wj8 wj8Var = do4Var.m;
                if (wj8Var != null && wj8Var.isAvailable()) {
                    return do4Var.m.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                qe4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        do4 do4Var = this.e;
        if (do4Var != null) {
            do4Var.l();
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

    public final wj8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        gd3 gd3Var;
        sj8 sj8Var;
        int i;
        int i2;
        int i3;
        float f3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            gd3 gd3Var2 = this.b;
            ArrayList arrayList = (ArrayList) gd3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                vj8 vj8Var = (vj8) arrayList.get(size);
                if (vj8Var != this && vj8Var.g() && vj8Var.a.S() == this.a.S()) {
                    vj8Var.b();
                }
            }
            final do4 do4Var = new do4(this, activity);
            this.e = do4Var;
            RectF rectF = new RectF();
            sj8 sj8Var2 = do4Var.b;
            boolean z2 = do4Var.d;
            if (z2) {
                float M = pm.M(126.0f);
                SharedPreferences sharedPreferences = ao4.c(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = do4.p(f4, M);
                } else {
                    n = (pm.q.x - M) - do4.n();
                }
                if (f5 != -1.0f) {
                    e = do4.e(f5, M);
                } else {
                    e = do4.e(do4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + pm.m;
                rectF.set(n, f6, n + M, M + f6);
                do4Var.E = 1.0f;
                do4Var.D = 1.0f;
            } else {
                do4.k(rectF, sj8Var2.X(), sj8Var2.m0());
                do4Var.D = ao4.c(z2).a.getFloat("scale_factor", 1.0f);
                Point point = pm.q;
                do4Var.E = (Math.min(point.x, point.y) - (do4.n() * 2.0f)) / do4Var.i();
            }
            do4Var.B = (int) rectF.width();
            do4Var.C = (int) rectF.height();
            do4Var.F = rectF.left;
            do4Var.G = rectF.top - pm.m;
            int X = sj8Var2.X();
            int m0 = sj8Var2.m0();
            if (X > 0 && m0 > 0) {
                f = m0 / X;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            imf imfVar = do4Var.J;
            imfVar.q = f2;
            imfVar.a();
            ata ataVar = new ata(do4Var, do4.X);
            bta btaVar = new bta();
            btaVar.a(0.75f);
            btaVar.b(650.0f);
            ataVar.m = btaVar;
            ataVar.a(new pu3() {
                @Override
                public final void a(ata ataVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    do4 do4Var2 = do4Var;
                    switch (b2) {
                        case 0:
                            ao4.c(do4Var2.d).a.edit().putFloat("x", f7).apply();
                            do4Var2.a.b.d();
                            return;
                        default:
                            ao4.c(do4Var2.d).a.edit().putFloat("y", f7).apply();
                            do4Var2.a.b.d();
                            return;
                    }
                }
            });
            do4Var.H = ataVar;
            ata ataVar2 = new ata(do4Var, do4.Y);
            bta btaVar2 = new bta();
            btaVar2.a(0.75f);
            btaVar2.b(650.0f);
            ataVar2.m = btaVar2;
            ataVar2.a(new pu3() {
                @Override
                public final void a(ata ataVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    do4 do4Var2 = do4Var;
                    switch (b2) {
                        case 0:
                            ao4.c(do4Var2.d).a.edit().putFloat("x", f7).apply();
                            do4Var2.a.b.d();
                            return;
                        default:
                            ao4.c(do4Var2.d).a.edit().putFloat("y", f7).apply();
                            do4Var2.a.b.d();
                            return;
                    }
                }
            });
            do4Var.I = ataVar2;
            Activity activity2 = do4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new v33(do4Var, (byte) 1));
            do4Var.t = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            do4Var.t.setStylusScaleEnabled(false);
            do4Var.u = new b93(activity2, new zn4(do4Var, scaledTouchSlop));
            do4Var.l = new vn4(do4Var, activity2, (byte) 1);
            co4 co4Var = new co4(do4Var, activity2);
            do4Var.k = co4Var;
            co4Var.addView(do4Var.l, g2i.c(-1.0f, -1));
            vn4 vn4Var = do4Var.l;
            if (z2) {
                vn4Var.setOutlineProvider(yqf.a);
            } else {
                jk jkVar = yqf.a;
                vn4Var.setOutlineProvider(new wqf(0, pm.M(10.0f)));
                bwe.h(ave.Pg, null, do4Var.l);
            }
            vn4 vn4Var2 = do4Var.l;
            boolean z3 = do4Var.e;
            vn4Var2.setClipToOutline(!z3);
            ImageView imageView = new ImageView(activity2);
            do4Var.o = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            do4Var.o.setVisibility(8);
            do4Var.l.addView(do4Var.o, g2i.c(-1.0f, -1));
            if (z2) {
                bo4 bo4Var = new bo4(do4Var, activity2);
                do4Var.s = bo4Var;
                do4Var.l.addView(bo4Var, g2i.c(-1.0f, -1));
                gd3Var = gd3Var2;
                f3 = -1.0f;
                sj8Var = sj8Var2;
                i3 = -1;
            } else {
                imfVar.n = new ej4(do4Var, (byte) 1);
                do4Var.p = new vn4(do4Var, activity2, (byte) 0);
                vn4 vn4Var3 = do4Var.p;
                Objects.requireNonNull(vn4Var3);
                do4Var.K = new d3a(new lj4(vn4Var3, (byte) 5), true);
                do4Var.p.setWillNotDraw(false);
                do4Var.p.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                do4Var.p.addView(view, g2i.c(-1.0f, -1));
                int M2 = pm.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232578);
                int i4 = ave.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                bwe.s(imageView2, i4, null, mode);
                gd3Var = gd3Var2;
                int i5 = ave.c6;
                sj8Var = sj8Var2;
                rq9 d0 = ave.d0(ave.v0(null, i5, false), 1, -1);
                xve M3 = bwe.M(i5);
                imageView2.setBackground(d0);
                bwe.j(imageView2, d0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        do4 do4Var2 = do4Var;
                        switch (b2) {
                            case 0:
                                do4Var2.a.c(true, true);
                                return;
                            case 1:
                                vj8 vj8Var2 = do4Var2.a;
                                if (vj8Var2.c == 1) {
                                    gd3 gd3Var3 = vj8Var2.b;
                                    ke8 ke8Var = new ke8(vj8Var2, (byte) 18);
                                    if (gd3Var3.b && (launchActivity = (LaunchActivity) gd3Var3.f) != null && !pm.J1(launchActivity)) {
                                        ke8Var.run();
                                        return;
                                    }
                                    ((ArrayList) gd3Var3.d).add(ke8Var);
                                    if (((LaunchActivity) gd3Var3.f) != null && !gd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) gd3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                do4Var2.r();
                                return;
                        }
                    }
                });
                do4Var.p.addView(imageView2, g2i.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232579);
                bwe.s(imageView3, i4, null, mode);
                rq9 d02 = ave.d0(ave.v0(null, i5, false), 1, -1);
                xve M4 = bwe.M(i5);
                imageView3.setBackground(d02);
                bwe.j(imageView3, d02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        do4 do4Var2 = do4Var;
                        switch (b2) {
                            case 0:
                                do4Var2.a.c(true, true);
                                return;
                            case 1:
                                vj8 vj8Var2 = do4Var2.a;
                                if (vj8Var2.c == 1) {
                                    gd3 gd3Var3 = vj8Var2.b;
                                    ke8 ke8Var = new ke8(vj8Var2, (byte) 18);
                                    if (gd3Var3.b && (launchActivity = (LaunchActivity) gd3Var3.f) != null && !pm.J1(launchActivity)) {
                                        ke8Var.run();
                                        return;
                                    }
                                    ((ArrayList) gd3Var3.d).add(ke8Var);
                                    if (((LaunchActivity) gd3Var3.f) != null && !gd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) gd3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                do4Var2.r();
                                return;
                        }
                    }
                });
                do4Var.p.addView(imageView3, g2i.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                do4Var.q = imageView4;
                bwe.s(imageView4, i4, null, mode);
                bwe.R(do4Var.q, ave.d0(ave.v0(null, i5, false), 1, -1), null, bwe.M(i5), null);
                do4Var.q.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        do4 do4Var2 = do4Var;
                        switch (b2) {
                            case 0:
                                do4Var2.a.c(true, true);
                                return;
                            case 1:
                                vj8 vj8Var2 = do4Var2.a;
                                if (vj8Var2.c == 1) {
                                    gd3 gd3Var3 = vj8Var2.b;
                                    ke8 ke8Var = new ke8(vj8Var2, (byte) 18);
                                    if (gd3Var3.b && (launchActivity = (LaunchActivity) gd3Var3.f) != null && !pm.J1(launchActivity)) {
                                        ke8Var.run();
                                        return;
                                    }
                                    ((ArrayList) gd3Var3.d).add(ke8Var);
                                    if (((LaunchActivity) gd3Var3.f) != null && !gd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) gd3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                do4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = do4Var.q;
                if (sj8Var.y0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                do4Var.p.addView(do4Var.q, g2i.e(38, 38, 17));
                bd bdVar = new bd(do4Var, activity2);
                do4Var.r = bdVar;
                if (sj8Var.y0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                bdVar.setVisibility(i2);
                i3 = -1;
                f3 = -1.0f;
                do4Var.p.addView(do4Var.r, g2i.c(-1.0f, -1));
                do4Var.l.addView(do4Var.p, g2i.c(-1.0f, -1));
            }
            View O = sj8Var.O();
            do4Var.n = O;
            if (O != null) {
                pm.F2(O);
                do4Var.l.addView(do4Var.n, 0, g2i.c(f3, i3));
            } else {
                wj8 wj8Var = new wj8(activity2);
                do4Var.m = wj8Var;
                if (z2 && !z3) {
                    wj8Var.setScaleX(1.0166667f);
                    do4Var.m.setScaleY(1.0166667f);
                }
                do4Var.l.addView(do4Var.m, 0, g2i.c(-1.0f, -1));
            }
            if (bitmap != null && do4Var.m != null) {
                do4Var.o.setImageBitmap(bitmap);
                do4Var.o.setVisibility(0);
                do4Var.m.setFirstFrameCallback(new tn4(do4Var, (byte) 3));
            }
            do4Var.a();
            if (z) {
                do4Var.k.setAlpha(0.0f);
                do4Var.k.setScaleX(0.1f);
                do4Var.k.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(t43.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(do4Var.k, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(do4Var.k, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(do4Var.k, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            do4Var.l();
            wj8 wj8Var2 = do4Var.m;
            this.c = b;
            gd3Var.d();
            return wj8Var2;
        }
        scg.f(this.c, "startFloating in state ");
        return null;
    }
}
