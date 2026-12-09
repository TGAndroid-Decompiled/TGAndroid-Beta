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
    public final tm4 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final ibc f;
    public final it4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public bn6(Context context, ViewGroup viewGroup, View view, String str, final tm4 tm4Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = tm4Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new ym6(this));
        addView(view2, k1f.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, k1f.c(-1.0f, -1));
        ibc ibcVar = new ibc(getContext());
        this.f = ibcVar;
        ibcVar.setTransformType(1);
        ibcVar.setDrawBackground(false);
        it4 it4Var = new it4(null, context, false);
        this.h = it4Var;
        it4Var.addView(ibcVar, k1f.e(56, 56, 17));
        it4Var.a(ibcVar);
        it4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                tm4 tm4Var2 = tm4Var;
                bn6 bn6Var = this;
                switch (b) {
                    case 0:
                        tm4Var2.Y(bn6Var);
                        return;
                    default:
                        tm4Var2.Y(bn6Var);
                        return;
                }
            }
        });
        it4Var.setContentDescription(kh6.M0(2131751312, null));
        addView(it4Var, k1f.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, k1f.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(kh6.M0(2131751774, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView l = js8.l(frameLayout, textView, k1f.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(bm.o());
        l.setSingleLine();
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(l, k1f.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = bm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(kh6.M0(2131751293, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = bm.M(6.0f);
        int i5 = nwb.Li;
        textView2.setBackground(nwb.I0(M2, nwb.x0(null, i5, false)));
        textView2.setOnClickListener(new ym6(this, tm4Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView l2 = js8.l(frameLayout, textView2, k1f.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(kh6.M0(2131752110, null));
        l2.setSingleLine();
        l2.setTextSize(1, 16.0f);
        l2.setBackground(nwb.I0(bm.M(6.0f), nwb.x0(null, i5, false)));
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                tm4 tm4Var2 = tm4Var;
                bn6 bn6Var = this;
                switch (b) {
                    case 0:
                        tm4Var2.Y(bn6Var);
                        return;
                    default:
                        tm4Var2.Y(bn6Var);
                        return;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i6, M, i6);
        if (kh6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(l2, k1f.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        prc.b(view, viewGroup, pointF);
        it4Var.setTranslationX(pointF.x);
        it4Var.setTranslationY(pointF.y);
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
        duration.setInterpolator(t63.f);
        duration.start();
    }

    public final void b() {
        int x0 = nwb.x0(null, nwb.O9, false);
        ibc ibcVar = this.f;
        ibcVar.setColor(x0);
        ibcVar.setBackgroundColor(nwb.x0(null, nwb.P9, false));
        int x02 = nwb.x0(null, nwb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(nwb.b0(bm.M(12.0f), x02));
        } else if (x02 != this.F) {
            nwb.C1(x02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = x02;
        this.n.setTextColor(nwb.x0(null, nwb.q5, false));
        this.r.setTextColor(nwb.x0(null, nwb.j5, false));
        int i = nwb.Li;
        this.s.setTextColor(nwb.x0(null, i, false));
        this.w.setTextColor(nwb.x0(null, i, false));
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
