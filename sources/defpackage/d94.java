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
public abstract class d94 extends FrameLayout implements e8c, hg4 {
    public ValueAnimator H;
    public j24 I;
    public boolean J;
    public final p94 K;
    public final fp0 a;
    public final byte b;
    public final jea c;
    public final b94 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final c94 r;
    public final wga s;
    public final View w;
    public float x;
    public boolean y;

    public d94(p94 p94Var, Context context, int i) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        b94 b94Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.K = p94Var;
        this.a = new fp0(0, this, m93.g, 200L, false);
        this.y = false;
        m9c m9cVar = n9c.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = l8c.wf;
        h8c h8cVar = p94Var.d2;
        boolean z = p94Var.l2;
        n9c.h(i4, h8cVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, cn.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (p94Var.y0) {
            n9c.h(l8c.tf, h8cVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, p94Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = cn.M(18.0f);
        if (z) {
            y = p94Var.t(0.06f);
        } else {
            y = p94Var.y(l8c.uf);
        }
        frameLayout.setBackground(l8c.Z(M, y));
        frameLayout.setClipToOutline(true);
        tk tkVar = d5d.a;
        frameLayout.setOutlineProvider(new b5d(0, cn.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, mgf.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, mgf.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        wga wgaVar = new wga((byte) 14, context, this);
        this.s = wgaVar;
        frameLayout.addView(wgaVar, mgf.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        jea jeaVar = new jea();
        this.c = jeaVar;
        jeaVar.c(0, false, false);
        if (z) {
            y2 = p94Var.t(0.4f);
        } else {
            y2 = p94Var.y(l8c.vf);
        }
        jeaVar.a(y2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(jeaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final d94 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                d94 d94Var = this.b;
                switch (b) {
                    case 0:
                        c94 c94Var = d94Var.r;
                        b94 b94Var2 = d94Var.d;
                        if (d94Var.c.k == 1) {
                            b94Var2.setText("");
                            d94Var.b(null, false);
                            if (c94Var != null) {
                                c94Var.O1();
                                c94Var.Q1(null);
                                c94Var.R1(true, true);
                            }
                            d94Var.f(false);
                            b94Var2.clearAnimation();
                            b94Var2.animate().translationX(0.0f).setInterpolator(m93.h).start();
                            d94Var.c(false);
                            return;
                        }
                        return;
                    default:
                        b94 b94Var3 = d94Var.d;
                        b94Var3.setText("");
                        d94Var.b(null, false);
                        c94 c94Var2 = d94Var.r;
                        if (c94Var2 != null) {
                            c94Var2.O1();
                            c94Var2.Q1(null);
                            c94Var2.R1(true, true);
                        }
                        d94Var.f(false);
                        b94Var3.clearAnimation();
                        b94Var3.animate().translationX(0.0f).setInterpolator(m93.h).start();
                        d94Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, mgf.e(36, 36, 51));
        b94 b94Var2 = new b94(this, context, i);
        this.d = b94Var2;
        b94Var2.setTextSize(1, 16.0f);
        if (z) {
            y3 = p94Var.t(0.45f);
        } else {
            y3 = p94Var.y(l8c.vf);
        }
        b94Var2.setHintTextColor(y3);
        if (z) {
            y4 = p94Var.t(0.8f);
        } else {
            y4 = p94Var.y(l8c.A6);
        }
        b94Var2.setTextColor(y4);
        b94Var2.setBackgroundDrawable(null);
        b94Var2.setPadding(0, 0, 0, 0);
        b94Var2.setMaxLines(1);
        b94Var2.setLines(1);
        b94Var2.setSingleLine(true);
        b94Var2.setImeOptions(268435459);
        b94Var2.setHint(xo6.M0(2131745395, null));
        n9c.l(b94Var2, 30, l8c.vi, h8cVar);
        b94Var2.setCursorSize(cn.M(20.0f));
        b94Var2.setCursorWidth(1.5f);
        b94Var2.setTranslationY(cn.M(-2.0f));
        wgaVar.addView(b94Var2, mgf.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        b94Var2.addTextChangedListener(new d7(this, (byte) 21));
        if (p94Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = y50.e(context, 2131231236);
            j9c p = n9c.p(l8c.tf, l8c.uf);
            b94Var = b94Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            n9c.k(this, e, p.a, p.b, 4, 0.0f, h8cVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            wgaVar.addView(view3, mgf.e(18, -1, 3));
        } else {
            b94Var = b94Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i5 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i5, h8cVar), 1, cn.M(15.0f));
        j9c M2 = n9c.M(i5);
        imageView2.setBackground(d0);
        n9c.j(imageView2, d0, null, M2, h8cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final d94 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                d94 d94Var = this.b;
                switch (b) {
                    case 0:
                        c94 c94Var = d94Var.r;
                        b94 b94Var22 = d94Var.d;
                        if (d94Var.c.k == 1) {
                            b94Var22.setText("");
                            d94Var.b(null, false);
                            if (c94Var != null) {
                                c94Var.O1();
                                c94Var.Q1(null);
                                c94Var.R1(true, true);
                            }
                            d94Var.f(false);
                            b94Var22.clearAnimation();
                            b94Var22.animate().translationX(0.0f).setInterpolator(m93.h).start();
                            d94Var.c(false);
                            return;
                        }
                        return;
                    default:
                        b94 b94Var3 = d94Var.d;
                        b94Var3.setText("");
                        d94Var.b(null, false);
                        c94 c94Var2 = d94Var.r;
                        if (c94Var2 != null) {
                            c94Var2.O1();
                            c94Var2.Q1(null);
                            c94Var2.R1(true, true);
                        }
                        d94Var.f(false);
                        b94Var3.clearAnimation();
                        b94Var3.animate().translationX(0.0f).setInterpolator(m93.h).start();
                        d94Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, mgf.e(36, 36, 53));
        if (i == 1 && (!p94Var.g2 || !hwc.h(hwc.w0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        c94 c94Var = new c94(this, context, i3, p94Var.d2, i);
        this.r = c94Var;
        c94Var.H3 = z;
        TextPaint paint = b94Var.getPaint();
        c94Var.setDontOccupyWidth(cn.M(f) + ((int) paint.measureText(((Object) b94Var.getHint()) + "")));
        if (p94Var.y0) {
            n9c.i(c94Var, n9c.p(l8c.tf, l8c.uf), h8cVar);
        }
        c94Var.setOnScrollIntoOccupiedWidth(new kyc(this) {
            public final d94 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                d94 d94Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        d94Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        d94Var.c(z2);
                        d94Var.g(false);
                        return;
                    default:
                        fmb fmbVar = (fmb) obj;
                        p94 p94Var2 = d94Var.K;
                        c94 c94Var2 = d94Var.r;
                        if (fmbVar == null) {
                            d94Var.c(false);
                            c94Var2.Q1(null);
                            p94Var2.s0.d.setText("");
                            p94Var2.m0.g1(0, 0);
                            return;
                        } else if (c94Var2.getSelectedCategory() == fmbVar) {
                            d94Var.b(null, false);
                            c94Var2.Q1(null);
                            return;
                        } else {
                            d94Var.b(fmbVar.a, false);
                            c94Var2.Q1(fmbVar);
                            return;
                        }
                }
            }
        });
        c94Var.setOnTouchListener(new l84(this, (byte) 1));
        c94Var.setOnCategoryClick(new kyc(this) {
            public final d94 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                d94 d94Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        d94Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        d94Var.c(z2);
                        d94Var.g(false);
                        return;
                    default:
                        fmb fmbVar = (fmb) obj;
                        p94 p94Var2 = d94Var.K;
                        c94 c94Var2 = d94Var.r;
                        if (fmbVar == null) {
                            d94Var.c(false);
                            c94Var2.Q1(null);
                            p94Var2.s0.d.setText("");
                            p94Var2.m0.g1(0, 0);
                            return;
                        } else if (c94Var2.getSelectedCategory() == fmbVar) {
                            d94Var.b(null, false);
                            c94Var2.Q1(null);
                            return;
                        } else {
                            d94Var.b(fmbVar.a, false);
                            c94Var2.Q1(fmbVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(c94Var, mgf.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        cn.x1(this.d);
    }

    public final void b(String str, boolean z) {
        p94 p94Var = this.K;
        byte b = this.b;
        if (b == 0) {
            k94 k94Var = p94Var.D0;
            j94 j94Var = k94Var.S;
            p94 p94Var2 = k94Var.U;
            c74 c74Var = p94Var2.K0;
            z64 z64Var = p94Var2.H0;
            if (k94Var.P != 0) {
                ConnectionsManager.getInstance(p94Var2.g1).cancelRequest(k94Var.P, true);
                k94Var.P = 0;
            }
            if (TextUtils.isEmpty(str)) {
                k94Var.R = null;
                k94Var.I.clear();
                k94Var.L.clear();
                k94Var.O = new ArrayList();
                zo9 adapter = z64Var.getAdapter();
                h94 h94Var = p94Var2.C0;
                if (adapter != h94Var) {
                    z64Var.setAdapter(h94Var);
                }
                k94Var.d = 0L;
                p94Var2.a.a(false, true);
                k94Var.f();
                c74Var.d(false);
            } else {
                k94Var.R = str.toLowerCase();
                c74Var.d(true);
            }
            cn.r(j94Var);
            cn.h3(j94Var, 300L);
        } else if (b == 1) {
            p94Var.W.E(str, z);
        } else if (b == 2) {
            p94Var.n0.G(str, z);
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
        ofFloat.addUpdateListener(new cv1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(m93.h);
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
        j24 j24Var = this.I;
        if (z) {
            if (j24Var == null) {
                j24 j24Var2 = new j24(this, (byte) 12);
                this.I = j24Var2;
                cn.h3(j24Var2, 340L);
                return;
            }
            return;
        }
        if (j24Var != null) {
            cn.r(j24Var);
            this.I = null;
        }
        cn.T3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.J;
        b94 b94Var = this.d;
        c94 c94Var = this.r;
        if (z2 && ((b94Var.length() != 0 || (c94Var != null && c94Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (b94Var.length() <= 0 && (c94Var == null || c94Var.z3 <= 0.5f || (!c94Var.u3 && c94Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.J = false;
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.y(l8c.vi));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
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

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
