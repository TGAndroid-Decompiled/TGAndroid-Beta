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
public final class po8 {
    public final mo8 a;
    public final xe3 b;
    public byte c = 0;
    public byte d = 0;
    public pq4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public po8(xe3 xe3Var, mo8 mo8Var) {
        this.b = xe3Var;
        this.a = mo8Var;
    }

    public final void a(ubf ubfVar) {
        pq4 pq4Var;
        if (this.c == 1 && (pq4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            pq4Var.O = true;
            pq4Var.d();
            nm.i3(new nj4(pq4Var, ubfVar, (byte) 16), 100L);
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
        pq4 pq4Var = this.e;
        xe3 xe3Var = this.b;
        mo8 mo8Var = this.a;
        if (pq4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(mo8Var);
            zh8 zh8Var = new zh8(mo8Var, (byte) 20);
            if (!pq4Var.O) {
                pq4Var.O = true;
                pq4Var.d();
                sza szaVar = pq4Var.H;
                if (szaVar != null) {
                    szaVar.d();
                    pq4Var.I.d();
                }
                if (z3 && pq4Var.i) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(i63.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(pq4Var.k, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(pq4Var.k, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(pq4Var.k, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new u5(pq4Var, zh8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    pq4Var.f(zh8Var);
                }
            }
            xe3Var.g(this, b);
            return;
        }
        mo8Var.U();
        xe3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        pq4 pq4Var = this.e;
        if (pq4Var != null) {
            try {
                ImageView imageView = pq4Var.o;
                if (imageView != null && imageView.getVisibility() == 0 && (pq4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) pq4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                qo8 qo8Var = pq4Var.m;
                if (qo8Var != null && qo8Var.isAvailable()) {
                    return pq4Var.m.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                ug4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        pq4 pq4Var = this.e;
        if (pq4Var != null) {
            pq4Var.l();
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

    public final qo8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        xe3 xe3Var;
        int i;
        int i2;
        float f3;
        int i3;
        int i4;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            xe3 xe3Var2 = this.b;
            ArrayList arrayList = (ArrayList) xe3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                po8 po8Var = (po8) arrayList.get(size);
                if (po8Var != this && po8Var.g() && po8Var.a.J() == this.a.J()) {
                    po8Var.b();
                }
            }
            final pq4 pq4Var = new pq4(this, activity);
            this.e = pq4Var;
            RectF rectF = new RectF();
            mo8 mo8Var = pq4Var.b;
            boolean z2 = pq4Var.d;
            if (z2) {
                float M = nm.M(126.0f);
                SharedPreferences sharedPreferences = mq4.c(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = pq4.p(f4, M);
                } else {
                    n = (nm.q.x - M) - pq4.n();
                }
                if (f5 != -1.0f) {
                    e = pq4.e(f5, M);
                } else {
                    e = pq4.e(pq4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + nm.m;
                rectF.set(n, f6, n + M, M + f6);
                pq4Var.E = 1.0f;
                pq4Var.D = 1.0f;
            } else {
                pq4.k(rectF, mo8Var.L(), mo8Var.a0());
                pq4Var.D = mq4.c(z2).a.getFloat("scale_factor", 1.0f);
                Point point = nm.q;
                pq4Var.E = (Math.min(point.x, point.y) - (pq4.n() * 2.0f)) / pq4Var.i();
            }
            pq4Var.B = (int) rectF.width();
            pq4Var.C = (int) rectF.height();
            pq4Var.F = rectF.left;
            pq4Var.G = rectF.top - nm.m;
            int L = mo8Var.L();
            int a0 = mo8Var.a0();
            if (L > 0 && a0 > 0) {
                f = a0 / L;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            fef fefVar = pq4Var.J;
            fefVar.q = f2;
            fefVar.a();
            sza szaVar = new sza(pq4Var, pq4.X);
            tza tzaVar = new tza();
            tzaVar.a(0.75f);
            tzaVar.b(650.0f);
            szaVar.m = tzaVar;
            szaVar.a(new fw3() {
                @Override
                public final void a(sza szaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    pq4 pq4Var2 = pq4Var;
                    switch (b2) {
                        case 0:
                            mq4.c(pq4Var2.d).a.edit().putFloat("x", f7).apply();
                            pq4Var2.a.b.d();
                            return;
                        default:
                            mq4.c(pq4Var2.d).a.edit().putFloat("y", f7).apply();
                            pq4Var2.a.b.d();
                            return;
                    }
                }
            });
            pq4Var.H = szaVar;
            sza szaVar2 = new sza(pq4Var, pq4.Y);
            tza tzaVar2 = new tza();
            tzaVar2.a(0.75f);
            tzaVar2.b(650.0f);
            szaVar2.m = tzaVar2;
            szaVar2.a(new fw3() {
                @Override
                public final void a(sza szaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    pq4 pq4Var2 = pq4Var;
                    switch (b2) {
                        case 0:
                            mq4.c(pq4Var2.d).a.edit().putFloat("x", f7).apply();
                            pq4Var2.a.b.d();
                            return;
                        default:
                            mq4.c(pq4Var2.d).a.edit().putFloat("y", f7).apply();
                            pq4Var2.a.b.d();
                            return;
                    }
                }
            });
            pq4Var.I = szaVar2;
            Activity activity2 = pq4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new k53(pq4Var, (byte) 1));
            pq4Var.t = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            pq4Var.t.setStylusScaleEnabled(false);
            pq4Var.u = new zd3(activity2, new lq4(pq4Var, scaledTouchSlop));
            pq4Var.l = new hq4(pq4Var, activity2, (byte) 1);
            oq4 oq4Var = new oq4(pq4Var, activity2);
            pq4Var.k = oq4Var;
            oq4Var.addView(pq4Var.l, euh.c(-1.0f, -1));
            hq4 hq4Var = pq4Var.l;
            if (z2) {
                hq4Var.setOutlineProvider(uif.a);
            } else {
                hk hkVar = uif.a;
                hq4Var.setOutlineProvider(new sif(0, nm.M(10.0f)));
                ane.h(yle.Pg, null, pq4Var.l);
            }
            hq4 hq4Var2 = pq4Var.l;
            boolean z3 = pq4Var.e;
            hq4Var2.setClipToOutline(!z3);
            ImageView imageView = new ImageView(activity2);
            pq4Var.o = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            pq4Var.o.setVisibility(8);
            pq4Var.l.addView(pq4Var.o, euh.c(-1.0f, -1));
            if (z2) {
                nq4 nq4Var = new nq4(pq4Var, activity2);
                pq4Var.s = nq4Var;
                pq4Var.l.addView(nq4Var, euh.c(-1.0f, -1));
                xe3Var = xe3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                fefVar.n = new be3(pq4Var, (byte) 6);
                pq4Var.p = new hq4(pq4Var, activity2, (byte) 0);
                hq4 hq4Var3 = pq4Var.p;
                Objects.requireNonNull(hq4Var3);
                pq4Var.K = new e9a(new al4(hq4Var3, (byte) 8), true);
                pq4Var.p.setWillNotDraw(false);
                pq4Var.p.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                pq4Var.p.addView(view, euh.c(-1.0f, -1));
                int M2 = nm.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232578);
                int i5 = yle.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ane.s(imageView2, i5, null, mode);
                int i6 = yle.c6;
                xe3Var = xe3Var2;
                qw9 d0 = yle.d0(yle.v0(null, i6, false), 1, -1);
                wme M3 = ane.M(i6);
                imageView2.setBackground(d0);
                ane.j(imageView2, d0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        pq4 pq4Var2 = pq4Var;
                        switch (b2) {
                            case 0:
                                pq4Var2.a.c(true, true);
                                return;
                            case 1:
                                po8 po8Var2 = pq4Var2.a;
                                if (po8Var2.c == 1) {
                                    xe3 xe3Var3 = po8Var2.b;
                                    zh8 zh8Var = new zh8(po8Var2, (byte) 21);
                                    if (xe3Var3.b && (launchActivity = (LaunchActivity) xe3Var3.f) != null && !nm.J1(launchActivity)) {
                                        zh8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xe3Var3.d).add(zh8Var);
                                    if (((LaunchActivity) xe3Var3.f) != null && !xe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xe3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ug4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                pq4Var2.r();
                                return;
                        }
                    }
                });
                pq4Var.p.addView(imageView2, euh.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232579);
                ane.s(imageView3, i5, null, mode);
                qw9 d02 = yle.d0(yle.v0(null, i6, false), 1, -1);
                wme M4 = ane.M(i6);
                imageView3.setBackground(d02);
                ane.j(imageView3, d02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        pq4 pq4Var2 = pq4Var;
                        switch (b2) {
                            case 0:
                                pq4Var2.a.c(true, true);
                                return;
                            case 1:
                                po8 po8Var2 = pq4Var2.a;
                                if (po8Var2.c == 1) {
                                    xe3 xe3Var3 = po8Var2.b;
                                    zh8 zh8Var = new zh8(po8Var2, (byte) 21);
                                    if (xe3Var3.b && (launchActivity = (LaunchActivity) xe3Var3.f) != null && !nm.J1(launchActivity)) {
                                        zh8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xe3Var3.d).add(zh8Var);
                                    if (((LaunchActivity) xe3Var3.f) != null && !xe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xe3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ug4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                pq4Var2.r();
                                return;
                        }
                    }
                });
                pq4Var.p.addView(imageView3, euh.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                pq4Var.q = imageView4;
                ane.s(imageView4, i5, null, mode);
                ane.R(pq4Var.q, yle.d0(yle.v0(null, i6, false), 1, -1), null, ane.M(i6), null);
                pq4Var.q.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        pq4 pq4Var2 = pq4Var;
                        switch (b2) {
                            case 0:
                                pq4Var2.a.c(true, true);
                                return;
                            case 1:
                                po8 po8Var2 = pq4Var2.a;
                                if (po8Var2.c == 1) {
                                    xe3 xe3Var3 = po8Var2.b;
                                    zh8 zh8Var = new zh8(po8Var2, (byte) 21);
                                    if (xe3Var3.b && (launchActivity = (LaunchActivity) xe3Var3.f) != null && !nm.J1(launchActivity)) {
                                        zh8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xe3Var3.d).add(zh8Var);
                                    if (((LaunchActivity) xe3Var3.f) != null && !xe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xe3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ug4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                pq4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = pq4Var.q;
                if (mo8Var.l0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                pq4Var.p.addView(pq4Var.q, euh.e(38, 38, 17));
                zc zcVar = new zc(pq4Var, activity2);
                pq4Var.r = zcVar;
                if (mo8Var.l0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                zcVar.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                pq4Var.p.addView(pq4Var.r, euh.c(-1.0f, -1));
                pq4Var.l.addView(pq4Var.p, euh.c(-1.0f, -1));
            }
            View G = mo8Var.G();
            pq4Var.n = G;
            if (G != null) {
                nm.F2(G);
                hq4 hq4Var4 = pq4Var.l;
                View view2 = pq4Var.n;
                FrameLayout.LayoutParams c = euh.c(f3, i3);
                i4 = 0;
                hq4Var4.addView(view2, 0, c);
            } else {
                qo8 qo8Var = new qo8(activity2);
                pq4Var.m = qo8Var;
                if (z2 && !z3) {
                    qo8Var.setScaleX(1.0166667f);
                    pq4Var.m.setScaleY(1.0166667f);
                }
                i4 = 0;
                pq4Var.l.addView(pq4Var.m, 0, euh.c(-1.0f, -1));
            }
            if (bitmap != null && pq4Var.m != null) {
                pq4Var.o.setImageBitmap(bitmap);
                pq4Var.o.setVisibility(i4);
                pq4Var.m.setFirstFrameCallback(new fq4(pq4Var, (byte) 3));
            }
            pq4Var.a();
            if (z) {
                pq4Var.k.setAlpha(0.0f);
                pq4Var.k.setScaleX(0.1f);
                pq4Var.k.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(i63.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(pq4Var.k, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(pq4Var.k, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(pq4Var.k, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            pq4Var.l();
            qo8 qo8Var2 = pq4Var.m;
            this.c = b;
            xe3Var.d();
            return qo8Var2;
        }
        i3g.g(this.c, "startFloating in state ");
        return null;
    }
}
