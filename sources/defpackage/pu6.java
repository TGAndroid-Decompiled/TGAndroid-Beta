package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class pu6 extends FrameLayout {
    public static final int J = 0;
    public final PointF H;
    public int I;
    public final ci3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final lmc f;
    public final uy4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public pu6(Context context, ViewGroup viewGroup, View view, String str, final ci3 ci3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = ci3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new mu6(this));
        addView(view2, eff.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, eff.c(-1.0f, -1));
        lmc lmcVar = new lmc(getContext());
        this.f = lmcVar;
        lmcVar.setTransformType(1);
        lmcVar.setDrawBackground(false);
        uy4 uy4Var = new uy4(null, context, false);
        this.h = uy4Var;
        uy4Var.addView(lmcVar, eff.e(56, 56, 17));
        uy4Var.a(lmcVar);
        uy4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ci3 ci3Var2 = ci3Var;
                pu6 pu6Var = this;
                switch (b) {
                    case 0:
                        ci3Var2.M0(pu6Var);
                        return;
                    default:
                        ci3Var2.M0(pu6Var);
                        return;
                }
            }
        });
        uy4Var.setContentDescription(uo6.M0(2131751277, null));
        addView(uy4Var, eff.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, eff.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(uo6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView m = k09.m(frameLayout, textView, eff.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(cn.o());
        m.setSingleLine();
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(m, eff.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = cn.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(uo6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = cn.M(6.0f);
        int i5 = d7c.Fi;
        textView2.setBackground(d7c.H0(M2, d7c.v0(null, i5, false)));
        textView2.setOnClickListener(new mu6(this, ci3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView m2 = k09.m(frameLayout, textView2, eff.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(uo6.M0(2131752075, null));
        m2.setSingleLine();
        m2.setTextSize(1, 16.0f);
        m2.setBackground(d7c.H0(cn.M(6.0f), d7c.v0(null, i5, false)));
        m2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ci3 ci3Var2 = ci3Var;
                pu6 pu6Var = this;
                switch (b) {
                    case 0:
                        ci3Var2.M0(pu6Var);
                        return;
                    default:
                        ci3Var2.M0(pu6Var);
                        return;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i6, M, i6);
        if (uo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(m2, eff.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        r4d.b(view, viewGroup, pointF);
        uy4Var.setTranslationX(pointF.x);
        uy4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((av6) this.a.a).m0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new ou6(this, (byte) 1));
        duration.addUpdateListener(new lu6(this, (byte) 0));
        duration.setInterpolator(k93.f);
        duration.start();
    }

    public final void b() {
        int v0 = d7c.v0(null, d7c.I9, false);
        lmc lmcVar = this.f;
        lmcVar.setColor(v0);
        lmcVar.setBackgroundColor(d7c.v0(null, d7c.J9, false));
        int v02 = d7c.v0(null, d7c.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(d7c.Z(cn.M(12.0f), v02));
        } else if (v02 != this.I) {
            d7c.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(d7c.v0(null, d7c.k5, false));
        this.r.setTextColor(d7c.v0(null, d7c.d5, false));
        int i = d7c.Fi;
        this.s.setTextColor(d7c.v0(null, i, false));
        this.w.setTextColor(d7c.v0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - cn.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
