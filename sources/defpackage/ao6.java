package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ao6 extends FrameLayout {
    public static final int G = 0;
    public final PointF E;
    public int F;
    public final pd3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final edc f;
    public final wt4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public ao6(Context context, ViewGroup viewGroup, View view, String str, final pd3 pd3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = pd3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new xn6(this));
        addView(view2, j3f.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, j3f.c(-1.0f, -1));
        edc edcVar = new edc(getContext());
        this.f = edcVar;
        edcVar.setTransformType(1);
        edcVar.setDrawBackground(false);
        wt4 wt4Var = new wt4(null, context, false);
        this.h = wt4Var;
        wt4Var.addView(edcVar, j3f.e(56, 56, 17));
        wt4Var.a(edcVar);
        wt4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                pd3 pd3Var2 = pd3Var;
                ao6 ao6Var = this;
                switch (b) {
                    case 0:
                        pd3Var2.H(ao6Var);
                        return;
                    default:
                        pd3Var2.H(ao6Var);
                        return;
                }
            }
        });
        wt4Var.setContentDescription(ii6.M0(2131751313, null));
        addView(wt4Var, j3f.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, j3f.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(ii6.M0(2131751775, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView l = dt8.l(frameLayout, textView, j3f.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(bm.o());
        l.setSingleLine();
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(l, j3f.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = bm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(ii6.M0(2131751294, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = bm.M(6.0f);
        int i5 = eyb.Fi;
        textView2.setBackground(eyb.G0(M2, eyb.v0(null, i5, false)));
        textView2.setOnClickListener(new xn6(this, pd3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (ii6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView l2 = dt8.l(frameLayout, textView2, j3f.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(ii6.M0(2131752111, null));
        l2.setSingleLine();
        l2.setTextSize(1, 16.0f);
        l2.setBackground(eyb.G0(bm.M(6.0f), eyb.v0(null, i5, false)));
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                pd3 pd3Var2 = pd3Var;
                ao6 ao6Var = this;
                switch (b) {
                    case 0:
                        pd3Var2.H(ao6Var);
                        return;
                    default:
                        pd3Var2.H(ao6Var);
                        return;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i6, M, i6);
        if (ii6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(l2, j3f.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        itc.b(view, viewGroup, pointF);
        wt4Var.setTranslationX(pointF.x);
        wt4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((ko6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new zn6(this, (byte) 1));
        duration.addUpdateListener(new wn6(this, (byte) 0));
        duration.setInterpolator(f73.f);
        duration.start();
    }

    public final void b() {
        int v0 = eyb.v0(null, eyb.I9, false);
        edc edcVar = this.f;
        edcVar.setColor(v0);
        edcVar.setBackgroundColor(eyb.v0(null, eyb.J9, false));
        int v02 = eyb.v0(null, eyb.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(eyb.Y(bm.M(12.0f), v02));
        } else if (v02 != this.F) {
            eyb.A1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = v02;
        this.n.setTextColor(eyb.v0(null, eyb.k5, false));
        this.r.setTextColor(eyb.v0(null, eyb.d5, false));
        int i = eyb.Fi;
        this.s.setTextColor(eyb.v0(null, i, false));
        this.w.setTextColor(eyb.v0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - bm.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
