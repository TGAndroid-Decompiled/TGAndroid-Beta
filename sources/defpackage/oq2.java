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
public final class oq2 extends FrameLayout implements h0c {
    public static final int I = 0;
    public int E;
    public lq2 F;
    public long G;
    public long H;
    public final k0c a;
    public final int b;
    public final mf0 c;
    public final TextView d;
    public final mf0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final l61 r;
    public final gp2 s;
    public final y55 w;
    public final qm0 x;
    public boolean y;

    public oq2(int i, k0c k0cVar, Context context) {
        super(context);
        sm0 sm0Var;
        this.E = r1c.b;
        this.a = k0cVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            y55 y55Var = new y55(null);
            this.w = y55Var;
            y55Var.n(bm.M(7.0f), fz.g());
            y55Var.n = true;
            sm0Var = new sm0(y55Var, y55Var, y55Var);
        } else {
            this.w = null;
            u55 u55Var = new u55();
            u55Var.a(-16777216);
            sm0Var = new sm0(u55Var, u55Var, u55Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(52.0f) / 2);
        addView(mf0Var, n6f.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        gp2 gp2Var = new gp2(2131231991, 0);
        this.s = gp2Var;
        gp2Var.r = bm.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(bm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(bm.M(1.0f), 0, bm.M(5.0f), 0);
        frameLayout.addView(textView, n6f.e(-2, -1, 81));
        addView(frameLayout, n6f.n(14.33f, 52, 48, 11, 48, 0, 0));
        qm0 c = sm0Var.c(textView, null, false);
        vm0 vm0Var = new vm0(k0cVar);
        vm0Var.e = new sz((byte) 22);
        vm0Var.f(1627389951, 1358954495);
        vm0Var.e(603979776, 603979776);
        vm0Var.d(0, 0);
        vm0Var.n = 0.0f;
        vm0Var.r = 0.0f;
        float O = bm.O(0.43f);
        float O2 = bm.O(0.43f);
        vm0Var.f = O;
        vm0Var.h = O2;
        c.q(vm0Var);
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
        linearLayout.addView(textView2, n6f.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        mf0 mf0Var2 = new mf0(context);
        this.e = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(8.0f));
        mf0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final oq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oq2 oq2Var = this.b;
                switch (b) {
                    case 0:
                        lq2 lq2Var = oq2Var.F;
                        if (lq2Var != null) {
                            long j = oq2Var.H;
                            nr2 nr2Var = ((or2) lq2Var).h;
                            if (nr2Var != null) {
                                nr2Var.u(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        lq2 lq2Var2 = oq2Var.F;
                        if (lq2Var2 != null) {
                            long j2 = oq2Var.H;
                            nr2 nr2Var2 = ((or2) lq2Var2).h;
                            if (nr2Var2 != null) {
                                nr2Var2.u(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lq2 lq2Var3 = oq2Var.F;
                        if (lq2Var3 != null) {
                            ((or2) lq2Var3).g(oq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        lq2 lq2Var4 = oq2Var.F;
                        if (lq2Var4 != null) {
                            ((or2) lq2Var4).g(oq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(mf0Var2, n6f.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final oq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oq2 oq2Var = this.b;
                switch (b) {
                    case 0:
                        lq2 lq2Var = oq2Var.F;
                        if (lq2Var != null) {
                            long j = oq2Var.H;
                            nr2 nr2Var = ((or2) lq2Var).h;
                            if (nr2Var != null) {
                                nr2Var.u(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        lq2 lq2Var2 = oq2Var.F;
                        if (lq2Var2 != null) {
                            long j2 = oq2Var.H;
                            nr2 nr2Var2 = ((or2) lq2Var2).h;
                            if (nr2Var2 != null) {
                                nr2Var2.u(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lq2 lq2Var3 = oq2Var.F;
                        if (lq2Var3 != null) {
                            ((or2) lq2Var3).g(oq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        lq2 lq2Var4 = oq2Var.F;
                        if (lq2Var4 != null) {
                            ((or2) lq2Var4).g(oq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView j = nu9.j(linearLayout, textView3, n6f.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = j;
        j.setTextSize(1, 13.0f);
        int M = bm.M(12.0f);
        int i2 = p0c.x6;
        ShapeDrawable Z = p0c.Z(M, p0c.p1(0.14f, p0c.u0(i2, k0cVar)));
        n1c K = r1c.K(0.14f, i2);
        j.setBackground(Z);
        r1c.j(j, Z, K, null, k0cVar);
        j.setPadding(bm.M(4.0f), bm.M(1.0f), bm.M(8.0f), bm.M(1.66f));
        j.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new gp2(2131231954, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131751855, null));
        j.setText(spannableStringBuilder);
        j.setVisibility(8);
        linearLayout.addView(j, n6f.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        l61 l61Var = new l61(k0cVar, context, true);
        this.r = l61Var;
        l61Var.setUseWrapContent(true);
        l61Var.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        l61Var.f();
        l61Var.e();
        int i3 = p0c.t6;
        l61Var.setColor(p0c.p1(0.14f, p0c.u0(i3, k0cVar)));
        l61Var.setTextColor(p0c.v0(null, p0c.A6, false));
        if (l61Var.getBackground() != null) {
            Drawable background = l61Var.getBackground();
            n1c K2 = r1c.K(0.14f, i3);
            l61Var.setBackground(background);
            r1c.j(l61Var, background, K2, null, k0cVar);
        }
        l61Var.i(wi6.M0(2131751560, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final oq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oq2 oq2Var = this.b;
                switch (b) {
                    case 0:
                        lq2 lq2Var = oq2Var.F;
                        if (lq2Var != null) {
                            long j2 = oq2Var.H;
                            nr2 nr2Var = ((or2) lq2Var).h;
                            if (nr2Var != null) {
                                nr2Var.u(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        lq2 lq2Var2 = oq2Var.F;
                        if (lq2Var2 != null) {
                            long j22 = oq2Var.H;
                            nr2 nr2Var2 = ((or2) lq2Var2).h;
                            if (nr2Var2 != null) {
                                nr2Var2.u(j22);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lq2 lq2Var3 = oq2Var.F;
                        if (lq2Var3 != null) {
                            ((or2) lq2Var3).g(oq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        lq2 lq2Var4 = oq2Var.F;
                        if (lq2Var4 != null) {
                            ((or2) lq2Var4).g(oq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var, n6f.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        l61 l61Var2 = new l61(k0cVar, context, true);
        l61Var2.setUseWrapContent(true);
        l61Var2.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        l61Var2.f();
        l61Var2.i(wi6.M0(2131754479, null), false, true);
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final oq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oq2 oq2Var = this.b;
                switch (b) {
                    case 0:
                        lq2 lq2Var = oq2Var.F;
                        if (lq2Var != null) {
                            long j2 = oq2Var.H;
                            nr2 nr2Var = ((or2) lq2Var).h;
                            if (nr2Var != null) {
                                nr2Var.u(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        lq2 lq2Var2 = oq2Var.F;
                        if (lq2Var2 != null) {
                            long j22 = oq2Var.H;
                            nr2 nr2Var2 = ((or2) lq2Var2).h;
                            if (nr2Var2 != null) {
                                nr2Var2.u(j22);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lq2 lq2Var3 = oq2Var.F;
                        if (lq2Var3 != null) {
                            ((or2) lq2Var3).g(oq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        lq2 lq2Var4 = oq2Var.F;
                        if (lq2Var4 != null) {
                            ((or2) lq2Var4).g(oq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var2, n6f.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, n6f.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, n6f.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = r1c.b;
        if (i != i2) {
            this.E = i2;
            try {
                l61 l61Var = this.r;
                if (l61Var != null) {
                    l61Var.setTextColor(p0c.v0(null, p0c.A6, false));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(bm.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, p0c.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y55 y55Var;
        mf0 mf0Var;
        if (Build.VERSION.SDK_INT >= 31 && (y55Var = this.w) != null && view == (mf0Var = this.c)) {
            int M = bm.M(9.0f);
            int left = mf0Var.getLeft() - M;
            int top = mf0Var.getTop() - M;
            int M2 = bm.M(52.0f) + (M << 1);
            RecordingCanvas j2 = y55Var.j(M2, M2);
            j2.translate(-left, -top);
            j2.drawColor(p0c.u0(p0c.X5, this.a));
            j2.save();
            float f = M2 / 2.0f;
            j2.scale(1.125f, 1.125f, f, f);
            super.drawChild(j2, view, j);
            j2.restore();
            j2.drawColor(536870912);
            y55Var.k();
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
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.f.setTextColor(p0c.u0(i, k0cVar));
        int i2 = p0c.t6;
        this.h.setTextColor(p0c.u0(i2, k0cVar));
        this.n.setTextColor(p0c.u0(i2, k0cVar));
    }
}
