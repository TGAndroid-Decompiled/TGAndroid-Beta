package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class bn6 extends FrameLayout {
    public static final int G = 0;
    public final PointF E;
    public int F;
    public final w64 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final cbc f;
    public final gt4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public bn6(Context context, ViewGroup viewGroup, View view, String str, final w64 w64Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = w64Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new ym6(this));
        addView(view2, b1f.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, b1f.c(-1.0f, -1));
        cbc cbcVar = new cbc(getContext());
        this.f = cbcVar;
        cbcVar.setTransformType(1);
        cbcVar.setDrawBackground(false);
        gt4 gt4Var = new gt4(null, context, false);
        this.h = gt4Var;
        gt4Var.addView(cbcVar, b1f.e(56, 56, 17));
        gt4Var.a(cbcVar);
        gt4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                w64 w64Var2 = w64Var;
                bn6 bn6Var = this;
                switch (b) {
                    case 0:
                        w64Var2.S(bn6Var);
                        return;
                    default:
                        w64Var2.S(bn6Var);
                        return;
                }
            }
        });
        gt4Var.setContentDescription(jh6.M0(2131751313, null));
        addView(gt4Var, b1f.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, b1f.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(jh6.M0(2131751775, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView l = zr8.l(frameLayout, textView, b1f.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(am.o());
        l.setSingleLine();
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(l, b1f.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = am.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(jh6.M0(2131751294, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = am.M(6.0f);
        int i5 = jwb.Li;
        textView2.setBackground(jwb.I0(M2, jwb.x0(null, i5, false)));
        textView2.setOnClickListener(new ym6(this, w64Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView l2 = zr8.l(frameLayout, textView2, b1f.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(jh6.M0(2131752111, null));
        l2.setSingleLine();
        l2.setTextSize(1, 16.0f);
        l2.setBackground(jwb.I0(am.M(6.0f), jwb.x0(null, i5, false)));
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                w64 w64Var2 = w64Var;
                bn6 bn6Var = this;
                switch (b) {
                    case 0:
                        w64Var2.S(bn6Var);
                        return;
                    default:
                        w64Var2.S(bn6Var);
                        return;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i6, M, i6);
        if (jh6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(l2, b1f.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        frc.b(view, viewGroup, pointF);
        gt4Var.setTranslationX(pointF.x);
        gt4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((mn6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new an6(this, (byte) 1));
        duration.addUpdateListener(new xm6(this, (byte) 0));
        duration.setInterpolator(r63.f);
        duration.start();
    }

    public final void b() {
        int x0 = jwb.x0(null, jwb.O9, false);
        cbc cbcVar = this.f;
        cbcVar.setColor(x0);
        cbcVar.setBackgroundColor(jwb.x0(null, jwb.P9, false));
        int x02 = jwb.x0(null, jwb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(jwb.b0(am.M(12.0f), x02));
        } else if (x02 != this.F) {
            jwb.C1(x02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = x02;
        this.n.setTextColor(jwb.x0(null, jwb.q5, false));
        this.r.setTextColor(jwb.x0(null, jwb.j5, false));
        int i = jwb.Li;
        this.s.setTextColor(jwb.x0(null, i, false));
        this.w.setTextColor(jwb.x0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - am.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
