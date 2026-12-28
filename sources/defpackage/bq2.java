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
public final class bq2 extends FrameLayout implements tie {
    public static final int L = 0;
    public int H;
    public yp2 I;
    public long J;
    public long K;
    public final wie a;
    public final int b;
    public final cg0 c;
    public final TextView d;
    public final cg0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final v61 r;
    public final so2 s;
    public final d75 w;
    public final in0 x;
    public boolean y;

    public bq2(int i, wie wieVar, Context context) {
        super(context);
        kn0 kn0Var;
        this.H = cke.b;
        this.a = wieVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            d75 d75Var = new d75(null);
            this.w = d75Var;
            d75Var.m(nm.M(7.0f), vz.g());
            d75Var.n = true;
            kn0Var = new kn0(d75Var, d75Var, d75Var);
        } else {
            this.w = null;
            z65 z65Var = new z65();
            z65Var.a(-16777216);
            kn0Var = new kn0(z65Var, z65Var, z65Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(52.0f) / 2);
        addView(cg0Var, nqh.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        so2 so2Var = new so2(2131231992, 0);
        this.s = so2Var;
        so2Var.r = nm.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(nm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(nm.M(1.0f), 0, nm.M(5.0f), 0);
        frameLayout.addView(textView, nqh.e(-2, -1, 81));
        addView(frameLayout, nqh.n(14.33f, 52, 48, 11, 48, 0, 0));
        in0 c = kn0Var.c(textView, null, false);
        nn0 nn0Var = new nn0(wieVar);
        nn0Var.e = new jz((byte) 24);
        nn0Var.f(1627389951, 1358954495);
        nn0Var.e(603979776, 603979776);
        nn0Var.d(0, 0);
        nn0Var.n = 0.0f;
        nn0Var.r = 0.0f;
        float O = nm.O(0.43f);
        float O2 = nm.O(0.43f);
        nn0Var.f = O;
        nn0Var.h = O2;
        c.q(nn0Var);
        c.s(nm.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, nqh.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        cg0 cg0Var2 = new cg0(context);
        this.e = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(8.0f));
        cg0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final bq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bq2 bq2Var = this.b;
                switch (b) {
                    case 0:
                        yp2 yp2Var = bq2Var.I;
                        if (yp2Var != null) {
                            long j = bq2Var.K;
                            ar2 ar2Var = ((br2) yp2Var).h;
                            if (ar2Var != null) {
                                ar2Var.A(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        yp2 yp2Var2 = bq2Var.I;
                        if (yp2Var2 != null) {
                            long j2 = bq2Var.K;
                            ar2 ar2Var2 = ((br2) yp2Var2).h;
                            if (ar2Var2 != null) {
                                ar2Var2.A(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        yp2 yp2Var3 = bq2Var.I;
                        if (yp2Var3 != null) {
                            ((br2) yp2Var3).g(bq2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        yp2 yp2Var4 = bq2Var.I;
                        if (yp2Var4 != null) {
                            ((br2) yp2Var4).g(bq2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(cg0Var2, nqh.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final bq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bq2 bq2Var = this.b;
                switch (b) {
                    case 0:
                        yp2 yp2Var = bq2Var.I;
                        if (yp2Var != null) {
                            long j = bq2Var.K;
                            ar2 ar2Var = ((br2) yp2Var).h;
                            if (ar2Var != null) {
                                ar2Var.A(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        yp2 yp2Var2 = bq2Var.I;
                        if (yp2Var2 != null) {
                            long j2 = bq2Var.K;
                            ar2 ar2Var2 = ((br2) yp2Var2).h;
                            if (ar2Var2 != null) {
                                ar2Var2.A(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        yp2 yp2Var3 = bq2Var.I;
                        if (yp2Var3 != null) {
                            ((br2) yp2Var3).g(bq2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        yp2 yp2Var4 = bq2Var.I;
                        if (yp2Var4 != null) {
                            ((br2) yp2Var4).g(bq2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView l = g59.l(linearLayout, textView3, nqh.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = l;
        l.setTextSize(1, 13.0f);
        int M = nm.M(12.0f);
        int i2 = aje.x6;
        ShapeDrawable Z = aje.Z(M, aje.q1(0.14f, aje.u0(i2, wieVar)));
        yje K = cke.K(0.14f, i2);
        l.setBackground(Z);
        cke.j(l, Z, K, null, wieVar);
        l.setPadding(nm.M(4.0f), nm.M(1.0f), nm.M(8.0f), nm.M(1.66f));
        l.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new so2(2131231955, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131751822, null));
        l.setText(spannableStringBuilder);
        l.setVisibility(8);
        linearLayout.addView(l, nqh.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        v61 v61Var = new v61(wieVar, context, true);
        this.r = v61Var;
        v61Var.setUseWrapContent(true);
        v61Var.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        v61Var.f();
        v61Var.e();
        int i3 = aje.t6;
        v61Var.setColor(aje.q1(0.14f, aje.u0(i3, wieVar)));
        v61Var.setTextColor(aje.v0(null, aje.A6, false));
        if (v61Var.getBackground() != null) {
            Drawable background = v61Var.getBackground();
            yje K2 = cke.K(0.14f, i3);
            v61Var.setBackground(background);
            cke.j(v61Var, background, K2, null, wieVar);
        }
        v61Var.i(ki6.M0(2131751527, null), false, true);
        v61Var.setOnClickListener(new View.OnClickListener(this) {
            public final bq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bq2 bq2Var = this.b;
                switch (b) {
                    case 0:
                        yp2 yp2Var = bq2Var.I;
                        if (yp2Var != null) {
                            long j = bq2Var.K;
                            ar2 ar2Var = ((br2) yp2Var).h;
                            if (ar2Var != null) {
                                ar2Var.A(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        yp2 yp2Var2 = bq2Var.I;
                        if (yp2Var2 != null) {
                            long j2 = bq2Var.K;
                            ar2 ar2Var2 = ((br2) yp2Var2).h;
                            if (ar2Var2 != null) {
                                ar2Var2.A(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        yp2 yp2Var3 = bq2Var.I;
                        if (yp2Var3 != null) {
                            ((br2) yp2Var3).g(bq2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        yp2 yp2Var4 = bq2Var.I;
                        if (yp2Var4 != null) {
                            ((br2) yp2Var4).g(bq2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(v61Var, nqh.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        v61 v61Var2 = new v61(wieVar, context, true);
        v61Var2.setUseWrapContent(true);
        v61Var2.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        v61Var2.f();
        v61Var2.i(ki6.M0(2131754479, null), false, true);
        v61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final bq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bq2 bq2Var = this.b;
                switch (b) {
                    case 0:
                        yp2 yp2Var = bq2Var.I;
                        if (yp2Var != null) {
                            long j = bq2Var.K;
                            ar2 ar2Var = ((br2) yp2Var).h;
                            if (ar2Var != null) {
                                ar2Var.A(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        yp2 yp2Var2 = bq2Var.I;
                        if (yp2Var2 != null) {
                            long j2 = bq2Var.K;
                            ar2 ar2Var2 = ((br2) yp2Var2).h;
                            if (ar2Var2 != null) {
                                ar2Var2.A(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        yp2 yp2Var3 = bq2Var.I;
                        if (yp2Var3 != null) {
                            ((br2) yp2Var3).g(bq2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        yp2 yp2Var4 = bq2Var.I;
                        if (yp2Var4 != null) {
                            ((br2) yp2Var4).g(bq2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(v61Var2, nqh.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, nqh.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, nqh.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = cke.b;
        if (i != i2) {
            this.H = i2;
            try {
                v61 v61Var = this.r;
                if (v61Var != null) {
                    v61Var.setTextColor(aje.v0(null, aje.A6, false));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(nm.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, aje.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d75 d75Var;
        cg0 cg0Var;
        if (Build.VERSION.SDK_INT >= 31 && (d75Var = this.w) != null && view == (cg0Var = this.c)) {
            int M = nm.M(9.0f);
            int left = cg0Var.getLeft() - M;
            int top = cg0Var.getTop() - M;
            int M2 = nm.M(52.0f) + (M << 1);
            RecordingCanvas i = d75Var.i(M2, M2);
            i.translate(-left, -top);
            i.drawColor(aje.u0(aje.X5, this.a));
            i.save();
            float f = M2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(536870912);
            d75Var.j();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(nm.M(9.0f) + left, nm.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        this.f.setTextColor(aje.u0(i, wieVar));
        int i2 = aje.t6;
        this.h.setTextColor(aje.u0(i2, wieVar));
        this.n.setTextColor(aje.u0(i2, wieVar));
    }
}
