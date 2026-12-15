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
public final class qq2 extends FrameLayout implements vxb {
    public static final int I = 0;
    public int E;
    public nq2 F;
    public long G;
    public long H;
    public final yxb a;
    public final int b;
    public final mf0 c;
    public final TextView d;
    public final mf0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final o61 r;
    public final ip2 s;
    public final m55 w;
    public final rm0 x;
    public boolean y;

    public qq2(int i, yxb yxbVar, Context context) {
        super(context);
        tm0 tm0Var;
        this.E = ezb.b;
        this.a = yxbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            m55 m55Var = new m55(null);
            this.w = m55Var;
            m55Var.l(bm.M(7.0f), fz.g());
            m55Var.n = true;
            tm0Var = new tm0(m55Var, m55Var, m55Var);
        } else {
            this.w = null;
            i55 i55Var = new i55();
            i55Var.a(-16777216);
            tm0Var = new tm0(i55Var, i55Var, i55Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(52.0f) / 2);
        addView(mf0Var, h3f.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        ip2 ip2Var = new ip2(2131231987, 0);
        this.s = ip2Var;
        ip2Var.r = bm.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(bm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(bm.M(1.0f), 0, bm.M(5.0f), 0);
        frameLayout.addView(textView, h3f.e(-2, -1, 81));
        addView(frameLayout, h3f.n(14.33f, 52, 48, 11, 48, 0, 0));
        rm0 c = tm0Var.c(textView, null, false);
        xm0 xm0Var = new xm0(yxbVar);
        xm0Var.e = new g10((byte) 22);
        xm0Var.d(1627389951, 1358954495);
        xm0Var.c(603979776, 603979776);
        xm0Var.b(0, 0);
        xm0Var.n = 0.0f;
        xm0Var.r = 0.0f;
        float O = bm.O(0.43f);
        float O2 = bm.O(0.43f);
        xm0Var.f = O;
        xm0Var.h = O2;
        c.q(xm0Var);
        c.s(bm.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, h3f.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        mf0 mf0Var2 = new mf0(context);
        this.e = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(8.0f));
        mf0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final qq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qq2 qq2Var = this.b;
                switch (b) {
                    case 0:
                        nq2 nq2Var = qq2Var.F;
                        if (nq2Var != null) {
                            long j = qq2Var.H;
                            pr2 pr2Var = ((qr2) nq2Var).h;
                            if (pr2Var != null) {
                                pr2Var.i0(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        nq2 nq2Var2 = qq2Var.F;
                        if (nq2Var2 != null) {
                            long j2 = qq2Var.H;
                            pr2 pr2Var2 = ((qr2) nq2Var2).h;
                            if (pr2Var2 != null) {
                                pr2Var2.i0(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        nq2 nq2Var3 = qq2Var.F;
                        if (nq2Var3 != null) {
                            ((qr2) nq2Var3).g(qq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        nq2 nq2Var4 = qq2Var.F;
                        if (nq2Var4 != null) {
                            ((qr2) nq2Var4).g(qq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(mf0Var2, h3f.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final qq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qq2 qq2Var = this.b;
                switch (b) {
                    case 0:
                        nq2 nq2Var = qq2Var.F;
                        if (nq2Var != null) {
                            long j = qq2Var.H;
                            pr2 pr2Var = ((qr2) nq2Var).h;
                            if (pr2Var != null) {
                                pr2Var.i0(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        nq2 nq2Var2 = qq2Var.F;
                        if (nq2Var2 != null) {
                            long j2 = qq2Var.H;
                            pr2 pr2Var2 = ((qr2) nq2Var2).h;
                            if (pr2Var2 != null) {
                                pr2Var2.i0(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        nq2 nq2Var3 = qq2Var.F;
                        if (nq2Var3 != null) {
                            ((qr2) nq2Var3).g(qq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        nq2 nq2Var4 = qq2Var.F;
                        if (nq2Var4 != null) {
                            ((qr2) nq2Var4).g(qq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = ct8.m(linearLayout, textView3, h3f.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = bm.M(12.0f);
        int i2 = cyb.x6;
        ShapeDrawable Y = cyb.Y(M, cyb.p1(0.14f, cyb.u0(i2, yxbVar)));
        azb K = ezb.K(0.14f, i2);
        m.setBackground(Y);
        ezb.j(m, Y, K, null, yxbVar);
        m.setPadding(bm.M(4.0f), bm.M(1.0f), bm.M(8.0f), bm.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new ip2(2131231950, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) hi6.M0(2131751858, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, h3f.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        o61 o61Var = new o61(yxbVar, context, true);
        this.r = o61Var;
        o61Var.setUseWrapContent(true);
        o61Var.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        o61Var.f();
        o61Var.e();
        int i3 = cyb.t6;
        o61Var.setColor(cyb.p1(0.14f, cyb.u0(i3, yxbVar)));
        o61Var.setTextColor(cyb.v0(null, cyb.A6, false));
        if (o61Var.getBackground() != null) {
            Drawable background = o61Var.getBackground();
            azb K2 = ezb.K(0.14f, i3);
            o61Var.setBackground(background);
            ezb.j(o61Var, background, K2, null, yxbVar);
        }
        o61Var.i(hi6.M0(2131751563, null), false, true);
        o61Var.setOnClickListener(new View.OnClickListener(this) {
            public final qq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qq2 qq2Var = this.b;
                switch (b) {
                    case 0:
                        nq2 nq2Var = qq2Var.F;
                        if (nq2Var != null) {
                            long j = qq2Var.H;
                            pr2 pr2Var = ((qr2) nq2Var).h;
                            if (pr2Var != null) {
                                pr2Var.i0(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        nq2 nq2Var2 = qq2Var.F;
                        if (nq2Var2 != null) {
                            long j2 = qq2Var.H;
                            pr2 pr2Var2 = ((qr2) nq2Var2).h;
                            if (pr2Var2 != null) {
                                pr2Var2.i0(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        nq2 nq2Var3 = qq2Var.F;
                        if (nq2Var3 != null) {
                            ((qr2) nq2Var3).g(qq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        nq2 nq2Var4 = qq2Var.F;
                        if (nq2Var4 != null) {
                            ((qr2) nq2Var4).g(qq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o61Var, h3f.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        o61 o61Var2 = new o61(yxbVar, context, true);
        o61Var2.setUseWrapContent(true);
        o61Var2.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        o61Var2.f();
        o61Var2.i(hi6.M0(2131754479, null), false, true);
        o61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final qq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qq2 qq2Var = this.b;
                switch (b) {
                    case 0:
                        nq2 nq2Var = qq2Var.F;
                        if (nq2Var != null) {
                            long j = qq2Var.H;
                            pr2 pr2Var = ((qr2) nq2Var).h;
                            if (pr2Var != null) {
                                pr2Var.i0(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        nq2 nq2Var2 = qq2Var.F;
                        if (nq2Var2 != null) {
                            long j2 = qq2Var.H;
                            pr2 pr2Var2 = ((qr2) nq2Var2).h;
                            if (pr2Var2 != null) {
                                pr2Var2.i0(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        nq2 nq2Var3 = qq2Var.F;
                        if (nq2Var3 != null) {
                            ((qr2) nq2Var3).g(qq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        nq2 nq2Var4 = qq2Var.F;
                        if (nq2Var4 != null) {
                            ((qr2) nq2Var4).g(qq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o61Var2, h3f.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, h3f.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, h3f.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = ezb.b;
        if (i != i2) {
            this.E = i2;
            try {
                o61 o61Var = this.r;
                if (o61Var != null) {
                    o61Var.setTextColor(cyb.v0(null, cyb.A6, false));
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(bm.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, cyb.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m55 m55Var;
        mf0 mf0Var;
        if (Build.VERSION.SDK_INT >= 31 && (m55Var = this.w) != null && view == (mf0Var = this.c)) {
            int M = bm.M(9.0f);
            int left = mf0Var.getLeft() - M;
            int top = mf0Var.getTop() - M;
            int M2 = bm.M(52.0f) + (M << 1);
            RecordingCanvas h = m55Var.h(M2, M2);
            h.translate(-left, -top);
            h.drawColor(cyb.u0(cyb.X5, this.a));
            h.save();
            float f = M2 / 2.0f;
            h.scale(1.125f, 1.125f, f, f);
            super.drawChild(h, view, j);
            h.restore();
            h.drawColor(536870912);
            m55Var.i();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(bm.M(9.0f) + left, bm.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.f.setTextColor(cyb.u0(i, yxbVar));
        int i2 = cyb.t6;
        this.h.setTextColor(cyb.u0(i2, yxbVar));
        this.n.setTextColor(cyb.u0(i2, yxbVar));
    }
}
