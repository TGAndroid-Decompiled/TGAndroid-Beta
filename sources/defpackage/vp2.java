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
public final class vp2 extends FrameLayout implements otb {
    public static final int I = 0;
    public int E;
    public sp2 F;
    public long G;
    public long H;
    public final rtb a;
    public final int b;
    public final af0 c;
    public final TextView d;
    public final af0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final a61 r;
    public final mo2 s;
    public final a35 w;
    public final gm0 x;
    public boolean y;

    public vp2(int i, rtb rtbVar, Context context) {
        super(context);
        im0 im0Var;
        this.E = uub.b;
        this.a = rtbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            a35 a35Var = new a35(null);
            this.w = a35Var;
            a35Var.m(ol.M(7.0f), uy.g());
            a35Var.n = true;
            im0Var = new im0(a35Var, a35Var, a35Var);
        } else {
            this.w = null;
            x25 x25Var = new x25();
            x25Var.a(-16777216);
            im0Var = new im0(x25Var, x25Var, x25Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(52.0f) / 2);
        addView(af0Var, sye.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        mo2 mo2Var = new mo2(2131231985, 0);
        this.s = mo2Var;
        mo2Var.r = ol.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(ol.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(ol.M(1.0f), 0, ol.M(5.0f), 0);
        frameLayout.addView(textView, sye.e(-2, -1, 81));
        addView(frameLayout, sye.n(14.33f, 52, 48, 11, 48, 0, 0));
        gm0 c = im0Var.c(textView, null, false);
        lm0 lm0Var = new lm0(rtbVar);
        lm0Var.e = new v00((byte) 22);
        lm0Var.f(1627389951, 1358954495);
        lm0Var.e(603979776, 603979776);
        lm0Var.d(0, 0);
        lm0Var.n = 0.0f;
        lm0Var.r = 0.0f;
        float O = ol.O(0.43f);
        float O2 = ol.O(0.43f);
        lm0Var.f = O;
        lm0Var.h = O2;
        c.q(lm0Var);
        c.s(ol.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(ol.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, sye.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        af0 af0Var2 = new af0(context);
        this.e = af0Var2;
        af0Var2.setRoundRadius(ol.M(8.0f));
        af0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final vp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vp2 vp2Var = this.b;
                switch (b) {
                    case 0:
                        sp2 sp2Var = vp2Var.F;
                        if (sp2Var != null) {
                            long j = vp2Var.H;
                            uq2 uq2Var = ((vq2) sp2Var).h;
                            if (uq2Var != null) {
                                uq2Var.E(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sp2 sp2Var2 = vp2Var.F;
                        if (sp2Var2 != null) {
                            long j2 = vp2Var.H;
                            uq2 uq2Var2 = ((vq2) sp2Var2).h;
                            if (uq2Var2 != null) {
                                uq2Var2.E(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        sp2 sp2Var3 = vp2Var.F;
                        if (sp2Var3 != null) {
                            ((vq2) sp2Var3).g(vp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        sp2 sp2Var4 = vp2Var.F;
                        if (sp2Var4 != null) {
                            ((vq2) sp2Var4).g(vp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(af0Var2, sye.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final vp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vp2 vp2Var = this.b;
                switch (b) {
                    case 0:
                        sp2 sp2Var = vp2Var.F;
                        if (sp2Var != null) {
                            long j = vp2Var.H;
                            uq2 uq2Var = ((vq2) sp2Var).h;
                            if (uq2Var != null) {
                                uq2Var.E(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sp2 sp2Var2 = vp2Var.F;
                        if (sp2Var2 != null) {
                            long j2 = vp2Var.H;
                            uq2 uq2Var2 = ((vq2) sp2Var2).h;
                            if (uq2Var2 != null) {
                                uq2Var2.E(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        sp2 sp2Var3 = vp2Var.F;
                        if (sp2Var3 != null) {
                            ((vq2) sp2Var3).g(vp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        sp2 sp2Var4 = vp2Var.F;
                        if (sp2Var4 != null) {
                            ((vq2) sp2Var4).g(vp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = np8.m(linearLayout, textView3, sye.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = ol.M(12.0f);
        int i2 = wtb.D6;
        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.14f, wtb.v0(i2, rtbVar)));
        qub K = uub.K(0.14f, i2);
        m.setBackground(b0);
        uub.j(m, b0, K, null, rtbVar);
        m.setPadding(ol.M(4.0f), ol.M(1.0f), ol.M(8.0f), ol.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new mo2(2131231949, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) of6.M0(2131751856, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, sye.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        a61 a61Var = new a61(rtbVar, context, true);
        this.r = a61Var;
        a61Var.setUseWrapContent(true);
        a61Var.setPadding(ol.M(15.0f), 0, ol.M(15.0f), 0);
        a61Var.f();
        a61Var.e();
        int i3 = wtb.z6;
        a61Var.setColor(wtb.p1(0.14f, wtb.v0(i3, rtbVar)));
        a61Var.setTextColor(wtb.w0(null, wtb.G6, false));
        if (a61Var.getBackground() != null) {
            Drawable background = a61Var.getBackground();
            qub K2 = uub.K(0.14f, i3);
            a61Var.setBackground(background);
            uub.j(a61Var, background, K2, null, rtbVar);
        }
        a61Var.i(of6.M0(2131751561, null), false, true);
        a61Var.setOnClickListener(new View.OnClickListener(this) {
            public final vp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vp2 vp2Var = this.b;
                switch (b) {
                    case 0:
                        sp2 sp2Var = vp2Var.F;
                        if (sp2Var != null) {
                            long j = vp2Var.H;
                            uq2 uq2Var = ((vq2) sp2Var).h;
                            if (uq2Var != null) {
                                uq2Var.E(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sp2 sp2Var2 = vp2Var.F;
                        if (sp2Var2 != null) {
                            long j2 = vp2Var.H;
                            uq2 uq2Var2 = ((vq2) sp2Var2).h;
                            if (uq2Var2 != null) {
                                uq2Var2.E(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        sp2 sp2Var3 = vp2Var.F;
                        if (sp2Var3 != null) {
                            ((vq2) sp2Var3).g(vp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        sp2 sp2Var4 = vp2Var.F;
                        if (sp2Var4 != null) {
                            ((vq2) sp2Var4).g(vp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(a61Var, sye.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        a61 a61Var2 = new a61(rtbVar, context, true);
        a61Var2.setUseWrapContent(true);
        a61Var2.setPadding(ol.M(15.0f), 0, ol.M(15.0f), 0);
        a61Var2.f();
        a61Var2.i(of6.M0(2131754479, null), false, true);
        a61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final vp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vp2 vp2Var = this.b;
                switch (b) {
                    case 0:
                        sp2 sp2Var = vp2Var.F;
                        if (sp2Var != null) {
                            long j = vp2Var.H;
                            uq2 uq2Var = ((vq2) sp2Var).h;
                            if (uq2Var != null) {
                                uq2Var.E(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sp2 sp2Var2 = vp2Var.F;
                        if (sp2Var2 != null) {
                            long j2 = vp2Var.H;
                            uq2 uq2Var2 = ((vq2) sp2Var2).h;
                            if (uq2Var2 != null) {
                                uq2Var2.E(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        sp2 sp2Var3 = vp2Var.F;
                        if (sp2Var3 != null) {
                            ((vq2) sp2Var3).g(vp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        sp2 sp2Var4 = vp2Var.F;
                        if (sp2Var4 != null) {
                            ((vq2) sp2Var4).g(vp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(a61Var2, sye.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, sye.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, sye.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = uub.b;
        if (i != i2) {
            this.E = i2;
            try {
                a61 a61Var = this.r;
                if (a61Var != null) {
                    a61Var.setTextColor(wtb.w0(null, wtb.G6, false));
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(ol.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, wtb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a35 a35Var;
        af0 af0Var;
        if (Build.VERSION.SDK_INT >= 31 && (a35Var = this.w) != null && view == (af0Var = this.c)) {
            int M = ol.M(9.0f);
            int left = af0Var.getLeft() - M;
            int top = af0Var.getTop() - M;
            int M2 = ol.M(52.0f) + (M << 1);
            RecordingCanvas i = a35Var.i(M2, M2);
            i.translate(-left, -top);
            i.drawColor(wtb.v0(wtb.d6, this.a));
            i.save();
            float f = M2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(536870912);
            a35Var.j();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(ol.M(9.0f) + left, ol.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = wtb.G6;
        rtb rtbVar = this.a;
        this.f.setTextColor(wtb.v0(i, rtbVar));
        int i2 = wtb.z6;
        this.h.setTextColor(wtb.v0(i2, rtbVar));
        this.n.setTextColor(wtb.v0(i2, rtbVar));
    }
}
