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
public final class ip2 extends FrameLayout implements vsb {
    public static final int I = 0;
    public int E;
    public fp2 F;
    public long G;
    public long H;
    public final ysb a;
    public final int b;
    public final ne0 c;
    public final TextView d;
    public final ne0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final o51 r;
    public final zn2 s;
    public final h25 w;
    public final ul0 x;
    public boolean y;

    public ip2(int i, ysb ysbVar, Context context) {
        super(context);
        wl0 wl0Var;
        this.E = aub.b;
        this.a = ysbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            h25 h25Var = new h25(null);
            this.w = h25Var;
            h25Var.m(gl.M(7.0f), hy.g());
            h25Var.n = true;
            wl0Var = new wl0(h25Var, h25Var, h25Var);
        } else {
            this.w = null;
            e25 e25Var = new e25();
            e25Var.a(-16777216);
            wl0Var = new wl0(e25Var, e25Var, e25Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(52.0f) / 2);
        addView(ne0Var, uxe.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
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
        frameLayout.addView(textView, uxe.e(-2, -1, 81));
        addView(frameLayout, uxe.n(14.33f, 52, 48, 11, 48, 0, 0));
        ul0 c = wl0Var.c(textView, null, false);
        zl0 zl0Var = new zl0(ysbVar);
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
        linearLayout.addView(textView2, uxe.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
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
        addView(ne0Var2, uxe.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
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
        TextView m = yo8.m(linearLayout, textView3, uxe.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = gl.M(12.0f);
        int i2 = ctb.D6;
        ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.14f, ctb.v0(i2, ysbVar)));
        wtb K = aub.K(0.14f, i2);
        m.setBackground(b0);
        aub.j(m, b0, K, null, ysbVar);
        m.setPadding(gl.M(4.0f), gl.M(1.0f), gl.M(8.0f), gl.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new zn2(2131231949, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ve6.M0(2131751856, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, uxe.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        o51 o51Var = new o51(ysbVar, context, true);
        this.r = o51Var;
        o51Var.setUseWrapContent(true);
        o51Var.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        o51Var.f();
        o51Var.e();
        int i3 = ctb.z6;
        o51Var.setColor(ctb.p1(0.14f, ctb.v0(i3, ysbVar)));
        o51Var.setTextColor(ctb.w0(null, ctb.G6, false));
        if (o51Var.getBackground() != null) {
            Drawable background = o51Var.getBackground();
            wtb K2 = aub.K(0.14f, i3);
            o51Var.setBackground(background);
            aub.j(o51Var, background, K2, null, ysbVar);
        }
        o51Var.i(ve6.M0(2131751561, null), false, true);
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
        linearLayout2.addView(o51Var, uxe.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        o51 o51Var2 = new o51(ysbVar, context, true);
        o51Var2.setUseWrapContent(true);
        o51Var2.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        o51Var2.f();
        o51Var2.i(ve6.M0(2131754479, null), false, true);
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
        linearLayout2.addView(o51Var2, uxe.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, uxe.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, uxe.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = aub.b;
        if (i != i2) {
            this.E = i2;
            try {
                o51 o51Var = this.r;
                if (o51Var != null) {
                    o51Var.setTextColor(ctb.w0(null, ctb.G6, false));
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(gl.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, ctb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h25 h25Var;
        ne0 ne0Var;
        if (Build.VERSION.SDK_INT >= 31 && (h25Var = this.w) != null && view == (ne0Var = this.c)) {
            int M = gl.M(9.0f);
            int left = ne0Var.getLeft() - M;
            int top = ne0Var.getTop() - M;
            int M2 = gl.M(52.0f) + (M << 1);
            RecordingCanvas i = h25Var.i(M2, M2);
            i.translate(-left, -top);
            i.drawColor(ctb.v0(ctb.d6, this.a));
            i.save();
            float f = M2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(536870912);
            h25Var.j();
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
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.f.setTextColor(ctb.v0(i, ysbVar));
        int i2 = ctb.z6;
        this.h.setTextColor(ctb.v0(i2, ysbVar));
        this.n.setTextColor(ctb.v0(i2, ysbVar));
    }
}
