package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class it6 extends FrameLayout {
    public static final int J = 0;
    public final PointF H;
    public int I;
    public final ah3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final plc f;
    public final sx4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public it6(Context context, ViewGroup viewGroup, View view, String str, final ah3 ah3Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = ah3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new ft6(this));
        addView(view2, zdf.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(1073741824);
        view3.setAlpha(0.0f);
        addView(view3, zdf.c(-1.0f, -1));
        plc plcVar = new plc(getContext());
        this.f = plcVar;
        plcVar.setTransformType(1);
        plcVar.setDrawBackground(false);
        sx4 sx4Var = new sx4(null, context, false);
        this.h = sx4Var;
        sx4Var.addView(plcVar, zdf.e(56, 56, 17));
        sx4Var.a(plcVar);
        sx4Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ah3 ah3Var2 = ah3Var;
                it6 it6Var = this;
                switch (b) {
                    case 0:
                        ah3Var2.G0(it6Var);
                        return;
                    default:
                        ah3Var2.G0(it6Var);
                        return;
                }
            }
        });
        sx4Var.setContentDescription(on6.M0(2131751313, null));
        addView(sx4Var, zdf.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, zdf.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(on6.M0(2131751775, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView l = wz8.l(frameLayout, textView, zdf.d(-1, -2.0f, i, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(cm.o());
        l.setSingleLine();
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(l, zdf.d(-1, -2.0f, i2, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = cm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(on6.M0(2131751294, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = cm.M(6.0f);
        int i5 = j6c.Fi;
        textView2.setBackground(j6c.G0(M2, j6c.v0(null, i5, false)));
        textView2.setOnClickListener(new ft6(this, ah3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i6 = M / 2;
        textView2.setPadding(M, i6, M, i6);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        TextView l2 = wz8.l(frameLayout, textView2, zdf.d(-2, -2.0f, i3 | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(on6.M0(2131752111, null));
        l2.setSingleLine();
        l2.setTextSize(1, 16.0f);
        l2.setBackground(j6c.G0(cm.M(6.0f), j6c.v0(null, i5, false)));
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view4) {
                byte b = r1;
                ah3 ah3Var2 = ah3Var;
                it6 it6Var = this;
                switch (b) {
                    case 0:
                        ah3Var2.G0(it6Var);
                        return;
                    default:
                        ah3Var2.G0(it6Var);
                        return;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i6, M, i6);
        if (on6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(l2, zdf.d(-2, -2.0f, i4 | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        s3d.b(view, viewGroup, pointF);
        sx4Var.setTranslationX(pointF.x);
        sx4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((tt6) this.a.a).k0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new ht6(this, (byte) 1));
        duration.addUpdateListener(new et6(this, (byte) 0));
        duration.setInterpolator(i83.f);
        duration.start();
    }

    public final void b() {
        int v0 = j6c.v0(null, j6c.I9, false);
        plc plcVar = this.f;
        plcVar.setColor(v0);
        plcVar.setBackgroundColor(j6c.v0(null, j6c.J9, false));
        int v02 = j6c.v0(null, j6c.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(j6c.Y(cm.M(12.0f), v02));
        } else if (v02 != this.I) {
            j6c.A1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(j6c.v0(null, j6c.k5, false));
        this.r.setTextColor(j6c.v0(null, j6c.d5, false));
        int i = j6c.Fi;
        this.s.setTextColor(j6c.v0(null, i, false));
        this.w.setTextColor(j6c.v0(null, i, false));
        this.h.updateColors();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - cm.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
