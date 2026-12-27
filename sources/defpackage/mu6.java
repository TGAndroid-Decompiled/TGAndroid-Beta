package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class mu6 extends FrameLayout {
    public static final int J = 0;
    public final PointF H;
    public int I;
    public final bl3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final x6e f;
    public final qy4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public mu6(Context context, ViewGroup viewGroup, View view, String str, final bl3 bl3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = bl3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new ju6(this));
        addView(view2, tzg.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, tzg.c(-1.0f, -1));
        x6e x6eVar = new x6e(getContext());
        this.f = x6eVar;
        x6eVar.setTransformType(1);
        x6eVar.setDrawBackground(false);
        qy4 qy4Var = new qy4(null, context, false);
        this.h = qy4Var;
        qy4Var.addView(x6eVar, tzg.e(56, 56, 17));
        qy4Var.a(x6eVar);
        qy4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                bl3 bl3Var2 = bl3Var;
                mu6 mu6Var = this;
                switch (b) {
                    case 0:
                        bl3Var2.y(mu6Var);
                        return;
                    default:
                        bl3Var2.y(mu6Var);
                        return;
                }
            }
        });
        qy4Var.setContentDescription(qo6.M0(2131751277, null));
        addView(qy4Var, tzg.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, tzg.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(qo6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView m = g19.m(frameLayout, textView, tzg.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(an.o());
        m.setSingleLine();
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(m, tzg.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = an.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(qo6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = an.M(6.0f);
        int i5 = ord.Fi;
        textView2.setBackground(ord.H0(M2, ord.v0(null, i5, false)));
        textView2.setOnClickListener(new ju6(this, bl3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView m2 = g19.m(frameLayout, textView2, tzg.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(qo6.M0(2131752075, null));
        m2.setSingleLine();
        m2.setTextSize(1, 16.0f);
        m2.setBackground(ord.H0(an.M(6.0f), ord.v0(null, i5, false)));
        m2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                bl3 bl3Var2 = bl3Var;
                mu6 mu6Var = this;
                switch (b) {
                    case 0:
                        bl3Var2.y(mu6Var);
                        return;
                    default:
                        bl3Var2.y(mu6Var);
                        return;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i6, M, i6);
        if (qo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(m2, tzg.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        ipe.b(view, viewGroup, pointF);
        qy4Var.setTranslationX(pointF.x);
        qy4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((wu6) this.a.b).m0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new lu6(this, (byte) 1));
        duration.addUpdateListener(new iu6(this, (byte) 0));
        duration.setInterpolator(d93.f);
        duration.start();
    }

    public final void b() {
        int v0 = ord.v0(null, ord.I9, false);
        x6e x6eVar = this.f;
        x6eVar.setColor(v0);
        x6eVar.setBackgroundColor(ord.v0(null, ord.J9, false));
        int v02 = ord.v0(null, ord.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(ord.Z(an.M(12.0f), v02));
        } else if (v02 != this.I) {
            ord.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(ord.v0(null, ord.k5, false));
        this.r.setTextColor(ord.v0(null, ord.d5, false));
        int i = ord.Fi;
        this.s.setTextColor(ord.v0(null, i, false));
        this.w.setTextColor(ord.v0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - an.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
