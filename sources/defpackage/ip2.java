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
public final class ip2 extends FrameLayout implements xsb {
    public static final int I = 0;
    public int E;
    public fp2 F;
    public long G;
    public long H;
    public final atb a;
    public final int b;
    public final ne0 c;
    public final TextView d;
    public final ne0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final o51 r;
    public final zn2 s;
    public final g25 w;
    public final ul0 x;
    public boolean y;

    public ip2(int i, atb atbVar, Context context) {
        super(context);
        wl0 wl0Var;
        this.E = cub.b;
        this.a = atbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            g25 g25Var = new g25(null);
            this.w = g25Var;
            g25Var.m(gl.M(7.0f), hy.g());
            g25Var.n = true;
            wl0Var = new wl0(g25Var, g25Var, g25Var);
        } else {
            this.w = null;
            d25 d25Var = new d25();
            d25Var.a(-16777216);
            wl0Var = new wl0(d25Var, d25Var, d25Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(52.0f) / 2);
        addView(ne0Var, vxe.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        zn2 zn2Var = new zn2(2131231985, 0);
        this.s = zn2Var;
        zn2Var.r = gl.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(gl.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(gl.M(1.0f), 0, gl.M(5.0f), 0);
        frameLayout.addView(textView, vxe.e(-2, -1, 81));
        addView(frameLayout, vxe.n(14.33f, 52, 48, 11, 48, 0, 0));
        ul0 c = wl0Var.c(textView, null, false);
        zl0 zl0Var = new zl0(atbVar);
        zl0Var.e = new i00((byte) 22);
        zl0Var.f(1627389951, 1358954495);
        zl0Var.e(603979776, 603979776);
        zl0Var.d(0, 0);
        zl0Var.n = 0.0f;
        zl0Var.r = 0.0f;
        float O = gl.O(0.43f);
        float O2 = gl.O(0.43f);
        zl0Var.f = O;
        zl0Var.h = O2;
        c.q(zl0Var);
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
        linearLayout.addView(textView2, vxe.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        ne0 ne0Var2 = new ne0(context);
        this.e = ne0Var2;
        ne0Var2.setRoundRadius(gl.M(8.0f));
        ne0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ip2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ip2 ip2Var = this.b;
                switch (b) {
                    case 0:
                        fp2 fp2Var = ip2Var.F;
                        if (fp2Var != null) {
                            long j = ip2Var.H;
                            hq2 hq2Var = ((iq2) fp2Var).h;
                            if (hq2Var != null) {
                                hq2Var.c(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        fp2 fp2Var2 = ip2Var.F;
                        if (fp2Var2 != null) {
                            long j2 = ip2Var.H;
                            hq2 hq2Var2 = ((iq2) fp2Var2).h;
                            if (hq2Var2 != null) {
                                hq2Var2.c(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        fp2 fp2Var3 = ip2Var.F;
                        if (fp2Var3 != null) {
                            ((iq2) fp2Var3).g(ip2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        fp2 fp2Var4 = ip2Var.F;
                        if (fp2Var4 != null) {
                            ((iq2) fp2Var4).g(ip2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(ne0Var2, vxe.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ip2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ip2 ip2Var = this.b;
                switch (b) {
                    case 0:
                        fp2 fp2Var = ip2Var.F;
                        if (fp2Var != null) {
                            long j = ip2Var.H;
                            hq2 hq2Var = ((iq2) fp2Var).h;
                            if (hq2Var != null) {
                                hq2Var.c(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        fp2 fp2Var2 = ip2Var.F;
                        if (fp2Var2 != null) {
                            long j2 = ip2Var.H;
                            hq2 hq2Var2 = ((iq2) fp2Var2).h;
                            if (hq2Var2 != null) {
                                hq2Var2.c(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        fp2 fp2Var3 = ip2Var.F;
                        if (fp2Var3 != null) {
                            ((iq2) fp2Var3).g(ip2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        fp2 fp2Var4 = ip2Var.F;
                        if (fp2Var4 != null) {
                            ((iq2) fp2Var4).g(ip2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = zo8.m(linearLayout, textView3, vxe.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = gl.M(12.0f);
        int i2 = etb.D6;
        ShapeDrawable b0 = etb.b0(M, etb.p1(0.14f, etb.v0(i2, atbVar)));
        ytb K = cub.K(0.14f, i2);
        m.setBackground(b0);
        cub.j(m, b0, K, null, atbVar);
        m.setPadding(gl.M(4.0f), gl.M(1.0f), gl.M(8.0f), gl.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new zn2(2131231949, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ue6.M0(2131751856, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, vxe.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        o51 o51Var = new o51(atbVar, context, true);
        this.r = o51Var;
        o51Var.setUseWrapContent(true);
        o51Var.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        o51Var.f();
        o51Var.e();
        int i3 = etb.z6;
        o51Var.setColor(etb.p1(0.14f, etb.v0(i3, atbVar)));
        o51Var.setTextColor(etb.w0(null, etb.G6, false));
        if (o51Var.getBackground() != null) {
            Drawable background = o51Var.getBackground();
            ytb K2 = cub.K(0.14f, i3);
            o51Var.setBackground(background);
            cub.j(o51Var, background, K2, null, atbVar);
        }
        o51Var.i(ue6.M0(2131751561, null), false, true);
        o51Var.setOnClickListener(new View.OnClickListener(this) {
            public final ip2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ip2 ip2Var = this.b;
                switch (b) {
                    case 0:
                        fp2 fp2Var = ip2Var.F;
                        if (fp2Var != null) {
                            long j = ip2Var.H;
                            hq2 hq2Var = ((iq2) fp2Var).h;
                            if (hq2Var != null) {
                                hq2Var.c(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        fp2 fp2Var2 = ip2Var.F;
                        if (fp2Var2 != null) {
                            long j2 = ip2Var.H;
                            hq2 hq2Var2 = ((iq2) fp2Var2).h;
                            if (hq2Var2 != null) {
                                hq2Var2.c(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        fp2 fp2Var3 = ip2Var.F;
                        if (fp2Var3 != null) {
                            ((iq2) fp2Var3).g(ip2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        fp2 fp2Var4 = ip2Var.F;
                        if (fp2Var4 != null) {
                            ((iq2) fp2Var4).g(ip2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o51Var, vxe.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        o51 o51Var2 = new o51(atbVar, context, true);
        o51Var2.setUseWrapContent(true);
        o51Var2.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        o51Var2.f();
        o51Var2.i(ue6.M0(2131754479, null), false, true);
        o51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ip2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ip2 ip2Var = this.b;
                switch (b) {
                    case 0:
                        fp2 fp2Var = ip2Var.F;
                        if (fp2Var != null) {
                            long j = ip2Var.H;
                            hq2 hq2Var = ((iq2) fp2Var).h;
                            if (hq2Var != null) {
                                hq2Var.c(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        fp2 fp2Var2 = ip2Var.F;
                        if (fp2Var2 != null) {
                            long j2 = ip2Var.H;
                            hq2 hq2Var2 = ((iq2) fp2Var2).h;
                            if (hq2Var2 != null) {
                                hq2Var2.c(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        fp2 fp2Var3 = ip2Var.F;
                        if (fp2Var3 != null) {
                            ((iq2) fp2Var3).g(ip2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        fp2 fp2Var4 = ip2Var.F;
                        if (fp2Var4 != null) {
                            ((iq2) fp2Var4).g(ip2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o51Var2, vxe.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, vxe.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, vxe.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = cub.b;
        if (i != i2) {
            this.E = i2;
            try {
                o51 o51Var = this.r;
                if (o51Var != null) {
                    o51Var.setTextColor(etb.w0(null, etb.G6, false));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(gl.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, etb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        g25 g25Var;
        ne0 ne0Var;
        if (Build.VERSION.SDK_INT >= 31 && (g25Var = this.w) != null && view == (ne0Var = this.c)) {
            int M = gl.M(9.0f);
            int left = ne0Var.getLeft() - M;
            int top = ne0Var.getTop() - M;
            int M2 = gl.M(52.0f) + (M << 1);
            RecordingCanvas i = g25Var.i(M2, M2);
            i.translate(-left, -top);
            i.drawColor(etb.v0(etb.d6, this.a));
            i.save();
            float f = M2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(536870912);
            g25Var.j();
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
        int i = etb.G6;
        atb atbVar = this.a;
        this.f.setTextColor(etb.v0(i, atbVar));
        int i2 = etb.z6;
        this.h.setTextColor(etb.v0(i2, atbVar));
        this.n.setTextColor(etb.v0(i2, atbVar));
    }
}
