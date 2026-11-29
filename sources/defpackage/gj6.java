package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gj6 extends FrameLayout {
    public static final int G = 0;
    public final PointF E;
    public int F;
    public final ci4 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final x5c f;
    public final br4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public gj6(Context context, ViewGroup viewGroup, View view, String str, final ci4 ci4Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = ci4Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new dj6(this));
        addView(view2, dve.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, dve.c(-1.0f, -1));
        x5c x5cVar = new x5c(getContext());
        this.f = x5cVar;
        x5cVar.setTransformType(1);
        x5cVar.setDrawBackground(false);
        br4 br4Var = new br4(null, context, false);
        this.h = br4Var;
        br4Var.addView(x5cVar, dve.e(56, 56, 17));
        br4Var.a(x5cVar);
        br4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ci4 ci4Var2 = ci4Var;
                gj6 gj6Var = this;
                switch (b) {
                    case 0:
                        ci4Var2.P(gj6Var);
                        return;
                    default:
                        ci4Var2.P(gj6Var);
                        return;
                }
            }
        });
        br4Var.setContentDescription(nd6.M0(2131751287, null));
        addView(br4Var, dve.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, dve.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(nd6.M0(2131751749, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView l = um8.l(frameLayout, textView, dve.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(hm.o());
        l.setSingleLine();
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(l, dve.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int L = hm.L(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(nd6.M0(2131751268, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int L2 = hm.L(6.0f);
        int i5 = brb.Ni;
        textView2.setBackground(brb.H0(L2, brb.w0(null, i5, false)));
        textView2.setOnClickListener(new dj6(this, ci4Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = L / 2;
        textView2.setPadding(L, i6, L, i6);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView l2 = um8.l(frameLayout, textView2, dve.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(nd6.M0(2131752085, null));
        l2.setSingleLine();
        l2.setTextSize(1, 16.0f);
        l2.setBackground(brb.H0(hm.L(6.0f), brb.w0(null, i5, false)));
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ci4 ci4Var2 = ci4Var;
                gj6 gj6Var = this;
                switch (b) {
                    case 0:
                        ci4Var2.P(gj6Var);
                        return;
                    default:
                        ci4Var2.P(gj6Var);
                        return;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(L, i6, L, i6);
        if (nd6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(l2, dve.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        amc.b(view, viewGroup, pointF);
        br4Var.setTranslationX(pointF.x);
        br4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((qj6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new fj6(this, (byte) 1));
        duration.addUpdateListener(new cj6(this, (byte) 0));
        duration.setInterpolator(r53.f);
        duration.start();
    }

    public final void b() {
        int w0 = brb.w0(null, brb.O9, false);
        x5c x5cVar = this.f;
        x5cVar.setColor(w0);
        x5cVar.setBackgroundColor(brb.w0(null, brb.P9, false));
        int w02 = brb.w0(null, brb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(brb.b0(hm.L(12.0f), w02));
        } else if (w02 != this.F) {
            brb.A1(w02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = w02;
        this.n.setTextColor(brb.w0(null, brb.q5, false));
        this.r.setTextColor(brb.w0(null, brb.j5, false));
        int i = brb.Ni;
        this.s.setTextColor(brb.w0(null, i, false));
        this.w.setTextColor(brb.w0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - hm.L(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
