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
public final class gl8 {
    public final dl8 a;
    public final ke3 b;
    public byte c = 0;
    public byte d = 0;
    public ap4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public gl8(ke3 ke3Var, dl8 dl8Var) {
        this.b = ke3Var;
        this.a = dl8Var;
    }

    public final void a(mkc mkcVar) {
        ap4 ap4Var;
        if (this.c == 1 && (ap4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            ap4Var.N = true;
            ap4Var.d();
            ul.f3(new zh4(ap4Var, mkcVar, (byte) 9), 100L);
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
        ap4 ap4Var = this.e;
        ke3 ke3Var = this.b;
        dl8 dl8Var = this.a;
        if (ap4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(dl8Var);
            dk8 dk8Var = new dk8(dl8Var, (byte) 4);
            if (!ap4Var.N) {
                ap4Var.N = true;
                ap4Var.d();
                jxa jxaVar = ap4Var.G;
                if (jxaVar != null) {
                    jxaVar.d();
                    ap4Var.H.d();
                }
                if (z3 && ap4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(n63.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(ap4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(ap4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(ap4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(ap4Var, dk8Var, (byte) 22));
                    animatorSet.start();
                } else {
                    ap4Var.f(dk8Var);
                }
            }
            ke3Var.g(this, b);
            return;
        }
        dl8Var.m0();
        ke3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        ap4 ap4Var = this.e;
        if (ap4Var != null) {
            try {
                ImageView imageView = ap4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (ap4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) ap4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                hl8 hl8Var = ap4Var.l;
                if (hl8Var != null && hl8Var.isAvailable()) {
                    return ap4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                if4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        ap4 ap4Var = this.e;
        if (ap4Var != null) {
            ap4Var.l();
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

    public final hl8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        ke3 ke3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            ke3 ke3Var2 = this.b;
            ArrayList arrayList = (ArrayList) ke3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                gl8 gl8Var = (gl8) arrayList.get(size);
                if (gl8Var != this && gl8Var.g() && gl8Var.a.W() == this.a.W()) {
                    gl8Var.b();
                }
            }
            final ap4 ap4Var = new ap4(this, activity);
            this.e = ap4Var;
            RectF rectF = new RectF();
            dl8 dl8Var = ap4Var.b;
            boolean z2 = ap4Var.d;
            if (z2) {
                float M = ul.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) pm4.V(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = ap4.p(f4, M);
                } else {
                    n = (ul.q.x - M) - ap4.n();
                }
                if (f5 != -1.0f) {
                    e = ap4.e(f5, M);
                } else {
                    e = ap4.e(ap4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + ul.m;
                rectF.set(n, f6, n + M, M + f6);
                ap4Var.D = 1.0f;
                ap4Var.C = 1.0f;
            } else {
                ap4.k(rectF, dl8Var.Z(), dl8Var.x0());
                ap4Var.C = ((SharedPreferences) pm4.V(z2).a).getFloat("scale_factor", 1.0f);
                Point point = ul.q;
                ap4Var.D = (Math.min(point.x, point.y) - (ap4.n() * 2.0f)) / ap4Var.i();
            }
            ap4Var.A = (int) rectF.width();
            ap4Var.B = (int) rectF.height();
            ap4Var.E = rectF.left;
            ap4Var.F = rectF.top - ul.m;
            int Z = dl8Var.Z();
            int x0 = dl8Var.x0();
            if (Z > 0 && x0 > 0) {
                f = x0 / Z;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            omc omcVar = ap4Var.I;
            omcVar.q = f2;
            omcVar.a();
            jxa jxaVar = new jxa(ap4Var, ap4.W);
            kxa kxaVar = new kxa();
            kxaVar.a(0.75f);
            kxaVar.b(650.0f);
            jxaVar.m = kxaVar;
            jxaVar.a(new xu3() {
                @Override
                public final void a(jxa jxaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    ap4 ap4Var2 = ap4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) pm4.V(ap4Var2.d).a).edit().putFloat("x", f7).apply();
                            ap4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) pm4.V(ap4Var2.d).a).edit().putFloat("y", f7).apply();
                            ap4Var2.a.b.d();
                            return;
                    }
                }
            });
            ap4Var.G = jxaVar;
            jxa jxaVar2 = new jxa(ap4Var, ap4.X);
            kxa kxaVar2 = new kxa();
            kxaVar2.a(0.75f);
            kxaVar2.b(650.0f);
            jxaVar2.m = kxaVar2;
            jxaVar2.a(new xu3() {
                @Override
                public final void a(jxa jxaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    ap4 ap4Var2 = ap4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) pm4.V(ap4Var2.d).a).edit().putFloat("x", f7).apply();
                            ap4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) pm4.V(ap4Var2.d).a).edit().putFloat("y", f7).apply();
                            ap4Var2.a.b.d();
                            return;
                    }
                }
            });
            ap4Var.H = jxaVar2;
            Activity activity2 = ap4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new p53(ap4Var, (byte) 1));
            ap4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            ap4Var.s.setStylusScaleEnabled(false);
            ap4Var.t = new kt4(activity2, new wo4(ap4Var, scaledTouchSlop));
            ap4Var.k = new so4(ap4Var, activity2, (byte) 1);
            zo4 zo4Var = new zo4(ap4Var, activity2);
            ap4Var.j = zo4Var;
            zo4Var.addView(ap4Var.k, n0f.c(-1.0f, -1));
            so4 so4Var = ap4Var.k;
            if (z2) {
                so4Var.setOutlineProvider(wpc.a);
            } else {
                mj mjVar = wpc.a;
                so4Var.setOutlineProvider(new upc(0, ul.M(10.0f)));
                qwb.h(svb.Vg, null, ap4Var.k);
            }
            ap4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            ap4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            ap4Var.n.setVisibility(8);
            ap4Var.k.addView(ap4Var.n, n0f.c(-1.0f, -1));
            if (z2) {
                xo4 xo4Var = new xo4(ap4Var, activity2);
                ap4Var.r = xo4Var;
                ap4Var.k.addView(xo4Var, n0f.c(-1.0f, -1));
                ke3Var = ke3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                omcVar.n = new v35(ap4Var, (byte) 28);
                ap4Var.o = new so4(ap4Var, activity2, (byte) 0);
                so4 so4Var2 = ap4Var.o;
                Objects.requireNonNull(so4Var2);
                ap4Var.J = new f6a(new sk4(so4Var2, (byte) 3), true);
                ap4Var.o.setWillNotDraw(false);
                ap4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                ap4Var.o.addView(view, n0f.c(-1.0f, -1));
                int M2 = ul.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232571);
                int i4 = svb.Wg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qwb.s(imageView2, i4, null, mode);
                int i5 = svb.i6;
                ke3Var = ke3Var2;
                kg0 f0 = svb.f0(svb.x0(null, i5, false), 1, -1);
                mwb M3 = qwb.M(i5);
                imageView2.setBackground(f0);
                qwb.j(imageView2, f0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        ap4 ap4Var2 = ap4Var;
                        switch (b2) {
                            case 0:
                                ap4Var2.a.c(true, true);
                                return;
                            case 1:
                                gl8 gl8Var2 = ap4Var2.a;
                                if (gl8Var2.c == 1) {
                                    ke3 ke3Var3 = gl8Var2.b;
                                    dk8 dk8Var = new dk8(gl8Var2, (byte) 5);
                                    if (ke3Var3.b && (launchActivity = (LaunchActivity) ke3Var3.f) != null && !ul.H1(launchActivity)) {
                                        dk8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ke3Var3.d).add(dk8Var);
                                    if (((LaunchActivity) ke3Var3.f) != null && !ke3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ke3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            if4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                ap4Var2.r();
                                return;
                        }
                    }
                });
                ap4Var.o.addView(imageView2, n0f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232572);
                qwb.s(imageView3, i4, null, mode);
                kg0 f02 = svb.f0(svb.x0(null, i5, false), 1, -1);
                mwb M4 = qwb.M(i5);
                imageView3.setBackground(f02);
                qwb.j(imageView3, f02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        ap4 ap4Var2 = ap4Var;
                        switch (b2) {
                            case 0:
                                ap4Var2.a.c(true, true);
                                return;
                            case 1:
                                gl8 gl8Var2 = ap4Var2.a;
                                if (gl8Var2.c == 1) {
                                    ke3 ke3Var3 = gl8Var2.b;
                                    dk8 dk8Var = new dk8(gl8Var2, (byte) 5);
                                    if (ke3Var3.b && (launchActivity = (LaunchActivity) ke3Var3.f) != null && !ul.H1(launchActivity)) {
                                        dk8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ke3Var3.d).add(dk8Var);
                                    if (((LaunchActivity) ke3Var3.f) != null && !ke3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ke3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            if4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                ap4Var2.r();
                                return;
                        }
                    }
                });
                ap4Var.o.addView(imageView3, n0f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                ap4Var.p = imageView4;
                qwb.s(imageView4, i4, null, mode);
                qwb.R(ap4Var.p, svb.f0(svb.x0(null, i5, false), 1, -1), null, qwb.M(i5), null);
                ap4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        ap4 ap4Var2 = ap4Var;
                        switch (b2) {
                            case 0:
                                ap4Var2.a.c(true, true);
                                return;
                            case 1:
                                gl8 gl8Var2 = ap4Var2.a;
                                if (gl8Var2.c == 1) {
                                    ke3 ke3Var3 = gl8Var2.b;
                                    dk8 dk8Var = new dk8(gl8Var2, (byte) 5);
                                    if (ke3Var3.b && (launchActivity = (LaunchActivity) ke3Var3.f) != null && !ul.H1(launchActivity)) {
                                        dk8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ke3Var3.d).add(dk8Var);
                                    if (((LaunchActivity) ke3Var3.f) != null && !ke3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ke3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            if4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                ap4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = ap4Var.p;
                if (dl8Var.K0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                ap4Var.o.addView(ap4Var.p, n0f.e(38, 38, 17));
                yo4 yo4Var = new yo4(ap4Var, activity2);
                ap4Var.q = yo4Var;
                if (dl8Var.K0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                yo4Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                ap4Var.o.addView(ap4Var.q, n0f.c(-1.0f, -1));
                ap4Var.k.addView(ap4Var.o, n0f.c(-1.0f, -1));
            }
            View T = dl8Var.T();
            ap4Var.m = T;
            if (T != null) {
                ul.D2(T);
                ap4Var.k.addView(ap4Var.m, 0, n0f.c(f3, i3));
            } else {
                hl8 hl8Var = new hl8(activity2);
                ap4Var.l = hl8Var;
                if (z2) {
                    hl8Var.setScaleX(1.0166667f);
                    ap4Var.l.setScaleY(1.0166667f);
                }
                ap4Var.k.addView(ap4Var.l, 0, n0f.c(-1.0f, -1));
            }
            if (bitmap != null && ap4Var.l != null) {
                ap4Var.n.setImageBitmap(bitmap);
                ap4Var.n.setVisibility(0);
                ap4Var.l.setFirstFrameCallback(new qo4(ap4Var, (byte) 3));
            }
            ap4Var.a();
            if (z) {
                ap4Var.j.setAlpha(0.0f);
                ap4Var.j.setScaleX(0.1f);
                ap4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(n63.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(ap4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(ap4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(ap4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            ap4Var.l();
            hl8 hl8Var2 = ap4Var.l;
            this.c = b;
            ke3Var.d();
            return hl8Var2;
        }
        i8d.g(this.c, "startFloating in state ");
        return null;
    }
}
