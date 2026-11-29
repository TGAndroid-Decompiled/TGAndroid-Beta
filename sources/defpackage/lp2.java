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
public final class lp2 extends FrameLayout implements tqb {
    public static final int I = 0;
    public int E;
    public ip2 F;
    public long G;
    public long H;
    public final wqb a;
    public final int b;
    public final df0 c;
    public final TextView d;
    public final df0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final c61 r;
    public final do2 s;
    public final k15 w;
    public final jm0 x;
    public boolean y;

    public lp2(int i, wqb wqbVar, Context context) {
        super(context);
        lm0 lm0Var;
        this.E = asb.b;
        this.a = wqbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            k15 k15Var = new k15(null);
            this.w = k15Var;
            k15Var.m(hm.L(7.0f), y00.e());
            k15Var.n = true;
            lm0Var = new lm0(k15Var, k15Var, k15Var);
        } else {
            this.w = null;
            h15 h15Var = new h15();
            h15Var.a(-16777216);
            lm0Var = new lm0(h15Var, h15Var, h15Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(52.0f) / 2);
        addView(df0Var, dve.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        do2 do2Var = new do2(2131231983, 0);
        this.s = do2Var;
        do2Var.r = hm.L(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(hm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(hm.L(1.0f), 0, hm.L(5.0f), 0);
        frameLayout.addView(textView, dve.e(-2, -1, 81));
        addView(frameLayout, dve.n(14.33f, 52, 48, 11, 48, 0, 0));
        jm0 c = lm0Var.c(textView, null, false);
        om0 om0Var = new om0(wqbVar);
        om0Var.e = new w00((byte) 22);
        om0Var.f(1627389951, 1358954495);
        om0Var.e(603979776, 603979776);
        om0Var.d(0, 0);
        om0Var.n = 0.0f;
        om0Var.r = 0.0f;
        float N = hm.N(0.43f);
        float N2 = hm.N(0.43f);
        om0Var.f = N;
        om0Var.h = N2;
        c.q(om0Var);
        c.s(hm.L(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(hm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, dve.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        df0 df0Var2 = new df0(context);
        this.e = df0Var2;
        df0Var2.setRoundRadius(hm.L(8.0f));
        df0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final lp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lp2 lp2Var = this.b;
                switch (b) {
                    case 0:
                        ip2 ip2Var = lp2Var.F;
                        if (ip2Var != null) {
                            long j = lp2Var.H;
                            kq2 kq2Var = ((lq2) ip2Var).h;
                            if (kq2Var != null) {
                                kq2Var.H(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ip2 ip2Var2 = lp2Var.F;
                        if (ip2Var2 != null) {
                            long j2 = lp2Var.H;
                            kq2 kq2Var2 = ((lq2) ip2Var2).h;
                            if (kq2Var2 != null) {
                                kq2Var2.H(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ip2 ip2Var3 = lp2Var.F;
                        if (ip2Var3 != null) {
                            ((lq2) ip2Var3).g(lp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        ip2 ip2Var4 = lp2Var.F;
                        if (ip2Var4 != null) {
                            ((lq2) ip2Var4).g(lp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(df0Var2, dve.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final lp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lp2 lp2Var = this.b;
                switch (b) {
                    case 0:
                        ip2 ip2Var = lp2Var.F;
                        if (ip2Var != null) {
                            long j = lp2Var.H;
                            kq2 kq2Var = ((lq2) ip2Var).h;
                            if (kq2Var != null) {
                                kq2Var.H(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ip2 ip2Var2 = lp2Var.F;
                        if (ip2Var2 != null) {
                            long j2 = lp2Var.H;
                            kq2 kq2Var2 = ((lq2) ip2Var2).h;
                            if (kq2Var2 != null) {
                                kq2Var2.H(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ip2 ip2Var3 = lp2Var.F;
                        if (ip2Var3 != null) {
                            ((lq2) ip2Var3).g(lp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        ip2 ip2Var4 = lp2Var.F;
                        if (ip2Var4 != null) {
                            ((lq2) ip2Var4).g(lp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = um8.m(linearLayout, textView3, dve.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int L = hm.L(12.0f);
        int i2 = brb.D6;
        ShapeDrawable b0 = brb.b0(L, brb.p1(0.14f, brb.v0(i2, wqbVar)));
        wrb K = asb.K(0.14f, i2);
        m.setBackground(b0);
        asb.j(m, b0, K, null, wqbVar);
        m.setPadding(hm.L(4.0f), hm.L(1.0f), hm.L(8.0f), hm.L(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new do2(2131231947, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131751832, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, dve.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        c61 c61Var = new c61(wqbVar, context, true);
        this.r = c61Var;
        c61Var.setUseWrapContent(true);
        c61Var.setPadding(hm.L(15.0f), 0, hm.L(15.0f), 0);
        c61Var.f();
        c61Var.e();
        int i3 = brb.z6;
        c61Var.setColor(brb.p1(0.14f, brb.v0(i3, wqbVar)));
        c61Var.setTextColor(brb.w0(null, brb.G6, false));
        if (c61Var.getBackground() != null) {
            Drawable background = c61Var.getBackground();
            wrb K2 = asb.K(0.14f, i3);
            c61Var.setBackground(background);
            asb.j(c61Var, background, K2, null, wqbVar);
        }
        c61Var.i(nd6.M0(2131751537, null), false, true);
        c61Var.setOnClickListener(new View.OnClickListener(this) {
            public final lp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lp2 lp2Var = this.b;
                switch (b) {
                    case 0:
                        ip2 ip2Var = lp2Var.F;
                        if (ip2Var != null) {
                            long j = lp2Var.H;
                            kq2 kq2Var = ((lq2) ip2Var).h;
                            if (kq2Var != null) {
                                kq2Var.H(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ip2 ip2Var2 = lp2Var.F;
                        if (ip2Var2 != null) {
                            long j2 = lp2Var.H;
                            kq2 kq2Var2 = ((lq2) ip2Var2).h;
                            if (kq2Var2 != null) {
                                kq2Var2.H(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ip2 ip2Var3 = lp2Var.F;
                        if (ip2Var3 != null) {
                            ((lq2) ip2Var3).g(lp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        ip2 ip2Var4 = lp2Var.F;
                        if (ip2Var4 != null) {
                            ((lq2) ip2Var4).g(lp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(c61Var, dve.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        c61 c61Var2 = new c61(wqbVar, context, true);
        c61Var2.setUseWrapContent(true);
        c61Var2.setPadding(hm.L(15.0f), 0, hm.L(15.0f), 0);
        c61Var2.f();
        c61Var2.i(nd6.M0(2131754479, null), false, true);
        c61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final lp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lp2 lp2Var = this.b;
                switch (b) {
                    case 0:
                        ip2 ip2Var = lp2Var.F;
                        if (ip2Var != null) {
                            long j = lp2Var.H;
                            kq2 kq2Var = ((lq2) ip2Var).h;
                            if (kq2Var != null) {
                                kq2Var.H(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ip2 ip2Var2 = lp2Var.F;
                        if (ip2Var2 != null) {
                            long j2 = lp2Var.H;
                            kq2 kq2Var2 = ((lq2) ip2Var2).h;
                            if (kq2Var2 != null) {
                                kq2Var2.H(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ip2 ip2Var3 = lp2Var.F;
                        if (ip2Var3 != null) {
                            ((lq2) ip2Var3).g(lp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        ip2 ip2Var4 = lp2Var.F;
                        if (ip2Var4 != null) {
                            ((lq2) ip2Var4).g(lp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(c61Var2, dve.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, dve.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, dve.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = asb.b;
        if (i != i2) {
            this.E = i2;
            try {
                c61 c61Var = this.r;
                if (c61Var != null) {
                    c61Var.setTextColor(brb.w0(null, brb.G6, false));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(hm.L(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, brb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k15 k15Var;
        df0 df0Var;
        if (Build.VERSION.SDK_INT >= 31 && (k15Var = this.w) != null && view == (df0Var = this.c)) {
            int L = hm.L(9.0f);
            int left = df0Var.getLeft() - L;
            int top = df0Var.getTop() - L;
            int L2 = hm.L(52.0f) + (L << 1);
            RecordingCanvas i = k15Var.i(L2, L2);
            i.translate(-left, -top);
            i.drawColor(brb.v0(brb.d6, this.a));
            i.save();
            float f = L2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(536870912);
            k15Var.j();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(hm.L(9.0f) + left, hm.L(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.f.setTextColor(brb.v0(i, wqbVar));
        int i2 = brb.z6;
        this.h.setTextColor(brb.v0(i2, wqbVar));
        this.n.setTextColor(brb.v0(i2, wqbVar));
    }
}
