package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public abstract class g44 extends FrameLayout implements ptb, ta4 {
    public ValueAnimator E;
    public yx3 F;
    public boolean G;
    public final s44 H;
    public final dn0 a;
    public final byte b;
    public final o1a c;
    public final e44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final f44 r;
    public final fu s;
    public final View w;
    public float x;
    public boolean y;

    public g44(s44 s44Var, Context context, int i) {
        super(context);
        int x;
        int x2;
        int x3;
        int x4;
        e44 e44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.H = s44Var;
        this.a = new dn0(0, this, k63.g, 200L, false);
        this.y = false;
        tub tubVar = uub.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = wtb.Cf;
        stb stbVar = s44Var.a2;
        boolean z = s44Var.j2;
        uub.h(i4, stbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, pl.g1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (s44Var.v0) {
            uub.h(wtb.zf, stbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, s44Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = pl.M(18.0f);
        if (z) {
            x = s44Var.t(0.06f);
        } else {
            x = s44Var.x(wtb.Af);
        }
        frameLayout.setBackground(wtb.b0(M, x));
        frameLayout.setClipToOutline(true);
        gj gjVar = aoc.a;
        frameLayout.setOutlineProvider(new ync(0, pl.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, sye.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, sye.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        fu fuVar = new fu((byte) 13, context, this);
        this.s = fuVar;
        frameLayout.addView(fuVar, sye.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        o1a o1aVar = new o1a();
        this.c = o1aVar;
        o1aVar.c(0, false, false);
        if (z) {
            x2 = s44Var.t(0.4f);
        } else {
            x2 = s44Var.x(wtb.Bf);
        }
        o1aVar.a(x2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(o1aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final g44 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g44 g44Var = this.b;
                switch (b) {
                    case 0:
                        f44 f44Var = g44Var.r;
                        e44 e44Var2 = g44Var.d;
                        if (g44Var.c.k == 1) {
                            e44Var2.setText("");
                            g44Var.b(null, false);
                            if (f44Var != null) {
                                f44Var.N1();
                                f44Var.P1(null);
                                f44Var.Q1(true, true);
                            }
                            g44Var.f(false);
                            e44Var2.clearAnimation();
                            e44Var2.animate().translationX(0.0f).setInterpolator(k63.h).start();
                            g44Var.c(false);
                            return;
                        }
                        return;
                    default:
                        e44 e44Var3 = g44Var.d;
                        e44Var3.setText("");
                        g44Var.b(null, false);
                        f44 f44Var2 = g44Var.r;
                        if (f44Var2 != null) {
                            f44Var2.N1();
                            f44Var2.P1(null);
                            f44Var2.Q1(true, true);
                        }
                        g44Var.f(false);
                        e44Var3.clearAnimation();
                        e44Var3.animate().translationX(0.0f).setInterpolator(k63.h).start();
                        g44Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, sye.e(36, 36, 51));
        e44 e44Var2 = new e44(this, context, i);
        this.d = e44Var2;
        e44Var2.setTextSize(1, 16.0f);
        if (z) {
            x3 = s44Var.t(0.45f);
        } else {
            x3 = s44Var.x(wtb.Bf);
        }
        e44Var2.setHintTextColor(x3);
        if (z) {
            x4 = s44Var.t(0.8f);
        } else {
            x4 = s44Var.x(wtb.G6);
        }
        e44Var2.setTextColor(x4);
        e44Var2.setBackgroundDrawable(null);
        e44Var2.setPadding(0, 0, 0, 0);
        e44Var2.setMaxLines(1);
        e44Var2.setLines(1);
        e44Var2.setSingleLine(true);
        e44Var2.setImeOptions(268435459);
        e44Var2.setHint(qf6.M0(2131745549, null));
        uub.l(e44Var2, 30, wtb.Di, stbVar);
        e44Var2.setCursorSize(pl.M(20.0f));
        e44Var2.setCursorWidth(1.5f);
        e44Var2.setTranslationY(pl.M(-2.0f));
        fuVar.addView(e44Var2, sye.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        e44Var2.addTextChangedListener(new b7(this, (byte) 21));
        if (s44Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = a10.e(context, 2131231233);
            qub p = uub.p(wtb.zf, wtb.Af);
            e44Var = e44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            uub.k(this, e, p.a, p.b, 4, 0.0f, stbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            fuVar.addView(view3, sye.e(18, -1, 3));
        } else {
            e44Var = e44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i5 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i5, stbVar), 1, pl.M(15.0f));
        qub M2 = uub.M(i5);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M2, stbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final g44 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                g44 g44Var = this.b;
                switch (b) {
                    case 0:
                        f44 f44Var = g44Var.r;
                        e44 e44Var22 = g44Var.d;
                        if (g44Var.c.k == 1) {
                            e44Var22.setText("");
                            g44Var.b(null, false);
                            if (f44Var != null) {
                                f44Var.N1();
                                f44Var.P1(null);
                                f44Var.Q1(true, true);
                            }
                            g44Var.f(false);
                            e44Var22.clearAnimation();
                            e44Var22.animate().translationX(0.0f).setInterpolator(k63.h).start();
                            g44Var.c(false);
                            return;
                        }
                        return;
                    default:
                        e44 e44Var3 = g44Var.d;
                        e44Var3.setText("");
                        g44Var.b(null, false);
                        f44 f44Var2 = g44Var.r;
                        if (f44Var2 != null) {
                            f44Var2.N1();
                            f44Var2.P1(null);
                            f44Var2.Q1(true, true);
                        }
                        g44Var.f(false);
                        e44Var3.clearAnimation();
                        e44Var3.animate().translationX(0.0f).setInterpolator(k63.h).start();
                        g44Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, sye.e(36, 36, 53));
        if (i == 1 && (!s44Var.d2 || !ygc.h(ygc.t0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        f44 f44Var = new f44(this, context, i3, s44Var.a2, i);
        this.r = f44Var;
        f44Var.E3 = z;
        TextPaint paint = e44Var.getPaint();
        f44Var.setDontOccupyWidth(pl.M(f) + ((int) paint.measureText(((Object) e44Var.getHint()) + "")));
        if (s44Var.v0) {
            uub.i(f44Var, uub.p(wtb.zf, wtb.Af), stbVar);
        }
        f44Var.setOnScrollIntoOccupiedWidth(new qic(this) {
            public final g44 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                g44 g44Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        g44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        g44Var.c(z2);
                        g44Var.g(false);
                        return;
                    default:
                        k8b k8bVar = (k8b) obj;
                        s44 s44Var2 = g44Var.H;
                        f44 f44Var2 = g44Var.r;
                        if (k8bVar == null) {
                            g44Var.c(false);
                            f44Var2.P1(null);
                            s44Var2.p0.d.setText("");
                            s44Var2.j0.g1(0, 0);
                            return;
                        } else if (f44Var2.getSelectedCategory() == k8bVar) {
                            g44Var.b(null, false);
                            f44Var2.P1(null);
                            return;
                        } else {
                            g44Var.b(k8bVar.a, false);
                            f44Var2.P1(k8bVar);
                            return;
                        }
                }
            }
        });
        f44Var.setOnTouchListener(new o34(this, (byte) 1));
        f44Var.setOnCategoryClick(new qic(this) {
            public final g44 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                g44 g44Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        g44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        g44Var.c(z2);
                        g44Var.g(false);
                        return;
                    default:
                        k8b k8bVar = (k8b) obj;
                        s44 s44Var2 = g44Var.H;
                        f44 f44Var2 = g44Var.r;
                        if (k8bVar == null) {
                            g44Var.c(false);
                            f44Var2.P1(null);
                            s44Var2.p0.d.setText("");
                            s44Var2.j0.g1(0, 0);
                            return;
                        } else if (f44Var2.getSelectedCategory() == k8bVar) {
                            g44Var.b(null, false);
                            f44Var2.P1(null);
                            return;
                        } else {
                            g44Var.b(k8bVar.a, false);
                            f44Var2.P1(k8bVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(f44Var, sye.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        int i2;
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            view.setVisibility(i2);
        }
    }

    public final void a() {
        pl.v1(this.d);
    }

    public final void b(String str, boolean z) {
        s44 s44Var = this.H;
        byte b = this.b;
        if (b == 0) {
            n44 n44Var = s44Var.A0;
            m44 m44Var = n44Var.P;
            s44 s44Var2 = n44Var.R;
            e24 e24Var = s44Var2.H0;
            a24 a24Var = s44Var2.E0;
            if (n44Var.M != 0) {
                ConnectionsManager.getInstance(s44Var2.d1).cancelRequest(n44Var.M, true);
                n44Var.M = 0;
            }
            if (TextUtils.isEmpty(str)) {
                n44Var.O = null;
                n44Var.F.clear();
                n44Var.I.clear();
                n44Var.L = new ArrayList();
                sc9 adapter = a24Var.getAdapter();
                k44 k44Var = s44Var2.z0;
                if (adapter != k44Var) {
                    a24Var.setAdapter(k44Var);
                }
                n44Var.d = 0L;
                s44Var2.a.a(false, true);
                n44Var.f();
                e24Var.d(false);
            } else {
                n44Var.O = str.toLowerCase();
                e24Var.d(true);
            }
            pl.r(m44Var);
            pl.f3(m44Var, 300L);
        } else if (b == 1) {
            s44Var.T.E(str, z);
        } else if (b == 2) {
            s44Var.k0.G(str, z);
        }
    }

    public final void c(boolean z) {
        float f;
        if (z == this.y) {
            return;
        }
        this.y = z;
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.x;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new ht1(this, (byte) 28));
        this.E.setDuration(120L);
        this.E.setInterpolator(k63.h);
        this.E.start();
    }

    public final void d(boolean z) {
        this.G = z;
        if (z) {
            this.c.b(2);
        } else {
            g(true);
        }
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z) {
        yx3 yx3Var = this.F;
        if (z) {
            if (yx3Var == null) {
                yx3 yx3Var2 = new yx3(this, (byte) 9);
                this.F = yx3Var2;
                pl.f3(yx3Var2, 340L);
                return;
            }
            return;
        }
        if (yx3Var != null) {
            pl.r(yx3Var);
            this.F = null;
        }
        pl.R3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.G;
        e44 e44Var = this.d;
        f44 f44Var = this.r;
        if (z2 && ((e44Var.length() != 0 || (f44Var != null && f44Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (e44Var.length() <= 0 && (f44Var == null || f44Var.w3 <= 0.5f || (!f44Var.r3 && f44Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.G = false;
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.x(wtb.Di));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G(float f, int i) {
    }
}
