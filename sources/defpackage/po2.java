package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class po2 extends FrameLayout implements qrb {
    public static final int I = 0;
    public int E;
    public mo2 F;
    public long G;
    public long H;
    public final trb a;
    public final int b;
    public final de0 c;
    public final TextView d;
    public final de0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final d51 r;
    public final gn2 s;
    public final j15 w;
    public final jl0 x;
    public boolean y;

    public po2(int i, trb trbVar, Context context) {
        super(context);
        ll0 ll0Var;
        this.E = vsb.b;
        this.a = trbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            j15 j15Var = new j15(null);
            this.w = j15Var;
            j15Var.m(hl.M(7.0f), yz.e());
            j15Var.n = true;
            ll0Var = new ll0(j15Var, j15Var, j15Var);
        } else {
            this.w = null;
            g15 g15Var = new g15();
            g15Var.a(-16777216);
            ll0Var = new ll0(g15Var, g15Var, g15Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(52.0f) / 2);
        addView(de0Var, rwe.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        gn2 gn2Var = new gn2(2131231985, 0);
        this.s = gn2Var;
        gn2Var.r = hl.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(hl.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(hl.M(1.0f), 0, hl.M(5.0f), 0);
        frameLayout.addView(textView, rwe.e(-2, -1, 81));
        addView(frameLayout, rwe.n(14.33f, 52, 48, 11, 48, 0, 0));
        jl0 c = ll0Var.c(textView, null, false);
        ol0 ol0Var = new ol0(trbVar);
        ol0Var.e = new wz((byte) 22);
        ol0Var.f(1627389951, 1358954495);
        ol0Var.e(603979776, 603979776);
        ol0Var.d(0, 0);
        ol0Var.n = 0.0f;
        ol0Var.r = 0.0f;
        float O = hl.O(0.43f);
        float O2 = hl.O(0.43f);
        ol0Var.f = O;
        ol0Var.h = O2;
        c.q(ol0Var);
        c.s(hl.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(hl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, rwe.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        de0 de0Var2 = new de0(context);
        this.e = de0Var2;
        de0Var2.setRoundRadius(hl.M(8.0f));
        de0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final po2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                po2 po2Var = this.b;
                switch (b) {
                    case 0:
                        mo2 mo2Var = po2Var.F;
                        if (mo2Var != null) {
                            long j = po2Var.H;
                            op2 op2Var = ((pp2) mo2Var).h;
                            if (op2Var != null) {
                                op2Var.H(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        mo2 mo2Var2 = po2Var.F;
                        if (mo2Var2 != null) {
                            long j2 = po2Var.H;
                            op2 op2Var2 = ((pp2) mo2Var2).h;
                            if (op2Var2 != null) {
                                op2Var2.H(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        mo2 mo2Var3 = po2Var.F;
                        if (mo2Var3 != null) {
                            ((pp2) mo2Var3).g(po2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        mo2 mo2Var4 = po2Var.F;
                        if (mo2Var4 != null) {
                            ((pp2) mo2Var4).g(po2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(de0Var2, rwe.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final po2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                po2 po2Var = this.b;
                switch (b) {
                    case 0:
                        mo2 mo2Var = po2Var.F;
                        if (mo2Var != null) {
                            long j = po2Var.H;
                            op2 op2Var = ((pp2) mo2Var).h;
                            if (op2Var != null) {
                                op2Var.H(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        mo2 mo2Var2 = po2Var.F;
                        if (mo2Var2 != null) {
                            long j2 = po2Var.H;
                            op2 op2Var2 = ((pp2) mo2Var2).h;
                            if (op2Var2 != null) {
                                op2Var2.H(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        mo2 mo2Var3 = po2Var.F;
                        if (mo2Var3 != null) {
                            ((pp2) mo2Var3).g(po2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        mo2 mo2Var4 = po2Var.F;
                        if (mo2Var4 != null) {
                            ((pp2) mo2Var4).g(po2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = tn8.m(linearLayout, textView3, rwe.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = hl.M(12.0f);
        int i2 = xrb.D6;
        ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.14f, xrb.v0(i2, trbVar)));
        rsb K = vsb.K(0.14f, i2);
        m.setBackground(b0);
        vsb.j(m, b0, K, null, trbVar);
        m.setPadding(hl.M(4.0f), hl.M(1.0f), hl.M(8.0f), hl.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new gn2(2131231949, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xd6.M0(2131751856, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, rwe.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        d51 d51Var = new d51(trbVar, context, true);
        this.r = d51Var;
        d51Var.setUseWrapContent(true);
        d51Var.setPadding(hl.M(15.0f), 0, hl.M(15.0f), 0);
        d51Var.f();
        d51Var.e();
        int i3 = xrb.z6;
        d51Var.setColor(xrb.p1(0.14f, xrb.v0(i3, trbVar)));
        d51Var.setTextColor(xrb.w0(null, xrb.G6, false));
        if (d51Var.getBackground() != null) {
            Drawable background = d51Var.getBackground();
            rsb K2 = vsb.K(0.14f, i3);
            d51Var.setBackground(background);
            vsb.j(d51Var, background, K2, null, trbVar);
        }
        d51Var.i(xd6.M0(2131751561, null), false, true);
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final po2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                po2 po2Var = this.b;
                switch (b) {
                    case 0:
                        mo2 mo2Var = po2Var.F;
                        if (mo2Var != null) {
                            long j = po2Var.H;
                            op2 op2Var = ((pp2) mo2Var).h;
                            if (op2Var != null) {
                                op2Var.H(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        mo2 mo2Var2 = po2Var.F;
                        if (mo2Var2 != null) {
                            long j2 = po2Var.H;
                            op2 op2Var2 = ((pp2) mo2Var2).h;
                            if (op2Var2 != null) {
                                op2Var2.H(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        mo2 mo2Var3 = po2Var.F;
                        if (mo2Var3 != null) {
                            ((pp2) mo2Var3).g(po2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        mo2 mo2Var4 = po2Var.F;
                        if (mo2Var4 != null) {
                            ((pp2) mo2Var4).g(po2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d51Var, rwe.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        d51 d51Var2 = new d51(trbVar, context, true);
        d51Var2.setUseWrapContent(true);
        d51Var2.setPadding(hl.M(15.0f), 0, hl.M(15.0f), 0);
        d51Var2.f();
        d51Var2.i(xd6.M0(2131754479, null), false, true);
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final po2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                po2 po2Var = this.b;
                switch (b) {
                    case 0:
                        mo2 mo2Var = po2Var.F;
                        if (mo2Var != null) {
                            long j = po2Var.H;
                            op2 op2Var = ((pp2) mo2Var).h;
                            if (op2Var != null) {
                                op2Var.H(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        mo2 mo2Var2 = po2Var.F;
                        if (mo2Var2 != null) {
                            long j2 = po2Var.H;
                            op2 op2Var2 = ((pp2) mo2Var2).h;
                            if (op2Var2 != null) {
                                op2Var2.H(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        mo2 mo2Var3 = po2Var.F;
                        if (mo2Var3 != null) {
                            ((pp2) mo2Var3).g(po2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        mo2 mo2Var4 = po2Var.F;
                        if (mo2Var4 != null) {
                            ((pp2) mo2Var4).g(po2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d51Var2, rwe.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, rwe.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, rwe.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = vsb.b;
        if (i != i2) {
            this.E = i2;
            try {
                d51 d51Var = this.r;
                if (d51Var != null) {
                    d51Var.setTextColor(xrb.w0(null, xrb.G6, false));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(hl.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, xrb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j15 j15Var;
        de0 de0Var;
        if (Build.VERSION.SDK_INT >= 31 && (j15Var = this.w) != null && view == (de0Var = this.c)) {
            int M = hl.M(9.0f);
            int left = de0Var.getLeft() - M;
            int top = de0Var.getTop() - M;
            int M2 = hl.M(52.0f) + (M << 1);
            RecordingCanvas i = j15Var.i(M2, M2);
            i.translate(-left, -top);
            i.drawColor(xrb.v0(xrb.d6, this.a));
            i.save();
            float f = M2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(536870912);
            j15Var.j();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(hl.M(9.0f) + left, hl.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        this.f.setTextColor(xrb.v0(i, trbVar));
        int i2 = xrb.z6;
        this.h.setTextColor(xrb.v0(i2, trbVar));
        this.n.setTextColor(xrb.v0(i2, trbVar));
    }
}
