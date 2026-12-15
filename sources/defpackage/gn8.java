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
public final class gn8 {
    public final dn8 a;
    public final bf3 b;
    public byte c = 0;
    public byte d = 0;
    public tp4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public gn8(bf3 bf3Var, dn8 dn8Var) {
        this.b = bf3Var;
        this.a = dn8Var;
    }

    public final void a(xmc xmcVar) {
        tp4 tp4Var;
        if (this.c == 1 && (tp4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            tp4Var.N = true;
            tp4Var.d();
            bm.g3(new ri4(tp4Var, xmcVar, (byte) 8), 100L);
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
        tp4 tp4Var = this.e;
        bf3 bf3Var = this.b;
        dn8 dn8Var = this.a;
        if (tp4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(dn8Var);
            gl8 gl8Var = new gl8(dn8Var, (byte) 8);
            if (!tp4Var.N) {
                tp4Var.N = true;
                tp4Var.d();
                mza mzaVar = tp4Var.G;
                if (mzaVar != null) {
                    mzaVar.d();
                    tp4Var.H.d();
                }
                if (z3 && tp4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(f73.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(tp4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(tp4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(tp4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(tp4Var, gl8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    tp4Var.f(gl8Var);
                }
            }
            bf3Var.j(this, b);
            return;
        }
        dn8Var.v1();
        bf3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        tp4 tp4Var = this.e;
        if (tp4Var != null) {
            try {
                ImageView imageView = tp4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (tp4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) tp4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                hn8 hn8Var = tp4Var.l;
                if (hn8Var != null && hn8Var.isAvailable()) {
                    return tp4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                bg4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        tp4 tp4Var = this.e;
        if (tp4Var != null) {
            tp4Var.l();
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
        this.b.j(this, 0);
    }

    public final hn8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        bf3 bf3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            bf3 bf3Var2 = this.b;
            ArrayList arrayList = (ArrayList) bf3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                gn8 gn8Var = (gn8) arrayList.get(size);
                if (gn8Var != this && gn8Var.g() && gn8Var.a.L0() == this.a.L0()) {
                    gn8Var.b();
                }
            }
            final tp4 tp4Var = new tp4(this, activity);
            this.e = tp4Var;
            RectF rectF = new RectF();
            dn8 dn8Var = tp4Var.b;
            boolean z2 = tp4Var.d;
            if (z2) {
                float M = bm.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) pd3.z(true).b;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = tp4.p(f4, M);
                } else {
                    n = (bm.q.x - M) - tp4.n();
                }
                if (f5 != -1.0f) {
                    e = tp4.e(f5, M);
                } else {
                    e = tp4.e(tp4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + bm.m;
                rectF.set(n, f6, n + M, M + f6);
                tp4Var.D = 1.0f;
                tp4Var.C = 1.0f;
            } else {
                tp4.k(rectF, dn8Var.U0(), dn8Var.R1());
                tp4Var.C = ((SharedPreferences) pd3.z(z2).b).getFloat("scale_factor", 1.0f);
                Point point = bm.q;
                tp4Var.D = (Math.min(point.x, point.y) - (tp4.n() * 2.0f)) / tp4Var.i();
            }
            tp4Var.A = (int) rectF.width();
            tp4Var.B = (int) rectF.height();
            tp4Var.E = rectF.left;
            tp4Var.F = rectF.top - bm.m;
            int U0 = dn8Var.U0();
            int R1 = dn8Var.R1();
            if (U0 > 0 && R1 > 0) {
                f = R1 / U0;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            apc apcVar = tp4Var.I;
            apcVar.q = f2;
            apcVar.a();
            mza mzaVar = new mza(tp4Var, tp4.W);
            nza nzaVar = new nza();
            nzaVar.a(0.75f);
            nzaVar.b(650.0f);
            mzaVar.m = nzaVar;
            mzaVar.a(new pv3() {
                @Override
                public final void a(mza mzaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    tp4 tp4Var2 = tp4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) pd3.z(tp4Var2.d).b).edit().putFloat("x", f7).apply();
                            tp4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) pd3.z(tp4Var2.d).b).edit().putFloat("y", f7).apply();
                            tp4Var2.a.b.d();
                            return;
                    }
                }
            });
            tp4Var.G = mzaVar;
            mza mzaVar2 = new mza(tp4Var, tp4.X);
            nza nzaVar2 = new nza();
            nzaVar2.a(0.75f);
            nzaVar2.b(650.0f);
            mzaVar2.m = nzaVar2;
            mzaVar2.a(new pv3() {
                @Override
                public final void a(mza mzaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    tp4 tp4Var2 = tp4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) pd3.z(tp4Var2.d).b).edit().putFloat("x", f7).apply();
                            tp4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) pd3.z(tp4Var2.d).b).edit().putFloat("y", f7).apply();
                            tp4Var2.a.b.d();
                            return;
                    }
                }
            });
            tp4Var.H = mzaVar2;
            Activity activity2 = tp4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new h63(tp4Var, (byte) 1));
            tp4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            tp4Var.s.setStylusScaleEnabled(false);
            tp4Var.t = new xl4(activity2, new qp4(tp4Var, scaledTouchSlop));
            tp4Var.k = new mp4(tp4Var, activity2, (byte) 1);
            sp4 sp4Var = new sp4(tp4Var, activity2);
            tp4Var.j = sp4Var;
            sp4Var.addView(tp4Var.k, h3f.c(-1.0f, -1));
            mp4 mp4Var = tp4Var.k;
            if (z2) {
                mp4Var.setOutlineProvider(hsc.a);
            } else {
                sj sjVar = hsc.a;
                mp4Var.setOutlineProvider(new fsc(0, bm.M(10.0f)));
                ezb.h(cyb.Pg, null, tp4Var.k);
            }
            tp4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            tp4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            tp4Var.n.setVisibility(8);
            tp4Var.k.addView(tp4Var.n, h3f.c(-1.0f, -1));
            if (z2) {
                rp4 rp4Var = new rp4(tp4Var, activity2);
                tp4Var.r = rp4Var;
                tp4Var.k.addView(rp4Var, h3f.c(-1.0f, -1));
                bf3Var = bf3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                apcVar.n = new v64(tp4Var);
                tp4Var.o = new mp4(tp4Var, activity2, (byte) 0);
                mp4 mp4Var2 = tp4Var.o;
                Objects.requireNonNull(mp4Var2);
                tp4Var.J = new a8a(new kl4(mp4Var2, (byte) 3), true);
                tp4Var.o.setWillNotDraw(false);
                tp4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                tp4Var.o.addView(view, h3f.c(-1.0f, -1));
                int M2 = bm.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232573);
                int i4 = cyb.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ezb.s(imageView2, i4, null, mode);
                int i5 = cyb.c6;
                bf3Var = bf3Var2;
                wv9 c0 = cyb.c0(cyb.v0(null, i5, false), 1, -1);
                azb M3 = ezb.M(i5);
                imageView2.setBackground(c0);
                ezb.j(imageView2, c0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        tp4 tp4Var2 = tp4Var;
                        switch (b2) {
                            case 0:
                                tp4Var2.a.c(true, true);
                                return;
                            case 1:
                                gn8 gn8Var2 = tp4Var2.a;
                                if (gn8Var2.c == 1) {
                                    bf3 bf3Var3 = gn8Var2.b;
                                    gl8 gl8Var = new gl8(gn8Var2, (byte) 9);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        gl8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(gl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            bg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                tp4Var2.r();
                                return;
                        }
                    }
                });
                tp4Var.o.addView(imageView2, h3f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232574);
                ezb.s(imageView3, i4, null, mode);
                wv9 c02 = cyb.c0(cyb.v0(null, i5, false), 1, -1);
                azb M4 = ezb.M(i5);
                imageView3.setBackground(c02);
                ezb.j(imageView3, c02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        tp4 tp4Var2 = tp4Var;
                        switch (b2) {
                            case 0:
                                tp4Var2.a.c(true, true);
                                return;
                            case 1:
                                gn8 gn8Var2 = tp4Var2.a;
                                if (gn8Var2.c == 1) {
                                    bf3 bf3Var3 = gn8Var2.b;
                                    gl8 gl8Var = new gl8(gn8Var2, (byte) 9);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        gl8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(gl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            bg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                tp4Var2.r();
                                return;
                        }
                    }
                });
                tp4Var.o.addView(imageView3, h3f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                tp4Var.p = imageView4;
                ezb.s(imageView4, i4, null, mode);
                ezb.R(tp4Var.p, cyb.c0(cyb.v0(null, i5, false), 1, -1), null, ezb.M(i5), null);
                tp4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        tp4 tp4Var2 = tp4Var;
                        switch (b2) {
                            case 0:
                                tp4Var2.a.c(true, true);
                                return;
                            case 1:
                                gn8 gn8Var2 = tp4Var2.a;
                                if (gn8Var2.c == 1) {
                                    bf3 bf3Var3 = gn8Var2.b;
                                    gl8 gl8Var = new gl8(gn8Var2, (byte) 9);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        gl8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(gl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            bg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                tp4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = tp4Var.p;
                if (dn8Var.C2()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                tp4Var.o.addView(tp4Var.p, h3f.e(38, 38, 17));
                ls1 ls1Var = new ls1(tp4Var, activity2);
                tp4Var.q = ls1Var;
                if (dn8Var.C2()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ls1Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                tp4Var.o.addView(tp4Var.q, h3f.c(-1.0f, -1));
                tp4Var.k.addView(tp4Var.o, h3f.c(-1.0f, -1));
            }
            View E0 = dn8Var.E0();
            tp4Var.m = E0;
            if (E0 != null) {
                bm.E2(E0);
                tp4Var.k.addView(tp4Var.m, 0, h3f.c(f3, i3));
            } else {
                hn8 hn8Var = new hn8(activity2);
                tp4Var.l = hn8Var;
                if (z2) {
                    hn8Var.setScaleX(1.0166667f);
                    tp4Var.l.setScaleY(1.0166667f);
                }
                tp4Var.k.addView(tp4Var.l, 0, h3f.c(-1.0f, -1));
            }
            if (bitmap != null && tp4Var.l != null) {
                tp4Var.n.setImageBitmap(bitmap);
                tp4Var.n.setVisibility(0);
                tp4Var.l.setFirstFrameCallback(new kp4(tp4Var, (byte) 3));
            }
            tp4Var.a();
            if (z) {
                tp4Var.j.setAlpha(0.0f);
                tp4Var.j.setScaleX(0.1f);
                tp4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(f73.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(tp4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(tp4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(tp4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            tp4Var.l();
            hn8 hn8Var2 = tp4Var.l;
            this.c = b;
            bf3Var.d();
            return hn8Var2;
        }
        xad.d(this.c, "startFloating in state ");
        return null;
    }
}
