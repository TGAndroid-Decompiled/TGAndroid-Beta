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
public final class oo2 extends FrameLayout implements hqb {
    public static final int I = 0;
    public int E;
    public lo2 F;
    public long G;
    public long H;
    public final kqb a;
    public final int b;
    public final de0 c;
    public final TextView d;
    public final de0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final d51 r;
    public final fn2 s;
    public final o05 w;
    public final jl0 x;
    public boolean y;

    public oo2(int i, kqb kqbVar, Context context) {
        super(context);
        ll0 ll0Var;
        this.E = nrb.b;
        this.a = kqbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            o05 o05Var = new o05(null);
            this.w = o05Var;
            o05Var.m(gl.M(7.0f), yz.e());
            o05Var.n = true;
            ll0Var = new ll0(o05Var, o05Var, o05Var);
        } else {
            this.w = null;
            l05 l05Var = new l05();
            l05Var.a(-16777216);
            ll0Var = new ll0(l05Var, l05Var, l05Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(52.0f) / 2);
        addView(de0Var, que.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        fn2 fn2Var = new fn2(2131231985, 0);
        this.s = fn2Var;
        fn2Var.r = gl.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(gl.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(gl.M(1.0f), 0, gl.M(5.0f), 0);
        frameLayout.addView(textView, que.e(-2, -1, 81));
        addView(frameLayout, que.n(14.33f, 52, 48, 11, 48, 0, 0));
        jl0 c = ll0Var.c(textView, null, false);
        ol0 ol0Var = new ol0(kqbVar);
        ol0Var.e = new wz((byte) 22);
        ol0Var.f(1627389951, 1358954495);
        ol0Var.e(603979776, 603979776);
        ol0Var.d(0, 0);
        ol0Var.n = 0.0f;
        ol0Var.r = 0.0f;
        float O = gl.O(0.43f);
        float O2 = gl.O(0.43f);
        ol0Var.f = O;
        ol0Var.h = O2;
        c.q(ol0Var);
        c.s(gl.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, que.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        de0 de0Var2 = new de0(context);
        this.e = de0Var2;
        de0Var2.setRoundRadius(gl.M(8.0f));
        de0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final oo2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oo2 oo2Var = this.b;
                switch (b) {
                    case 0:
                        lo2 lo2Var = oo2Var.F;
                        if (lo2Var != null) {
                            long j = oo2Var.H;
                            np2 np2Var = ((op2) lo2Var).h;
                            if (np2Var != null) {
                                np2Var.I(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        lo2 lo2Var2 = oo2Var.F;
                        if (lo2Var2 != null) {
                            long j2 = oo2Var.H;
                            np2 np2Var2 = ((op2) lo2Var2).h;
                            if (np2Var2 != null) {
                                np2Var2.I(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lo2 lo2Var3 = oo2Var.F;
                        if (lo2Var3 != null) {
                            ((op2) lo2Var3).g(oo2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        lo2 lo2Var4 = oo2Var.F;
                        if (lo2Var4 != null) {
                            ((op2) lo2Var4).g(oo2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(de0Var2, que.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final oo2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oo2 oo2Var = this.b;
                switch (b) {
                    case 0:
                        lo2 lo2Var = oo2Var.F;
                        if (lo2Var != null) {
                            long j = oo2Var.H;
                            np2 np2Var = ((op2) lo2Var).h;
                            if (np2Var != null) {
                                np2Var.I(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        lo2 lo2Var2 = oo2Var.F;
                        if (lo2Var2 != null) {
                            long j2 = oo2Var.H;
                            np2 np2Var2 = ((op2) lo2Var2).h;
                            if (np2Var2 != null) {
                                np2Var2.I(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lo2 lo2Var3 = oo2Var.F;
                        if (lo2Var3 != null) {
                            ((op2) lo2Var3).g(oo2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        lo2 lo2Var4 = oo2Var.F;
                        if (lo2Var4 != null) {
                            ((op2) lo2Var4).g(oo2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = km8.m(linearLayout, textView3, que.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = gl.M(12.0f);
        int i2 = pqb.D6;
        ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.14f, pqb.v0(i2, kqbVar)));
        jrb K = nrb.K(0.14f, i2);
        m.setBackground(b0);
        nrb.j(m, b0, K, null, kqbVar);
        m.setPadding(gl.M(4.0f), gl.M(1.0f), gl.M(8.0f), gl.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new fn2(2131231949, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) sc6.M0(2131751856, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, que.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        d51 d51Var = new d51(kqbVar, context, true);
        this.r = d51Var;
        d51Var.setUseWrapContent(true);
        d51Var.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        d51Var.f();
        d51Var.e();
        int i3 = pqb.z6;
        d51Var.setColor(pqb.p1(0.14f, pqb.v0(i3, kqbVar)));
        d51Var.setTextColor(pqb.w0(null, pqb.G6, false));
        if (d51Var.getBackground() != null) {
            Drawable background = d51Var.getBackground();
            jrb K2 = nrb.K(0.14f, i3);
            d51Var.setBackground(background);
            nrb.j(d51Var, background, K2, null, kqbVar);
        }
        d51Var.i(sc6.M0(2131751561, null), false, true);
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final oo2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oo2 oo2Var = this.b;
                switch (b) {
                    case 0:
                        lo2 lo2Var = oo2Var.F;
                        if (lo2Var != null) {
                            long j = oo2Var.H;
                            np2 np2Var = ((op2) lo2Var).h;
                            if (np2Var != null) {
                                np2Var.I(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        lo2 lo2Var2 = oo2Var.F;
                        if (lo2Var2 != null) {
                            long j2 = oo2Var.H;
                            np2 np2Var2 = ((op2) lo2Var2).h;
                            if (np2Var2 != null) {
                                np2Var2.I(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lo2 lo2Var3 = oo2Var.F;
                        if (lo2Var3 != null) {
                            ((op2) lo2Var3).g(oo2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        lo2 lo2Var4 = oo2Var.F;
                        if (lo2Var4 != null) {
                            ((op2) lo2Var4).g(oo2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d51Var, que.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        d51 d51Var2 = new d51(kqbVar, context, true);
        d51Var2.setUseWrapContent(true);
        d51Var2.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        d51Var2.f();
        d51Var2.i(sc6.M0(2131754479, null), false, true);
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final oo2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oo2 oo2Var = this.b;
                switch (b) {
                    case 0:
                        lo2 lo2Var = oo2Var.F;
                        if (lo2Var != null) {
                            long j = oo2Var.H;
                            np2 np2Var = ((op2) lo2Var).h;
                            if (np2Var != null) {
                                np2Var.I(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        lo2 lo2Var2 = oo2Var.F;
                        if (lo2Var2 != null) {
                            long j2 = oo2Var.H;
                            np2 np2Var2 = ((op2) lo2Var2).h;
                            if (np2Var2 != null) {
                                np2Var2.I(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lo2 lo2Var3 = oo2Var.F;
                        if (lo2Var3 != null) {
                            ((op2) lo2Var3).g(oo2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        lo2 lo2Var4 = oo2Var.F;
                        if (lo2Var4 != null) {
                            ((op2) lo2Var4).g(oo2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d51Var2, que.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, que.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, que.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = nrb.b;
        if (i != i2) {
            this.E = i2;
            try {
                d51 d51Var = this.r;
                if (d51Var != null) {
                    d51Var.setTextColor(pqb.w0(null, pqb.G6, false));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(gl.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, pqb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o05 o05Var;
        de0 de0Var;
        if (Build.VERSION.SDK_INT >= 31 && (o05Var = this.w) != null && view == (de0Var = this.c)) {
            int M = gl.M(9.0f);
            int left = de0Var.getLeft() - M;
            int top = de0Var.getTop() - M;
            int M2 = gl.M(52.0f) + (M << 1);
            RecordingCanvas i = o05Var.i(M2, M2);
            i.translate(-left, -top);
            i.drawColor(pqb.v0(pqb.d6, this.a));
            i.save();
            float f = M2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(536870912);
            o05Var.j();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(gl.M(9.0f) + left, gl.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.f.setTextColor(pqb.v0(i, kqbVar));
        int i2 = pqb.z6;
        this.h.setTextColor(pqb.v0(i2, kqbVar));
        this.n.setTextColor(pqb.v0(i2, kqbVar));
    }
}
