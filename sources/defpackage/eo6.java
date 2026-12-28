package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class eo6 extends FrameLayout {
    public static final int J = 0;
    public final PointF H;
    public int I;
    public final ae3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final zxe f;
    public final qu4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public eo6(Context context, ViewGroup viewGroup, View view, String str, final ae3 ae3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = ae3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new bo6(this));
        addView(view2, nqh.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, nqh.c(-1.0f, -1));
        zxe zxeVar = new zxe(getContext());
        this.f = zxeVar;
        zxeVar.setTransformType(1);
        zxeVar.setDrawBackground(false);
        qu4 qu4Var = new qu4(null, context, false);
        this.h = qu4Var;
        qu4Var.addView(zxeVar, nqh.e(56, 56, 17));
        qu4Var.a(zxeVar);
        qu4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ae3 ae3Var2 = ae3Var;
                eo6 eo6Var = this;
                switch (b) {
                    case 0:
                        ae3Var2.B(eo6Var);
                        return;
                    default:
                        ae3Var2.B(eo6Var);
                        return;
                }
            }
        });
        qu4Var.setContentDescription(ki6.M0(2131751277, null));
        addView(qu4Var, nqh.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, nqh.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(ki6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView m = vs8.m(frameLayout, textView, nqh.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(nm.o());
        m.setSingleLine();
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(m, nqh.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = nm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(ki6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = nm.M(6.0f);
        int i5 = aje.Fi;
        textView2.setBackground(aje.H0(M2, aje.v0(null, i5, false)));
        textView2.setOnClickListener(new bo6(this, ae3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView m2 = vs8.m(frameLayout, textView2, nqh.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(ki6.M0(2131752075, null));
        m2.setSingleLine();
        m2.setTextSize(1, 16.0f);
        m2.setBackground(aje.H0(nm.M(6.0f), aje.v0(null, i5, false)));
        m2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ae3 ae3Var2 = ae3Var;
                eo6 eo6Var = this;
                switch (b) {
                    case 0:
                        ae3Var2.B(eo6Var);
                        return;
                    default:
                        ae3Var2.B(eo6Var);
                        return;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i6, M, i6);
        if (ki6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(m2, nqh.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        wff.b(view, viewGroup, pointF);
        qu4Var.setTranslationX(pointF.x);
        qu4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((oo6) this.a.b).m0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new do6(this, (byte) 1));
        duration.addUpdateListener(new ao6(this, (byte) 0));
        duration.setInterpolator(h63.f);
        duration.start();
    }

    public final void b() {
        int v0 = aje.v0(null, aje.I9, false);
        zxe zxeVar = this.f;
        zxeVar.setColor(v0);
        zxeVar.setBackgroundColor(aje.v0(null, aje.J9, false));
        int v02 = aje.v0(null, aje.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(aje.Z(nm.M(12.0f), v02));
        } else if (v02 != this.I) {
            aje.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(aje.v0(null, aje.k5, false));
        this.r.setTextColor(aje.v0(null, aje.d5, false));
        int i = aje.Fi;
        this.s.setTextColor(aje.v0(null, i, false));
        this.w.setTextColor(aje.v0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - nm.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
