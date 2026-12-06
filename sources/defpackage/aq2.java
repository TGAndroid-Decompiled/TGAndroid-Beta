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
public final class aq2 extends FrameLayout implements kvb {
    public static final int I = 0;
    public int E;
    public xp2 F;
    public long G;
    public long H;
    public final nvb a;
    public final int b;
    public final gf0 c;
    public final TextView d;
    public final gf0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final g61 r;
    public final ro2 s;
    public final q35 w;
    public final lm0 x;
    public boolean y;

    public aq2(int i, nvb nvbVar, Context context) {
        super(context);
        nm0 nm0Var;
        this.E = qwb.b;
        this.a = nvbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            q35 q35Var = new q35(null);
            this.w = q35Var;
            q35Var.l(ul.M(7.0f), az.g());
            q35Var.n = true;
            nm0Var = new nm0(q35Var, q35Var, q35Var);
        } else {
            this.w = null;
            n35 n35Var = new n35();
            n35Var.a(-16777216);
            nm0Var = new nm0(n35Var, n35Var, n35Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(52.0f) / 2);
        addView(gf0Var, n0f.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        ro2 ro2Var = new ro2(2131231985, 0);
        this.s = ro2Var;
        ro2Var.r = ul.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(ul.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(ul.M(1.0f), 0, ul.M(5.0f), 0);
        frameLayout.addView(textView, n0f.e(-2, -1, 81));
        addView(frameLayout, n0f.n(14.33f, 52, 48, 11, 48, 0, 0));
        lm0 c = nm0Var.c(textView, null, false);
        rm0 rm0Var = new rm0(nvbVar);
        rm0Var.e = new b10((byte) 22);
        rm0Var.d(1627389951, 1358954495);
        rm0Var.c(603979776, 603979776);
        rm0Var.b(0, 0);
        rm0Var.n = 0.0f;
        rm0Var.r = 0.0f;
        float O = ul.O(0.43f);
        float O2 = ul.O(0.43f);
        rm0Var.f = O;
        rm0Var.h = O2;
        c.q(rm0Var);
        c.s(ul.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(ul.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, n0f.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        gf0 gf0Var2 = new gf0(context);
        this.e = gf0Var2;
        gf0Var2.setRoundRadius(ul.M(8.0f));
        gf0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final aq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aq2 aq2Var = this.b;
                switch (b) {
                    case 0:
                        xp2 xp2Var = aq2Var.F;
                        if (xp2Var != null) {
                            long j = aq2Var.H;
                            zq2 zq2Var = ((ar2) xp2Var).h;
                            if (zq2Var != null) {
                                zq2Var.M(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xp2 xp2Var2 = aq2Var.F;
                        if (xp2Var2 != null) {
                            long j2 = aq2Var.H;
                            zq2 zq2Var2 = ((ar2) xp2Var2).h;
                            if (zq2Var2 != null) {
                                zq2Var2.M(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        xp2 xp2Var3 = aq2Var.F;
                        if (xp2Var3 != null) {
                            ((ar2) xp2Var3).g(aq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        xp2 xp2Var4 = aq2Var.F;
                        if (xp2Var4 != null) {
                            ((ar2) xp2Var4).g(aq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(gf0Var2, n0f.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final aq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aq2 aq2Var = this.b;
                switch (b) {
                    case 0:
                        xp2 xp2Var = aq2Var.F;
                        if (xp2Var != null) {
                            long j = aq2Var.H;
                            zq2 zq2Var = ((ar2) xp2Var).h;
                            if (zq2Var != null) {
                                zq2Var.M(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xp2 xp2Var2 = aq2Var.F;
                        if (xp2Var2 != null) {
                            long j2 = aq2Var.H;
                            zq2 zq2Var2 = ((ar2) xp2Var2).h;
                            if (zq2Var2 != null) {
                                zq2Var2.M(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        xp2 xp2Var3 = aq2Var.F;
                        if (xp2Var3 != null) {
                            ((ar2) xp2Var3).g(aq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        xp2 xp2Var4 = aq2Var.F;
                        if (xp2Var4 != null) {
                            ((ar2) xp2Var4).g(aq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = er8.m(linearLayout, textView3, n0f.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = ul.M(12.0f);
        int i2 = svb.D6;
        ShapeDrawable b0 = svb.b0(M, svb.r1(0.14f, svb.w0(i2, nvbVar)));
        mwb K = qwb.K(0.14f, i2);
        m.setBackground(b0);
        qwb.j(m, b0, K, null, nvbVar);
        m.setPadding(ul.M(4.0f), ul.M(1.0f), ul.M(8.0f), ul.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new ro2(2131231949, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fg6.M0(2131751857, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, n0f.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        g61 g61Var = new g61(nvbVar, context, true);
        this.r = g61Var;
        g61Var.setUseWrapContent(true);
        g61Var.setPadding(ul.M(15.0f), 0, ul.M(15.0f), 0);
        g61Var.f();
        g61Var.e();
        int i3 = svb.z6;
        g61Var.setColor(svb.r1(0.14f, svb.w0(i3, nvbVar)));
        g61Var.setTextColor(svb.x0(null, svb.G6, false));
        if (g61Var.getBackground() != null) {
            Drawable background = g61Var.getBackground();
            mwb K2 = qwb.K(0.14f, i3);
            g61Var.setBackground(background);
            qwb.j(g61Var, background, K2, null, nvbVar);
        }
        g61Var.i(fg6.M0(2131751562, null), false, true);
        g61Var.setOnClickListener(new View.OnClickListener(this) {
            public final aq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aq2 aq2Var = this.b;
                switch (b) {
                    case 0:
                        xp2 xp2Var = aq2Var.F;
                        if (xp2Var != null) {
                            long j = aq2Var.H;
                            zq2 zq2Var = ((ar2) xp2Var).h;
                            if (zq2Var != null) {
                                zq2Var.M(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xp2 xp2Var2 = aq2Var.F;
                        if (xp2Var2 != null) {
                            long j2 = aq2Var.H;
                            zq2 zq2Var2 = ((ar2) xp2Var2).h;
                            if (zq2Var2 != null) {
                                zq2Var2.M(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        xp2 xp2Var3 = aq2Var.F;
                        if (xp2Var3 != null) {
                            ((ar2) xp2Var3).g(aq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        xp2 xp2Var4 = aq2Var.F;
                        if (xp2Var4 != null) {
                            ((ar2) xp2Var4).g(aq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(g61Var, n0f.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        g61 g61Var2 = new g61(nvbVar, context, true);
        g61Var2.setUseWrapContent(true);
        g61Var2.setPadding(ul.M(15.0f), 0, ul.M(15.0f), 0);
        g61Var2.f();
        g61Var2.i(fg6.M0(2131754479, null), false, true);
        g61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final aq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aq2 aq2Var = this.b;
                switch (b) {
                    case 0:
                        xp2 xp2Var = aq2Var.F;
                        if (xp2Var != null) {
                            long j = aq2Var.H;
                            zq2 zq2Var = ((ar2) xp2Var).h;
                            if (zq2Var != null) {
                                zq2Var.M(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xp2 xp2Var2 = aq2Var.F;
                        if (xp2Var2 != null) {
                            long j2 = aq2Var.H;
                            zq2 zq2Var2 = ((ar2) xp2Var2).h;
                            if (zq2Var2 != null) {
                                zq2Var2.M(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        xp2 xp2Var3 = aq2Var.F;
                        if (xp2Var3 != null) {
                            ((ar2) xp2Var3).g(aq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        xp2 xp2Var4 = aq2Var.F;
                        if (xp2Var4 != null) {
                            ((ar2) xp2Var4).g(aq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(g61Var2, n0f.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, n0f.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, n0f.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = qwb.b;
        if (i != i2) {
            this.E = i2;
            try {
                g61 g61Var = this.r;
                if (g61Var != null) {
                    g61Var.setTextColor(svb.x0(null, svb.G6, false));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(ul.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, svb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        q35 q35Var;
        gf0 gf0Var;
        if (Build.VERSION.SDK_INT >= 31 && (q35Var = this.w) != null && view == (gf0Var = this.c)) {
            int M = ul.M(9.0f);
            int left = gf0Var.getLeft() - M;
            int top = gf0Var.getTop() - M;
            int M2 = ul.M(52.0f) + (M << 1);
            RecordingCanvas h = q35Var.h(M2, M2);
            h.translate(-left, -top);
            h.drawColor(svb.w0(svb.d6, this.a));
            h.save();
            float f = M2 / 2.0f;
            h.scale(1.125f, 1.125f, f, f);
            super.drawChild(h, view, j);
            h.restore();
            h.drawColor(536870912);
            q35Var.i();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(ul.M(9.0f) + left, ul.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.f.setTextColor(svb.w0(i, nvbVar));
        int i2 = svb.z6;
        this.h.setTextColor(svb.w0(i2, nvbVar));
        this.n.setTextColor(svb.w0(i2, nvbVar));
    }
}
