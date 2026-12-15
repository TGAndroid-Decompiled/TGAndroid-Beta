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
public final class dn8 {
    public final an8 a;
    public final bf3 b;
    public byte c = 0;
    public byte d = 0;
    public rp4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public dn8(bf3 bf3Var, an8 an8Var) {
        this.b = bf3Var;
        this.a = an8Var;
    }

    public final void a(qmc qmcVar) {
        rp4 rp4Var;
        if (this.c == 1 && (rp4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            rp4Var.N = true;
            rp4Var.d();
            bm.g3(new pi4(rp4Var, qmcVar, (byte) 8), 100L);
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
        rp4 rp4Var = this.e;
        bf3 bf3Var = this.b;
        an8 an8Var = this.a;
        if (rp4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(an8Var);
            dl8 dl8Var = new dl8(an8Var, (byte) 8);
            if (!rp4Var.N) {
                rp4Var.N = true;
                rp4Var.d();
                jza jzaVar = rp4Var.G;
                if (jzaVar != null) {
                    jzaVar.d();
                    rp4Var.H.d();
                }
                if (z3 && rp4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(f73.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(rp4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(rp4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(rp4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(rp4Var, dl8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    rp4Var.f(dl8Var);
                }
            }
            bf3Var.j(this, b);
            return;
        }
        an8Var.v1();
        bf3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        rp4 rp4Var = this.e;
        if (rp4Var != null) {
            try {
                ImageView imageView = rp4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (rp4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) rp4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                en8 en8Var = rp4Var.l;
                if (en8Var != null && en8Var.isAvailable()) {
                    return rp4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                zf4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        rp4 rp4Var = this.e;
        if (rp4Var != null) {
            rp4Var.l();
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

    public final en8 i(Activity activity, Bitmap bitmap, boolean z) {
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
                dn8 dn8Var = (dn8) arrayList.get(size);
                if (dn8Var != this && dn8Var.g() && dn8Var.a.L0() == this.a.L0()) {
                    dn8Var.b();
                }
            }
            final rp4 rp4Var = new rp4(this, activity);
            this.e = rp4Var;
            RectF rectF = new RectF();
            an8 an8Var = rp4Var.b;
            boolean z2 = rp4Var.d;
            if (z2) {
                float M = bm.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) pd3.z(true).b;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = rp4.p(f4, M);
                } else {
                    n = (bm.q.x - M) - rp4.n();
                }
                if (f5 != -1.0f) {
                    e = rp4.e(f5, M);
                } else {
                    e = rp4.e(rp4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + bm.m;
                rectF.set(n, f6, n + M, M + f6);
                rp4Var.D = 1.0f;
                rp4Var.C = 1.0f;
            } else {
                rp4.k(rectF, an8Var.U0(), an8Var.R1());
                rp4Var.C = ((SharedPreferences) pd3.z(z2).b).getFloat("scale_factor", 1.0f);
                Point point = bm.q;
                rp4Var.D = (Math.min(point.x, point.y) - (rp4.n() * 2.0f)) / rp4Var.i();
            }
            rp4Var.A = (int) rectF.width();
            rp4Var.B = (int) rectF.height();
            rp4Var.E = rectF.left;
            rp4Var.F = rectF.top - bm.m;
            int U0 = an8Var.U0();
            int R1 = an8Var.R1();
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
            toc tocVar = rp4Var.I;
            tocVar.q = f2;
            tocVar.a();
            jza jzaVar = new jza(rp4Var, rp4.W);
            kza kzaVar = new kza();
            kzaVar.a(0.75f);
            kzaVar.b(650.0f);
            jzaVar.m = kzaVar;
            jzaVar.a(new nv3() {
                @Override
                public final void a(jza jzaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    rp4 rp4Var2 = rp4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) pd3.z(rp4Var2.d).b).edit().putFloat("x", f7).apply();
                            rp4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) pd3.z(rp4Var2.d).b).edit().putFloat("y", f7).apply();
                            rp4Var2.a.b.d();
                            return;
                    }
                }
            });
            rp4Var.G = jzaVar;
            jza jzaVar2 = new jza(rp4Var, rp4.X);
            kza kzaVar2 = new kza();
            kzaVar2.a(0.75f);
            kzaVar2.b(650.0f);
            jzaVar2.m = kzaVar2;
            jzaVar2.a(new nv3() {
                @Override
                public final void a(jza jzaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    rp4 rp4Var2 = rp4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) pd3.z(rp4Var2.d).b).edit().putFloat("x", f7).apply();
                            rp4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) pd3.z(rp4Var2.d).b).edit().putFloat("y", f7).apply();
                            rp4Var2.a.b.d();
                            return;
                    }
                }
            });
            rp4Var.H = jzaVar2;
            Activity activity2 = rp4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new h63(rp4Var, (byte) 1));
            rp4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            rp4Var.s.setStylusScaleEnabled(false);
            rp4Var.t = new vl4(activity2, new op4(rp4Var, scaledTouchSlop));
            rp4Var.k = new kp4(rp4Var, activity2, (byte) 1);
            qp4 qp4Var = new qp4(rp4Var, activity2);
            rp4Var.j = qp4Var;
            qp4Var.addView(rp4Var.k, x2f.c(-1.0f, -1));
            kp4 kp4Var = rp4Var.k;
            if (z2) {
                kp4Var.setOutlineProvider(zrc.a);
            } else {
                sj sjVar = zrc.a;
                kp4Var.setOutlineProvider(new xrc(0, bm.M(10.0f)));
                xyb.h(vxb.Pg, null, rp4Var.k);
            }
            rp4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            rp4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            rp4Var.n.setVisibility(8);
            rp4Var.k.addView(rp4Var.n, x2f.c(-1.0f, -1));
            if (z2) {
                pp4 pp4Var = new pp4(rp4Var, activity2);
                rp4Var.r = pp4Var;
                rp4Var.k.addView(pp4Var, x2f.c(-1.0f, -1));
                bf3Var = bf3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                tocVar.n = new t64(rp4Var);
                rp4Var.o = new kp4(rp4Var, activity2, (byte) 0);
                kp4 kp4Var2 = rp4Var.o;
                Objects.requireNonNull(kp4Var2);
                rp4Var.J = new x7a(new il4(kp4Var2, (byte) 3), true);
                rp4Var.o.setWillNotDraw(false);
                rp4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                rp4Var.o.addView(view, x2f.c(-1.0f, -1));
                int M2 = bm.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232573);
                int i4 = vxb.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                xyb.s(imageView2, i4, null, mode);
                int i5 = vxb.c6;
                bf3Var = bf3Var2;
                tv9 c0 = vxb.c0(vxb.v0(null, i5, false), 1, -1);
                tyb M3 = xyb.M(i5);
                imageView2.setBackground(c0);
                xyb.j(imageView2, c0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        rp4 rp4Var2 = rp4Var;
                        switch (b2) {
                            case 0:
                                rp4Var2.a.c(true, true);
                                return;
                            case 1:
                                dn8 dn8Var2 = rp4Var2.a;
                                if (dn8Var2.c == 1) {
                                    bf3 bf3Var3 = dn8Var2.b;
                                    dl8 dl8Var = new dl8(dn8Var2, (byte) 9);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        dl8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(dl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                rp4Var2.r();
                                return;
                        }
                    }
                });
                rp4Var.o.addView(imageView2, x2f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232574);
                xyb.s(imageView3, i4, null, mode);
                tv9 c02 = vxb.c0(vxb.v0(null, i5, false), 1, -1);
                tyb M4 = xyb.M(i5);
                imageView3.setBackground(c02);
                xyb.j(imageView3, c02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        rp4 rp4Var2 = rp4Var;
                        switch (b2) {
                            case 0:
                                rp4Var2.a.c(true, true);
                                return;
                            case 1:
                                dn8 dn8Var2 = rp4Var2.a;
                                if (dn8Var2.c == 1) {
                                    bf3 bf3Var3 = dn8Var2.b;
                                    dl8 dl8Var = new dl8(dn8Var2, (byte) 9);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        dl8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(dl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                rp4Var2.r();
                                return;
                        }
                    }
                });
                rp4Var.o.addView(imageView3, x2f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                rp4Var.p = imageView4;
                xyb.s(imageView4, i4, null, mode);
                xyb.R(rp4Var.p, vxb.c0(vxb.v0(null, i5, false), 1, -1), null, xyb.M(i5), null);
                rp4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        rp4 rp4Var2 = rp4Var;
                        switch (b2) {
                            case 0:
                                rp4Var2.a.c(true, true);
                                return;
                            case 1:
                                dn8 dn8Var2 = rp4Var2.a;
                                if (dn8Var2.c == 1) {
                                    bf3 bf3Var3 = dn8Var2.b;
                                    dl8 dl8Var = new dl8(dn8Var2, (byte) 9);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        dl8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(dl8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                rp4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = rp4Var.p;
                if (an8Var.C2()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                rp4Var.o.addView(rp4Var.p, x2f.e(38, 38, 17));
                ls1 ls1Var = new ls1(rp4Var, activity2);
                rp4Var.q = ls1Var;
                if (an8Var.C2()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ls1Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                rp4Var.o.addView(rp4Var.q, x2f.c(-1.0f, -1));
                rp4Var.k.addView(rp4Var.o, x2f.c(-1.0f, -1));
            }
            View E0 = an8Var.E0();
            rp4Var.m = E0;
            if (E0 != null) {
                bm.E2(E0);
                rp4Var.k.addView(rp4Var.m, 0, x2f.c(f3, i3));
            } else {
                en8 en8Var = new en8(activity2);
                rp4Var.l = en8Var;
                if (z2) {
                    en8Var.setScaleX(1.0166667f);
                    rp4Var.l.setScaleY(1.0166667f);
                }
                rp4Var.k.addView(rp4Var.l, 0, x2f.c(-1.0f, -1));
            }
            if (bitmap != null && rp4Var.l != null) {
                rp4Var.n.setImageBitmap(bitmap);
                rp4Var.n.setVisibility(0);
                rp4Var.l.setFirstFrameCallback(new ip4(rp4Var, (byte) 3));
            }
            rp4Var.a();
            if (z) {
                rp4Var.j.setAlpha(0.0f);
                rp4Var.j.setScaleX(0.1f);
                rp4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(f73.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(rp4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(rp4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(rp4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            rp4Var.l();
            en8 en8Var2 = rp4Var.l;
            this.c = b;
            bf3Var.d();
            return en8Var2;
        }
        oad.d(this.c, "startFloating in state ");
        return null;
    }
}
