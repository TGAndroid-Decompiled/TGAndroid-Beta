package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class su6 extends FrameLayout {
    public static final int J = 0;
    public final PointF H;
    public int I;
    public final ei3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final tnc f;
    public final wy4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public su6(Context context, ViewGroup viewGroup, View view, String str, final ei3 ei3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = ei3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new pu6(this));
        addView(view2, mgf.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, mgf.c(-1.0f, -1));
        tnc tncVar = new tnc(getContext());
        this.f = tncVar;
        tncVar.setTransformType(1);
        tncVar.setDrawBackground(false);
        wy4 wy4Var = new wy4(null, context, false);
        this.h = wy4Var;
        wy4Var.addView(tncVar, mgf.e(56, 56, 17));
        wy4Var.a(tncVar);
        wy4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ei3 ei3Var2 = ei3Var;
                su6 su6Var = this;
                switch (b) {
                    case 0:
                        ei3Var2.M0(su6Var);
                        return;
                    default:
                        ei3Var2.M0(su6Var);
                        return;
                }
            }
        });
        wy4Var.setContentDescription(xo6.M0(2131751277, null));
        addView(wy4Var, mgf.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, mgf.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(xo6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView m = j19.m(frameLayout, textView, mgf.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(cn.o());
        m.setSingleLine();
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(m, mgf.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = cn.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(xo6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = cn.M(6.0f);
        int i5 = l8c.Fi;
        textView2.setBackground(l8c.H0(M2, l8c.v0(null, i5, false)));
        textView2.setOnClickListener(new pu6(this, ei3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView m2 = j19.m(frameLayout, textView2, mgf.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(xo6.M0(2131752075, null));
        m2.setSingleLine();
        m2.setTextSize(1, 16.0f);
        m2.setBackground(l8c.H0(cn.M(6.0f), l8c.v0(null, i5, false)));
        m2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ei3 ei3Var2 = ei3Var;
                su6 su6Var = this;
                switch (b) {
                    case 0:
                        ei3Var2.M0(su6Var);
                        return;
                    default:
                        ei3Var2.M0(su6Var);
                        return;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i6, M, i6);
        if (xo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(m2, mgf.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        c6d.b(view, viewGroup, pointF);
        wy4Var.setTranslationX(pointF.x);
        wy4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((dv6) this.a.a).m0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new ru6(this, (byte) 1));
        duration.addUpdateListener(new ou6(this, (byte) 0));
        duration.setInterpolator(m93.f);
        duration.start();
    }

    public final void b() {
        int v0 = l8c.v0(null, l8c.I9, false);
        tnc tncVar = this.f;
        tncVar.setColor(v0);
        tncVar.setBackgroundColor(l8c.v0(null, l8c.J9, false));
        int v02 = l8c.v0(null, l8c.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(l8c.Z(cn.M(12.0f), v02));
        } else if (v02 != this.I) {
            l8c.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(l8c.v0(null, l8c.k5, false));
        this.r.setTextColor(l8c.v0(null, l8c.d5, false));
        int i = l8c.Fi;
        this.s.setTextColor(l8c.v0(null, i, false));
        this.w.setTextColor(l8c.v0(null, i, false));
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
