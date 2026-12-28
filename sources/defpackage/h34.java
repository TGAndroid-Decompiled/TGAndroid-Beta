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
public final class h34 extends FrameLayout implements tie, kc4 {
    public ValueAnimator H;
    public wy3 I;
    public boolean J;
    public final t54 K;
    public final byte L;
    public final t54 M;
    public final fo0 a;
    public final byte b;
    public final h4a c;
    public final g54 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final h54 r;
    public final u6a s;
    public final View w;
    public float x;
    public boolean y;

    public h34(t54 t54Var, Context context, int i) {
        super(context);
        int x;
        int x2;
        int x3;
        int x4;
        g54 g54Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.K = t54Var;
        this.a = new fo0(0, this, h63.g, 200L, false);
        this.y = false;
        bke bkeVar = cke.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = aje.wf;
        wie wieVar = t54Var.d2;
        boolean z = t54Var.l2;
        cke.h(i4, wieVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, nm.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (t54Var.y0) {
            cke.h(aje.tf, wieVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, t54Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = nm.M(18.0f);
        if (z) {
            x = t54Var.t(0.06f);
        } else {
            x = t54Var.x(aje.uf);
        }
        frameLayout.setBackground(aje.Z(M, x));
        frameLayout.setClipToOutline(true);
        hk hkVar = xef.a;
        frameLayout.setOutlineProvider(new vef(0, nm.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, nqh.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, nqh.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        u6a u6aVar = new u6a((byte) 15, context, this);
        this.s = u6aVar;
        frameLayout.addView(u6aVar, nqh.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        h4a h4aVar = new h4a();
        this.c = h4aVar;
        h4aVar.c(0, false, false);
        if (z) {
            x2 = t54Var.t(0.4f);
        } else {
            x2 = t54Var.x(aje.vf);
        }
        h4aVar.a(x2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(h4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final h34 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h34 h34Var = this.b;
                switch (b) {
                    case 0:
                        h54 h54Var = h34Var.r;
                        g54 g54Var2 = h34Var.d;
                        if (h34Var.c.k == 1) {
                            g54Var2.setText("");
                            h34Var.b(null, false);
                            if (h54Var != null) {
                                h54Var.P1();
                                h54Var.R1(null);
                                h54Var.S1(true, true);
                            }
                            h34Var.f(false);
                            g54Var2.clearAnimation();
                            g54Var2.animate().translationX(0.0f).setInterpolator(h63.h).start();
                            h34Var.c(false);
                            return;
                        }
                        return;
                    default:
                        g54 g54Var3 = h34Var.d;
                        g54Var3.setText("");
                        h34Var.b(null, false);
                        h54 h54Var2 = h34Var.r;
                        if (h54Var2 != null) {
                            h54Var2.P1();
                            h54Var2.R1(null);
                            h54Var2.S1(true, true);
                        }
                        h34Var.f(false);
                        g54Var3.clearAnimation();
                        g54Var3.animate().translationX(0.0f).setInterpolator(h63.h).start();
                        h34Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, nqh.e(36, 36, 51));
        g54 g54Var2 = new g54(this, context, i);
        this.d = g54Var2;
        g54Var2.setTextSize(1, 16.0f);
        if (z) {
            x3 = t54Var.t(0.45f);
        } else {
            x3 = t54Var.x(aje.vf);
        }
        g54Var2.setHintTextColor(x3);
        if (z) {
            x4 = t54Var.t(0.8f);
        } else {
            x4 = t54Var.x(aje.A6);
        }
        g54Var2.setTextColor(x4);
        g54Var2.setBackgroundDrawable(null);
        g54Var2.setPadding(0, 0, 0, 0);
        g54Var2.setMaxLines(1);
        g54Var2.setLines(1);
        g54Var2.setSingleLine(true);
        g54Var2.setImeOptions(268435459);
        g54Var2.setHint(ki6.M0(2131745398, null));
        cke.l(g54Var2, 30, aje.vi, wieVar);
        g54Var2.setCursorSize(nm.M(20.0f));
        g54Var2.setCursorWidth(1.5f);
        g54Var2.setTranslationY(nm.M(-2.0f));
        u6aVar.addView(g54Var2, nqh.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        g54Var2.addTextChangedListener(new u(this, (byte) 25));
        if (t54Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = h50.e(context, 2131231236);
            yje p = cke.p(aje.tf, aje.uf);
            g54Var = g54Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            cke.k(this, e, p.a, p.b, 4, 0.0f, wieVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            u6aVar.addView(view3, nqh.e(18, -1, 3));
        } else {
            g54Var = g54Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i5 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i5, wieVar), 1, nm.M(15.0f));
        yje M2 = cke.M(i5);
        imageView2.setBackground(d0);
        cke.j(imageView2, d0, null, M2, wieVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final h34 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                h34 h34Var = this.b;
                switch (b) {
                    case 0:
                        h54 h54Var = h34Var.r;
                        g54 g54Var22 = h34Var.d;
                        if (h34Var.c.k == 1) {
                            g54Var22.setText("");
                            h34Var.b(null, false);
                            if (h54Var != null) {
                                h54Var.P1();
                                h54Var.R1(null);
                                h54Var.S1(true, true);
                            }
                            h34Var.f(false);
                            g54Var22.clearAnimation();
                            g54Var22.animate().translationX(0.0f).setInterpolator(h63.h).start();
                            h34Var.c(false);
                            return;
                        }
                        return;
                    default:
                        g54 g54Var3 = h34Var.d;
                        g54Var3.setText("");
                        h34Var.b(null, false);
                        h54 h54Var2 = h34Var.r;
                        if (h54Var2 != null) {
                            h54Var2.P1();
                            h54Var2.R1(null);
                            h54Var2.S1(true, true);
                        }
                        h34Var.f(false);
                        g54Var3.clearAnimation();
                        g54Var3.animate().translationX(0.0f).setInterpolator(h63.h).start();
                        h34Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, nqh.e(36, 36, 53));
        if (i == 1 && (!t54Var.g2 || !b6f.h(b6f.w0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        h54 h54Var = new h54(this, context, i3, t54Var.d2, i);
        this.r = h54Var;
        h54Var.H3 = z;
        TextPaint paint = g54Var.getPaint();
        h54Var.setDontOccupyWidth(nm.M(f) + ((int) paint.measureText(((Object) g54Var.getHint()) + "")));
        if (t54Var.y0) {
            cke.i(h54Var, cke.p(aje.tf, aje.uf), wieVar);
        }
        h54Var.setOnScrollIntoOccupiedWidth(new d8f(this) {
            public final h34 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                h34 h34Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        h34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        h34Var.c(z2);
                        h34Var.g(false);
                        return;
                    default:
                        qab qabVar = (qab) obj;
                        t54 t54Var2 = h34Var.K;
                        h54 h54Var2 = h34Var.r;
                        if (qabVar == null) {
                            h34Var.c(false);
                            h54Var2.R1(null);
                            t54Var2.s0.d.setText("");
                            t54Var2.m0.g1(0, 0);
                            return;
                        } else if (h54Var2.getSelectedCategory() == qabVar) {
                            h34Var.b(null, false);
                            h54Var2.R1(null);
                            return;
                        } else {
                            h34Var.b(qabVar.a, false);
                            h54Var2.R1(qabVar);
                            return;
                        }
                }
            }
        });
        h54Var.setOnTouchListener(new q44(this, (byte) 1));
        h54Var.setOnCategoryClick(new d8f(this) {
            public final h34 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                h34 h34Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        h34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        h34Var.c(z2);
                        h34Var.g(false);
                        return;
                    default:
                        qab qabVar = (qab) obj;
                        t54 t54Var2 = h34Var.K;
                        h54 h54Var2 = h34Var.r;
                        if (qabVar == null) {
                            h34Var.c(false);
                            h54Var2.R1(null);
                            t54Var2.s0.d.setText("");
                            t54Var2.m0.g1(0, 0);
                            return;
                        } else if (h54Var2.getSelectedCategory() == qabVar) {
                            h34Var.b(null, false);
                            h54Var2.R1(null);
                            return;
                        } else {
                            h34Var.b(qabVar.a, false);
                            h54Var2.R1(qabVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(h54Var, nqh.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
        nm.x1(this.d);
    }

    public final void b(String str, boolean z) {
        t54 t54Var = this.K;
        byte b = this.b;
        if (b == 0) {
            o54 o54Var = t54Var.D0;
            n54 n54Var = o54Var.S;
            t54 t54Var2 = o54Var.U;
            h34 h34Var = t54Var2.K0;
            j34 j34Var = t54Var2.H0;
            if (o54Var.P != 0) {
                ConnectionsManager.getInstance(t54Var2.g1).cancelRequest(o54Var.P, true);
                o54Var.P = 0;
            }
            if (TextUtils.isEmpty(str)) {
                o54Var.R = null;
                o54Var.I.clear();
                o54Var.L.clear();
                o54Var.O = new ArrayList();
                of9 adapter = j34Var.getAdapter();
                l54 l54Var = t54Var2.C0;
                if (adapter != l54Var) {
                    j34Var.setAdapter(l54Var);
                }
                o54Var.d = 0L;
                t54Var2.a.a(false, true);
                o54Var.f();
                h34Var.d(false);
            } else {
                o54Var.R = str.toLowerCase();
                h34Var.d(true);
            }
            nm.r(n54Var);
            nm.i3(n54Var, 300L);
        } else if (b == 1) {
            t54Var.W.E(str, z);
        } else if (b == 2) {
            t54Var.n0.G(str, z);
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
        ofFloat.addUpdateListener(new ht1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(h63.h);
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
        wy3 wy3Var = this.I;
        if (z) {
            if (wy3Var == null) {
                wy3 wy3Var2 = new wy3(this, (byte) 13);
                this.I = wy3Var2;
                nm.i3(wy3Var2, 340L);
                return;
            }
            return;
        }
        if (wy3Var != null) {
            nm.r(wy3Var);
            this.I = null;
        }
        nm.U3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.J;
        g54 g54Var = this.d;
        h54 h54Var = this.r;
        if (z2 && ((g54Var.length() != 0 || (h54Var != null && h54Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (g54Var.length() <= 0 && (h54Var == null || h54Var.z3 <= 0.5f || (!h54Var.u3 && h54Var.getSelectedCategory() == null))) {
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
        t54 t54Var = this.M;
        switch (b) {
            case 0:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    t54Var.N.invalidate();
                    return;
                }
                return;
            case 1:
                if (getTranslationY() != f) {
                    super.setTranslationY(f);
                    t54Var.k0.invalidate();
                    return;
                }
                return;
            default:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    t54Var.B0.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(aje.vi));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void a0(float f, int i) {
    }

    public h34(t54 t54Var, Context context, byte b) {
        this(t54Var, context, 1);
        this.L = b;
        switch (b) {
            case 1:
                this.M = t54Var;
                this(t54Var, context, 2);
                return;
            case 2:
                this.M = t54Var;
                this(t54Var, context, 0);
                return;
            default:
                this.M = t54Var;
                return;
        }
    }
}
