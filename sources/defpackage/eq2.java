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
public final class eq2 extends FrameLayout implements bwb {
    public static final int I = 0;
    public int E;
    public bq2 F;
    public long G;
    public long H;
    public final ewb a;
    public final int b;
    public final lf0 c;
    public final TextView d;
    public final lf0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final l61 r;
    public final wo2 s;
    public final v45 w;
    public final rm0 x;
    public boolean y;

    public eq2(int i, ewb ewbVar, Context context) {
        super(context);
        tm0 tm0Var;
        this.E = hxb.b;
        this.a = ewbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            v45 v45Var = new v45(null);
            this.w = v45Var;
            v45Var.l(am.M(7.0f), ez.g());
            v45Var.n = true;
            tm0Var = new tm0(v45Var, v45Var, v45Var);
        } else {
            this.w = null;
            s45 s45Var = new s45();
            s45Var.a(-16777216);
            tm0Var = new tm0(s45Var, s45Var, s45Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(52.0f) / 2);
        addView(lf0Var, b1f.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        wo2 wo2Var = new wo2(2131231987, 0);
        this.s = wo2Var;
        wo2Var.r = am.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(am.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(am.M(1.0f), 0, am.M(5.0f), 0);
        frameLayout.addView(textView, b1f.e(-2, -1, 81));
        addView(frameLayout, b1f.n(14.33f, 52, 48, 11, 48, 0, 0));
        rm0 c = tm0Var.c(textView, null, false);
        xm0 xm0Var = new xm0(ewbVar);
        xm0Var.e = new f10((byte) 22);
        xm0Var.d(1627389951, 1358954495);
        xm0Var.c(603979776, 603979776);
        xm0Var.b(0, 0);
        xm0Var.n = 0.0f;
        xm0Var.r = 0.0f;
        float O = am.O(0.43f);
        float O2 = am.O(0.43f);
        xm0Var.f = O;
        xm0Var.h = O2;
        c.q(xm0Var);
        c.s(am.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(am.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, b1f.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        lf0 lf0Var2 = new lf0(context);
        this.e = lf0Var2;
        lf0Var2.setRoundRadius(am.M(8.0f));
        lf0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final eq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eq2 eq2Var = this.b;
                switch (b) {
                    case 0:
                        bq2 bq2Var = eq2Var.F;
                        if (bq2Var != null) {
                            long j = eq2Var.H;
                            dr2 dr2Var = ((er2) bq2Var).h;
                            if (dr2Var != null) {
                                dr2Var.J(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        bq2 bq2Var2 = eq2Var.F;
                        if (bq2Var2 != null) {
                            long j2 = eq2Var.H;
                            dr2 dr2Var2 = ((er2) bq2Var2).h;
                            if (dr2Var2 != null) {
                                dr2Var2.J(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        bq2 bq2Var3 = eq2Var.F;
                        if (bq2Var3 != null) {
                            ((er2) bq2Var3).g(eq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        bq2 bq2Var4 = eq2Var.F;
                        if (bq2Var4 != null) {
                            ((er2) bq2Var4).g(eq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(lf0Var2, b1f.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final eq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eq2 eq2Var = this.b;
                switch (b) {
                    case 0:
                        bq2 bq2Var = eq2Var.F;
                        if (bq2Var != null) {
                            long j = eq2Var.H;
                            dr2 dr2Var = ((er2) bq2Var).h;
                            if (dr2Var != null) {
                                dr2Var.J(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        bq2 bq2Var2 = eq2Var.F;
                        if (bq2Var2 != null) {
                            long j2 = eq2Var.H;
                            dr2 dr2Var2 = ((er2) bq2Var2).h;
                            if (dr2Var2 != null) {
                                dr2Var2.J(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        bq2 bq2Var3 = eq2Var.F;
                        if (bq2Var3 != null) {
                            ((er2) bq2Var3).g(eq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        bq2 bq2Var4 = eq2Var.F;
                        if (bq2Var4 != null) {
                            ((er2) bq2Var4).g(eq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = zr8.m(linearLayout, textView3, b1f.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = am.M(12.0f);
        int i2 = jwb.D6;
        ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.14f, jwb.w0(i2, ewbVar)));
        dxb K = hxb.K(0.14f, i2);
        m.setBackground(b0);
        hxb.j(m, b0, K, null, ewbVar);
        m.setPadding(am.M(4.0f), am.M(1.0f), am.M(8.0f), am.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new wo2(2131231950, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) jh6.M0(2131751858, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, b1f.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        l61 l61Var = new l61(ewbVar, context, true);
        this.r = l61Var;
        l61Var.setUseWrapContent(true);
        l61Var.setPadding(am.M(15.0f), 0, am.M(15.0f), 0);
        l61Var.f();
        l61Var.e();
        int i3 = jwb.z6;
        l61Var.setColor(jwb.r1(0.14f, jwb.w0(i3, ewbVar)));
        l61Var.setTextColor(jwb.x0(null, jwb.G6, false));
        if (l61Var.getBackground() != null) {
            Drawable background = l61Var.getBackground();
            dxb K2 = hxb.K(0.14f, i3);
            l61Var.setBackground(background);
            hxb.j(l61Var, background, K2, null, ewbVar);
        }
        l61Var.i(jh6.M0(2131751563, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final eq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eq2 eq2Var = this.b;
                switch (b) {
                    case 0:
                        bq2 bq2Var = eq2Var.F;
                        if (bq2Var != null) {
                            long j = eq2Var.H;
                            dr2 dr2Var = ((er2) bq2Var).h;
                            if (dr2Var != null) {
                                dr2Var.J(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        bq2 bq2Var2 = eq2Var.F;
                        if (bq2Var2 != null) {
                            long j2 = eq2Var.H;
                            dr2 dr2Var2 = ((er2) bq2Var2).h;
                            if (dr2Var2 != null) {
                                dr2Var2.J(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        bq2 bq2Var3 = eq2Var.F;
                        if (bq2Var3 != null) {
                            ((er2) bq2Var3).g(eq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        bq2 bq2Var4 = eq2Var.F;
                        if (bq2Var4 != null) {
                            ((er2) bq2Var4).g(eq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var, b1f.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        l61 l61Var2 = new l61(ewbVar, context, true);
        l61Var2.setUseWrapContent(true);
        l61Var2.setPadding(am.M(15.0f), 0, am.M(15.0f), 0);
        l61Var2.f();
        l61Var2.i(jh6.M0(2131754479, null), false, true);
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final eq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eq2 eq2Var = this.b;
                switch (b) {
                    case 0:
                        bq2 bq2Var = eq2Var.F;
                        if (bq2Var != null) {
                            long j = eq2Var.H;
                            dr2 dr2Var = ((er2) bq2Var).h;
                            if (dr2Var != null) {
                                dr2Var.J(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        bq2 bq2Var2 = eq2Var.F;
                        if (bq2Var2 != null) {
                            long j2 = eq2Var.H;
                            dr2 dr2Var2 = ((er2) bq2Var2).h;
                            if (dr2Var2 != null) {
                                dr2Var2.J(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        bq2 bq2Var3 = eq2Var.F;
                        if (bq2Var3 != null) {
                            ((er2) bq2Var3).g(eq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        bq2 bq2Var4 = eq2Var.F;
                        if (bq2Var4 != null) {
                            ((er2) bq2Var4).g(eq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var2, b1f.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, b1f.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, b1f.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = hxb.b;
        if (i != i2) {
            this.E = i2;
            try {
                l61 l61Var = this.r;
                if (l61Var != null) {
                    l61Var.setTextColor(jwb.x0(null, jwb.G6, false));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(am.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, jwb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v45 v45Var;
        lf0 lf0Var;
        if (Build.VERSION.SDK_INT >= 31 && (v45Var = this.w) != null && view == (lf0Var = this.c)) {
            int M = am.M(9.0f);
            int left = lf0Var.getLeft() - M;
            int top = lf0Var.getTop() - M;
            int M2 = am.M(52.0f) + (M << 1);
            RecordingCanvas h = v45Var.h(M2, M2);
            h.translate(-left, -top);
            h.drawColor(jwb.w0(jwb.d6, this.a));
            h.save();
            float f = M2 / 2.0f;
            h.scale(1.125f, 1.125f, f, f);
            super.drawChild(h, view, j);
            h.restore();
            h.drawColor(536870912);
            v45Var.i();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(am.M(9.0f) + left, am.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.f.setTextColor(jwb.w0(i, ewbVar));
        int i2 = jwb.z6;
        this.h.setTextColor(jwb.w0(i2, ewbVar));
        this.n.setTextColor(jwb.w0(i2, ewbVar));
    }
}
