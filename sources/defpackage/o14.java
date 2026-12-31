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
public final class o14 extends FrameLayout implements tue, ka4 {
    public ValueAnimator H;
    public xx3 I;
    public boolean J;
    public final w34 K;
    public final byte L;
    public final w34 M;
    public final zn0 a;
    public final byte b;
    public final e0a c;
    public final k34 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final l34 r;
    public final o2a s;
    public final View w;
    public float x;
    public boolean y;

    public o14(w34 w34Var, Context context, int i) {
        super(context);
        int x;
        int x2;
        int x3;
        int x4;
        k34 k34Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.K = w34Var;
        this.a = new zn0(0, this, t43.g, 200L, false);
        this.y = false;
        awe aweVar = bwe.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = ave.wf;
        wue wueVar = w34Var.d2;
        boolean z = w34Var.l2;
        bwe.h(i4, wueVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, pm.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (w34Var.y0) {
            bwe.h(ave.tf, wueVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, w34Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = pm.M(18.0f);
        if (z) {
            x = w34Var.t(0.06f);
        } else {
            x = w34Var.x(ave.uf);
        }
        frameLayout.setBackground(ave.Z(M, x));
        frameLayout.setClipToOutline(true);
        jk jkVar = yqf.a;
        frameLayout.setOutlineProvider(new wqf(0, pm.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, g2i.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, g2i.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        o2a o2aVar = new o2a((byte) 15, context, this);
        this.s = o2aVar;
        frameLayout.addView(o2aVar, g2i.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        e0a e0aVar = new e0a();
        this.c = e0aVar;
        e0aVar.c(0, false, false);
        if (z) {
            x2 = w34Var.t(0.4f);
        } else {
            x2 = w34Var.x(ave.vf);
        }
        e0aVar.a(x2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(e0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final o14 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                o14 o14Var = this.b;
                switch (b) {
                    case 0:
                        l34 l34Var = o14Var.r;
                        k34 k34Var2 = o14Var.d;
                        if (o14Var.c.k == 1) {
                            k34Var2.setText("");
                            o14Var.b(null, false);
                            if (l34Var != null) {
                                l34Var.P1();
                                l34Var.R1(null);
                                l34Var.S1(true, true);
                            }
                            o14Var.f(false);
                            k34Var2.clearAnimation();
                            k34Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            o14Var.c(false);
                            return;
                        }
                        return;
                    default:
                        k34 k34Var3 = o14Var.d;
                        k34Var3.setText("");
                        o14Var.b(null, false);
                        l34 l34Var2 = o14Var.r;
                        if (l34Var2 != null) {
                            l34Var2.P1();
                            l34Var2.R1(null);
                            l34Var2.S1(true, true);
                        }
                        o14Var.f(false);
                        k34Var3.clearAnimation();
                        k34Var3.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        o14Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, g2i.e(36, 36, 51));
        k34 k34Var2 = new k34(this, context, i);
        this.d = k34Var2;
        k34Var2.setTextSize(1, 16.0f);
        if (z) {
            x3 = w34Var.t(0.45f);
        } else {
            x3 = w34Var.x(ave.vf);
        }
        k34Var2.setHintTextColor(x3);
        if (z) {
            x4 = w34Var.t(0.8f);
        } else {
            x4 = w34Var.x(ave.A6);
        }
        k34Var2.setTextColor(x4);
        k34Var2.setBackgroundDrawable(null);
        k34Var2.setPadding(0, 0, 0, 0);
        k34Var2.setMaxLines(1);
        k34Var2.setLines(1);
        k34Var2.setSingleLine(true);
        k34Var2.setImeOptions(268435459);
        k34Var2.setHint(rf6.M0(2131745365, null));
        bwe.l(k34Var2, 30, ave.vi, wueVar);
        k34Var2.setCursorSize(pm.M(20.0f));
        k34Var2.setCursorWidth(1.5f);
        k34Var2.setTranslationY(pm.M(-2.0f));
        o2aVar.addView(k34Var2, g2i.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        k34Var2.addTextChangedListener(new u(this, (byte) 26));
        if (w34Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = c50.e(context, 2131231236);
            xve p = bwe.p(ave.tf, ave.uf);
            k34Var = k34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            bwe.k(this, e, p.a, p.b, 4, 0.0f, wueVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            o2aVar.addView(view3, g2i.e(18, -1, 3));
        } else {
            k34Var = k34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i5 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i5, wueVar), 1, pm.M(15.0f));
        xve M2 = bwe.M(i5);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M2, wueVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o14 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                o14 o14Var = this.b;
                switch (b) {
                    case 0:
                        l34 l34Var = o14Var.r;
                        k34 k34Var22 = o14Var.d;
                        if (o14Var.c.k == 1) {
                            k34Var22.setText("");
                            o14Var.b(null, false);
                            if (l34Var != null) {
                                l34Var.P1();
                                l34Var.R1(null);
                                l34Var.S1(true, true);
                            }
                            o14Var.f(false);
                            k34Var22.clearAnimation();
                            k34Var22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            o14Var.c(false);
                            return;
                        }
                        return;
                    default:
                        k34 k34Var3 = o14Var.d;
                        k34Var3.setText("");
                        o14Var.b(null, false);
                        l34 l34Var2 = o14Var.r;
                        if (l34Var2 != null) {
                            l34Var2.P1();
                            l34Var2.R1(null);
                            l34Var2.S1(true, true);
                        }
                        o14Var.f(false);
                        k34Var3.clearAnimation();
                        k34Var3.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        o14Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, g2i.e(36, 36, 53));
        if (i == 1 && (!w34Var.g2 || !zhf.h(zhf.w0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        l34 l34Var = new l34(this, context, i3, w34Var.d2, i);
        this.r = l34Var;
        l34Var.H3 = z;
        TextPaint paint = k34Var.getPaint();
        l34Var.setDontOccupyWidth(pm.M(f) + ((int) paint.measureText(((Object) k34Var.getHint()) + "")));
        if (w34Var.y0) {
            bwe.i(l34Var, bwe.p(ave.tf, ave.uf), wueVar);
        }
        l34Var.setOnScrollIntoOccupiedWidth(new yjf(this) {
            public final o14 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                o14 o14Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        o14Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        o14Var.c(z2);
                        o14Var.g(false);
                        return;
                    default:
                        j5b j5bVar = (j5b) obj;
                        w34 w34Var2 = o14Var.K;
                        l34 l34Var2 = o14Var.r;
                        if (j5bVar == null) {
                            o14Var.c(false);
                            l34Var2.R1(null);
                            w34Var2.s0.d.setText("");
                            w34Var2.m0.g1(0, 0);
                            return;
                        } else if (l34Var2.getSelectedCategory() == j5bVar) {
                            o14Var.b(null, false);
                            l34Var2.R1(null);
                            return;
                        } else {
                            o14Var.b(j5bVar.a, false);
                            l34Var2.R1(j5bVar);
                            return;
                        }
                }
            }
        });
        l34Var.setOnTouchListener(new w24(this, (byte) 1));
        l34Var.setOnCategoryClick(new yjf(this) {
            public final o14 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                o14 o14Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        o14Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        o14Var.c(z2);
                        o14Var.g(false);
                        return;
                    default:
                        j5b j5bVar = (j5b) obj;
                        w34 w34Var2 = o14Var.K;
                        l34 l34Var2 = o14Var.r;
                        if (j5bVar == null) {
                            o14Var.c(false);
                            l34Var2.R1(null);
                            w34Var2.s0.d.setText("");
                            w34Var2.m0.g1(0, 0);
                            return;
                        } else if (l34Var2.getSelectedCategory() == j5bVar) {
                            o14Var.b(null, false);
                            l34Var2.R1(null);
                            return;
                        } else {
                            o14Var.b(j5bVar.a, false);
                            l34Var2.R1(j5bVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(l34Var, g2i.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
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
        pm.x1(this.d);
    }

    public final void b(String str, boolean z) {
        w34 w34Var = this.K;
        byte b = this.b;
        if (b == 0) {
            s34 s34Var = w34Var.D0;
            r34 r34Var = s34Var.S;
            w34 w34Var2 = s34Var.U;
            o14 o14Var = w34Var2.K0;
            q14 q14Var = w34Var2.H0;
            if (s34Var.P != 0) {
                ConnectionsManager.getInstance(w34Var2.g1).cancelRequest(s34Var.P, true);
                s34Var.P = 0;
            }
            if (TextUtils.isEmpty(str)) {
                s34Var.R = null;
                s34Var.I.clear();
                s34Var.L.clear();
                s34Var.O = new ArrayList();
                vb9 adapter = q14Var.getAdapter();
                p34 p34Var = w34Var2.C0;
                if (adapter != p34Var) {
                    q14Var.setAdapter(p34Var);
                }
                s34Var.d = 0L;
                w34Var2.a.a(false, true);
                s34Var.f();
                o14Var.d(false);
            } else {
                s34Var.R = str.toLowerCase();
                o14Var.d(true);
            }
            pm.r(r34Var);
            pm.i3(r34Var, 300L);
        } else if (b == 1) {
            w34Var.W.E(str, z);
        } else if (b == 2) {
            w34Var.n0.G(str, z);
        }
    }

    public final void c(boolean z) {
        float f;
        if (z == this.y) {
            return;
        }
        this.y = z;
        ValueAnimator valueAnimator = this.H;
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
        this.H = ofFloat;
        ofFloat.addUpdateListener(new ls1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(t43.h);
        this.H.start();
    }

    public final void d(boolean z) {
        this.J = z;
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
        xx3 xx3Var = this.I;
        if (z) {
            if (xx3Var == null) {
                xx3 xx3Var2 = new xx3(this, (byte) 10);
                this.I = xx3Var2;
                pm.i3(xx3Var2, 340L);
                return;
            }
            return;
        }
        if (xx3Var != null) {
            pm.r(xx3Var);
            this.I = null;
        }
        pm.U3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.J;
        k34 k34Var = this.d;
        l34 l34Var = this.r;
        if (z2 && ((k34Var.length() != 0 || (l34Var != null && l34Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (k34Var.length() <= 0 && (l34Var == null || l34Var.z3 <= 0.5f || (!l34Var.u3 && l34Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.J = false;
    }

    @Override
    public final void setTranslationY(float f) {
        byte b = this.L;
        w34 w34Var = this.M;
        switch (b) {
            case 0:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    w34Var.N.invalidate();
                    return;
                }
                return;
            case 1:
                if (getTranslationY() != f) {
                    super.setTranslationY(f);
                    w34Var.k0.invalidate();
                    return;
                }
                return;
            default:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    w34Var.B0.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(ave.vi));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G0(float f, int i) {
    }

    public o14(w34 w34Var, Context context, byte b) {
        this(w34Var, context, 1);
        this.L = b;
        switch (b) {
            case 1:
                this.M = w34Var;
                this(w34Var, context, 2);
                return;
            case 2:
                this.M = w34Var;
                this(w34Var, context, 0);
                return;
            default:
                this.M = w34Var;
                return;
        }
    }
}
