package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ji6 extends FrameLayout {
    public static final int G = 0;
    public final PointF E;
    public int F;
    public final e44 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final n5c f;
    public final wq4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public ji6(Context context, ViewGroup viewGroup, View view, String str, final e44 e44Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = e44Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new gi6(this));
        addView(view2, que.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, que.c(-1.0f, -1));
        n5c n5cVar = new n5c(getContext());
        this.f = n5cVar;
        n5cVar.setTransformType(1);
        n5cVar.setDrawBackground(false);
        wq4 wq4Var = new wq4(null, context, false);
        this.h = wq4Var;
        wq4Var.addView(n5cVar, que.e(56, 56, 17));
        wq4Var.a(n5cVar);
        wq4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                e44 e44Var2 = e44Var;
                ji6 ji6Var = this;
                switch (b) {
                    case 0:
                        e44Var2.N(ji6Var);
                        return;
                    default:
                        e44Var2.N(ji6Var);
                        return;
                }
            }
        });
        wq4Var.setContentDescription(sc6.M0(2131751311, null));
        addView(wq4Var, que.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, que.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(sc6.M0(2131751773, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView l = km8.l(frameLayout, textView, que.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(gl.o());
        l.setSingleLine();
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(l, que.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = gl.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(sc6.M0(2131751292, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = gl.M(6.0f);
        int i5 = pqb.Ni;
        textView2.setBackground(pqb.H0(M2, pqb.w0(null, i5, false)));
        textView2.setOnClickListener(new gi6(this, e44Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView l2 = km8.l(frameLayout, textView2, que.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(sc6.M0(2131752109, null));
        l2.setSingleLine();
        l2.setTextSize(1, 16.0f);
        l2.setBackground(pqb.H0(gl.M(6.0f), pqb.w0(null, i5, false)));
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                e44 e44Var2 = e44Var;
                ji6 ji6Var = this;
                switch (b) {
                    case 0:
                        e44Var2.N(ji6Var);
                        return;
                    default:
                        e44Var2.N(ji6Var);
                        return;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i6, M, i6);
        if (sc6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(l2, que.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        plc.b(view, viewGroup, pointF);
        wq4Var.setTranslationX(pointF.x);
        wq4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((ui6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new ii6(this, (byte) 1));
        duration.addUpdateListener(new fi6(this, (byte) 0));
        duration.setInterpolator(t43.f);
        duration.start();
    }

    public final void b() {
        int w0 = pqb.w0(null, pqb.O9, false);
        n5c n5cVar = this.f;
        n5cVar.setColor(w0);
        n5cVar.setBackgroundColor(pqb.w0(null, pqb.P9, false));
        int w02 = pqb.w0(null, pqb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(pqb.b0(gl.M(12.0f), w02));
        } else if (w02 != this.F) {
            pqb.A1(w02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = w02;
        this.n.setTextColor(pqb.w0(null, pqb.q5, false));
        this.r.setTextColor(pqb.w0(null, pqb.j5, false));
        int i = pqb.Ni;
        this.s.setTextColor(pqb.w0(null, i, false));
        this.w.setTextColor(pqb.w0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - gl.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
