package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class kk6 extends FrameLayout {
    public static final int G = 0;
    public final PointF E;
    public int F;
    public final sq3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final b8c f;
    public final xr4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public kk6(Context context, ViewGroup viewGroup, View view, String str, final sq3 sq3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = sq3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new hk6(this));
        addView(view2, vxe.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, vxe.c(-1.0f, -1));
        b8c b8cVar = new b8c(getContext());
        this.f = b8cVar;
        b8cVar.setTransformType(1);
        b8cVar.setDrawBackground(false);
        xr4 xr4Var = new xr4(null, context, false);
        this.h = xr4Var;
        xr4Var.addView(b8cVar, vxe.e(56, 56, 17));
        xr4Var.a(b8cVar);
        xr4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                sq3 sq3Var2 = sq3Var;
                kk6 kk6Var = this;
                switch (b) {
                    case 0:
                        sq3Var2.N(kk6Var);
                        return;
                    default:
                        sq3Var2.N(kk6Var);
                        return;
                }
            }
        });
        xr4Var.setContentDescription(ue6.M0(2131751311, null));
        addView(xr4Var, vxe.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, vxe.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(ue6.M0(2131751773, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView l = zo8.l(frameLayout, textView, vxe.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(gl.o());
        l.setSingleLine();
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(l, vxe.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = gl.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(ue6.M0(2131751292, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = gl.M(6.0f);
        int i5 = etb.Ni;
        textView2.setBackground(etb.H0(M2, etb.w0(null, i5, false)));
        textView2.setOnClickListener(new hk6(this, sq3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView l2 = zo8.l(frameLayout, textView2, vxe.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(ue6.M0(2131752109, null));
        l2.setSingleLine();
        l2.setTextSize(1, 16.0f);
        l2.setBackground(etb.H0(gl.M(6.0f), etb.w0(null, i5, false)));
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                sq3 sq3Var2 = sq3Var;
                kk6 kk6Var = this;
                switch (b) {
                    case 0:
                        sq3Var2.N(kk6Var);
                        return;
                    default:
                        sq3Var2.N(kk6Var);
                        return;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i6, M, i6);
        if (ue6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(l2, vxe.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        eoc.b(view, viewGroup, pointF);
        xr4Var.setTranslationX(pointF.x);
        xr4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((wk6) this.a.a).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new jk6(this, (byte) 1));
        duration.addUpdateListener(new gk6(this, (byte) 0));
        duration.setInterpolator(q53.f);
        duration.start();
    }

    public final void b() {
        int w0 = etb.w0(null, etb.O9, false);
        b8c b8cVar = this.f;
        b8cVar.setColor(w0);
        b8cVar.setBackgroundColor(etb.w0(null, etb.P9, false));
        int w02 = etb.w0(null, etb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(etb.b0(gl.M(12.0f), w02));
        } else if (w02 != this.F) {
            etb.A1(w02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = w02;
        this.n.setTextColor(etb.w0(null, etb.q5, false));
        this.r.setTextColor(etb.w0(null, etb.j5, false));
        int i = etb.Ni;
        this.s.setTextColor(etb.w0(null, i, false));
        this.w.setTextColor(etb.w0(null, i, false));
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
