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
public final class jn8 {
    public final gn8 a;
    public final bf3 b;
    public byte c = 0;
    public byte d = 0;
    public up4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public jn8(bf3 bf3Var, gn8 gn8Var) {
        this.b = bf3Var;
        this.a = gn8Var;
    }

    public final void a(cnc cncVar) {
        up4 up4Var;
        if (this.c == 1 && (up4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            up4Var.N = true;
            up4Var.d();
            bm.g3(new si4(up4Var, cncVar, (byte) 8), 100L);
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
        up4 up4Var = this.e;
        bf3 bf3Var = this.b;
        gn8 gn8Var = this.a;
        if (up4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(gn8Var);
            il8 il8Var = new il8(gn8Var, (byte) 9);
            if (!up4Var.N) {
                up4Var.N = true;
                up4Var.d();
                pza pzaVar = up4Var.G;
                if (pzaVar != null) {
                    pzaVar.d();
                    up4Var.H.d();
                }
                if (z3 && up4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(f73.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(up4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(up4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(up4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(up4Var, il8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    up4Var.f(il8Var);
                }
            }
            bf3Var.j(this, b);
            return;
        }
        gn8Var.v1();
        bf3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        up4 up4Var = this.e;
        if (up4Var != null) {
            try {
                ImageView imageView = up4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (up4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) up4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                kn8 kn8Var = up4Var.l;
                if (kn8Var != null && kn8Var.isAvailable()) {
                    return up4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                cg4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        up4 up4Var = this.e;
        if (up4Var != null) {
            up4Var.l();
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

    public final kn8 i(Activity activity, Bitmap bitmap, boolean z) {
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
                jn8 jn8Var = (jn8) arrayList.get(size);
                if (jn8Var != this && jn8Var.g() && jn8Var.a.L0() == this.a.L0()) {
                    jn8Var.b();
                }
            }
            final up4 up4Var = new up4(this, activity);
            this.e = up4Var;
            RectF rectF = new RectF();
            gn8 gn8Var = up4Var.b;
            boolean z2 = up4Var.d;
            if (z2) {
                float M = bm.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) pd3.z(true).b;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = up4.p(f4, M);
                } else {
                    n = (bm.q.x - M) - up4.n();
                }
                if (f5 != -1.0f) {
                    e = up4.e(f5, M);
                } else {
                    e = up4.e(up4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + bm.m;
                rectF.set(n, f6, n + M, M + f6);
                up4Var.D = 1.0f;
                up4Var.C = 1.0f;
            } else {
                up4.k(rectF, gn8Var.U0(), gn8Var.R1());
                up4Var.C = ((SharedPreferences) pd3.z(z2).b).getFloat("scale_factor", 1.0f);
                Point point = bm.q;
                up4Var.D = (Math.min(point.x, point.y) - (up4.n() * 2.0f)) / up4Var.i();
            }
            up4Var.A = (int) rectF.width();
            up4Var.B = (int) rectF.height();
            up4Var.E = rectF.left;
            up4Var.F = rectF.top - bm.m;
            int U0 = gn8Var.U0();
            int R1 = gn8Var.R1();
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
            epc epcVar = up4Var.I;
            epcVar.q = f2;
            epcVar.a();
            pza pzaVar = new pza(up4Var, up4.W);
            qza qzaVar = new qza();
            qzaVar.a(0.75f);
            qzaVar.b(650.0f);
            pzaVar.m = qzaVar;
            pzaVar.a(new qv3() {
                @Override
                public final void a(pza pzaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    up4 up4Var2 = up4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) pd3.z(up4Var2.d).b).edit().putFloat("x", f7).apply();
                            up4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) pd3.z(up4Var2.d).b).edit().putFloat("y", f7).apply();
                            up4Var2.a.b.d();
                            return;
                    }
                }
            });
            up4Var.G = pzaVar;
            pza pzaVar2 = new pza(up4Var, up4.X);
            qza qzaVar2 = new qza();
            qzaVar2.a(0.75f);
            qzaVar2.b(650.0f);
            pzaVar2.m = qzaVar2;
            pzaVar2.a(new qv3() {
                @Override
                public final void a(pza pzaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    up4 up4Var2 = up4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) pd3.z(up4Var2.d).b).edit().putFloat("x", f7).apply();
                            up4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) pd3.z(up4Var2.d).b).edit().putFloat("y", f7).apply();
                            up4Var2.a.b.d();
                            return;
                    }
                }
            });
            up4Var.H = pzaVar2;
            Activity activity2 = up4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new h63(up4Var, (byte) 1));
            up4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            up4Var.s.setStylusScaleEnabled(false);
            up4Var.t = new yl4(activity2, new rp4(up4Var, scaledTouchSlop));
            up4Var.k = new np4(up4Var, activity2, (byte) 1);
            tp4 tp4Var = new tp4(up4Var, activity2);
            up4Var.j = tp4Var;
            tp4Var.addView(up4Var.k, l3f.c(-1.0f, -1));
            np4 np4Var = up4Var.k;
            if (z2) {
                np4Var.setOutlineProvider(lsc.a);
            } else {
                sj sjVar = lsc.a;
                np4Var.setOutlineProvider(new jsc(0, bm.M(10.0f)));
                izb.h(gyb.Pg, null, up4Var.k);
            }
            up4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            up4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            up4Var.n.setVisibility(8);
            up4Var.k.addView(up4Var.n, l3f.c(-1.0f, -1));
            if (z2) {
                sp4 sp4Var = new sp4(up4Var, activity2);
                up4Var.r = sp4Var;
                up4Var.k.addView(sp4Var, l3f.c(-1.0f, -1));
                bf3Var = bf3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                epcVar.n = new w64(up4Var);
                up4Var.o = new np4(up4Var, activity2, (byte) 0);
                np4 np4Var2 = up4Var.o;
                Objects.requireNonNull(np4Var2);
                up4Var.J = new d8a(new ll4(np4Var2, (byte) 3), true);
                up4Var.o.setWillNotDraw(false);
                up4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                up4Var.o.addView(view, l3f.c(-1.0f, -1));
                int M2 = bm.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232573);
                int i4 = gyb.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                izb.s(imageView2, i4, null, mode);
                int i5 = gyb.c6;
                bf3Var = bf3Var2;
                zv9 c0 = gyb.c0(gyb.v0(null, i5, false), 1, -1);
                ezb M3 = izb.M(i5);
                imageView2.setBackground(c0);
                izb.j(imageView2, c0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        up4 up4Var2 = up4Var;
                        switch (b2) {
                            case 0:
                                up4Var2.a.c(true, true);
                                return;
                            case 1:
                                jn8 jn8Var2 = up4Var2.a;
                                if (jn8Var2.c == 1) {
                                    bf3 bf3Var3 = jn8Var2.b;
                                    il8 il8Var = new il8(jn8Var2, (byte) 10);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        il8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(il8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            cg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                up4Var2.r();
                                return;
                        }
                    }
                });
                up4Var.o.addView(imageView2, l3f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232574);
                izb.s(imageView3, i4, null, mode);
                zv9 c02 = gyb.c0(gyb.v0(null, i5, false), 1, -1);
                ezb M4 = izb.M(i5);
                imageView3.setBackground(c02);
                izb.j(imageView3, c02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        up4 up4Var2 = up4Var;
                        switch (b2) {
                            case 0:
                                up4Var2.a.c(true, true);
                                return;
                            case 1:
                                jn8 jn8Var2 = up4Var2.a;
                                if (jn8Var2.c == 1) {
                                    bf3 bf3Var3 = jn8Var2.b;
                                    il8 il8Var = new il8(jn8Var2, (byte) 10);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        il8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(il8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            cg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                up4Var2.r();
                                return;
                        }
                    }
                });
                up4Var.o.addView(imageView3, l3f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                up4Var.p = imageView4;
                izb.s(imageView4, i4, null, mode);
                izb.R(up4Var.p, gyb.c0(gyb.v0(null, i5, false), 1, -1), null, izb.M(i5), null);
                up4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        up4 up4Var2 = up4Var;
                        switch (b2) {
                            case 0:
                                up4Var2.a.c(true, true);
                                return;
                            case 1:
                                jn8 jn8Var2 = up4Var2.a;
                                if (jn8Var2.c == 1) {
                                    bf3 bf3Var3 = jn8Var2.b;
                                    il8 il8Var = new il8(jn8Var2, (byte) 10);
                                    if (bf3Var3.b && (launchActivity = (LaunchActivity) bf3Var3.f) != null && !bm.I1(launchActivity)) {
                                        il8Var.run();
                                        return;
                                    }
                                    ((ArrayList) bf3Var3.d).add(il8Var);
                                    if (((LaunchActivity) bf3Var3.f) != null && !bf3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) bf3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            cg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                up4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = up4Var.p;
                if (gn8Var.C2()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                up4Var.o.addView(up4Var.p, l3f.e(38, 38, 17));
                ls1 ls1Var = new ls1(up4Var, activity2);
                up4Var.q = ls1Var;
                if (gn8Var.C2()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ls1Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                up4Var.o.addView(up4Var.q, l3f.c(-1.0f, -1));
                up4Var.k.addView(up4Var.o, l3f.c(-1.0f, -1));
            }
            View E0 = gn8Var.E0();
            up4Var.m = E0;
            if (E0 != null) {
                bm.E2(E0);
                up4Var.k.addView(up4Var.m, 0, l3f.c(f3, i3));
            } else {
                kn8 kn8Var = new kn8(activity2);
                up4Var.l = kn8Var;
                if (z2) {
                    kn8Var.setScaleX(1.0166667f);
                    up4Var.l.setScaleY(1.0166667f);
                }
                up4Var.k.addView(up4Var.l, 0, l3f.c(-1.0f, -1));
            }
            if (bitmap != null && up4Var.l != null) {
                up4Var.n.setImageBitmap(bitmap);
                up4Var.n.setVisibility(0);
                up4Var.l.setFirstFrameCallback(new lp4(up4Var, (byte) 3));
            }
            up4Var.a();
            if (z) {
                up4Var.j.setAlpha(0.0f);
                up4Var.j.setScaleX(0.1f);
                up4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(f73.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(up4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(up4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(up4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            up4Var.l();
            kn8 kn8Var2 = up4Var.l;
            this.c = b;
            bf3Var.d();
            return kn8Var2;
        }
        bbd.d(this.c, "startFloating in state ");
        return null;
    }
}
