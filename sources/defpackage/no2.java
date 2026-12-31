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
public final class no2 extends FrameLayout implements tue {
    public static final int L = 0;
    public int H;
    public np2 I;
    public long J;
    public long K;
    public final wue a;
    public final int b;
    public final wf0 c;
    public final TextView d;
    public final wf0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final k61 r;
    public final fn2 s;
    public final k45 w;
    public final cn0 x;
    public boolean y;

    public no2(int i, wue wueVar, Context context) {
        super(context);
        en0 en0Var;
        this.H = bwe.b;
        this.a = wueVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            k45 k45Var = new k45(null);
            this.w = k45Var;
            k45Var.n(pm.M(7.0f), rz.g());
            k45Var.n = true;
            en0Var = new en0(k45Var, k45Var, k45Var);
        } else {
            this.w = null;
            g45 g45Var = new g45();
            g45Var.a(-16777216);
            en0Var = new en0(g45Var, g45Var, g45Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(52.0f) / 2);
        addView(wf0Var, g2i.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        fn2 fn2Var = new fn2(2131231992, 0);
        this.s = fn2Var;
        fn2Var.r = pm.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(pm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(pm.M(1.0f), 0, pm.M(5.0f), 0);
        frameLayout.addView(textView, g2i.e(-2, -1, 81));
        addView(frameLayout, g2i.n(14.33f, 52, 48, 11, 48, 0, 0));
        cn0 c = en0Var.c(textView, null, false);
        hn0 hn0Var = new hn0(wueVar);
        hn0Var.e = new fz((byte) 24);
        hn0Var.f(1627389951, 1358954495);
        hn0Var.e(603979776, 603979776);
        hn0Var.d(0, 0);
        hn0Var.n = 0.0f;
        hn0Var.r = 0.0f;
        float O = pm.O(0.43f);
        float O2 = pm.O(0.43f);
        hn0Var.f = O;
        hn0Var.h = O2;
        c.q(hn0Var);
        c.s(pm.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, g2i.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        wf0 wf0Var2 = new wf0(context);
        this.e = wf0Var2;
        wf0Var2.setRoundRadius(pm.M(8.0f));
        wf0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final no2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                no2 no2Var = this.b;
                switch (b) {
                    case 0:
                        np2 np2Var = no2Var.I;
                        if (np2Var != null) {
                            long j = no2Var.K;
                            mp2 mp2Var = np2Var.h;
                            if (mp2Var != null) {
                                mp2Var.L(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        np2 np2Var2 = no2Var.I;
                        if (np2Var2 != null) {
                            long j2 = no2Var.K;
                            mp2 mp2Var2 = np2Var2.h;
                            if (mp2Var2 != null) {
                                mp2Var2.L(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        np2 np2Var3 = no2Var.I;
                        if (np2Var3 != null) {
                            np2Var3.g(no2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        np2 np2Var4 = no2Var.I;
                        if (np2Var4 != null) {
                            np2Var4.g(no2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(wf0Var2, g2i.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final no2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                no2 no2Var = this.b;
                switch (b) {
                    case 0:
                        np2 np2Var = no2Var.I;
                        if (np2Var != null) {
                            long j = no2Var.K;
                            mp2 mp2Var = np2Var.h;
                            if (mp2Var != null) {
                                mp2Var.L(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        np2 np2Var2 = no2Var.I;
                        if (np2Var2 != null) {
                            long j2 = no2Var.K;
                            mp2 mp2Var2 = np2Var2.h;
                            if (mp2Var2 != null) {
                                mp2Var2.L(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        np2 np2Var3 = no2Var.I;
                        if (np2Var3 != null) {
                            np2Var3.g(no2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        np2 np2Var4 = no2Var.I;
                        if (np2Var4 != null) {
                            np2Var4.g(no2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView l = dd8.l(linearLayout, textView3, g2i.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = l;
        l.setTextSize(1, 13.0f);
        int M = pm.M(12.0f);
        int i2 = ave.x6;
        ShapeDrawable Z = ave.Z(M, ave.q1(0.14f, ave.u0(i2, wueVar)));
        xve K = bwe.K(0.14f, i2);
        l.setBackground(Z);
        bwe.j(l, Z, K, null, wueVar);
        l.setPadding(pm.M(4.0f), pm.M(1.0f), pm.M(8.0f), pm.M(1.66f));
        l.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new fn2(2131231955, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131751822, null));
        l.setText(spannableStringBuilder);
        l.setVisibility(8);
        linearLayout.addView(l, g2i.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        k61 k61Var = new k61(wueVar, context, true);
        this.r = k61Var;
        k61Var.setUseWrapContent(true);
        k61Var.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        k61Var.f();
        k61Var.e();
        int i3 = ave.t6;
        k61Var.setColor(ave.q1(0.14f, ave.u0(i3, wueVar)));
        k61Var.setTextColor(ave.v0(null, ave.A6, false));
        if (k61Var.getBackground() != null) {
            Drawable background = k61Var.getBackground();
            xve K2 = bwe.K(0.14f, i3);
            k61Var.setBackground(background);
            bwe.j(k61Var, background, K2, null, wueVar);
        }
        k61Var.i(rf6.M0(2131751527, null), false, true);
        k61Var.setOnClickListener(new View.OnClickListener(this) {
            public final no2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                no2 no2Var = this.b;
                switch (b) {
                    case 0:
                        np2 np2Var = no2Var.I;
                        if (np2Var != null) {
                            long j = no2Var.K;
                            mp2 mp2Var = np2Var.h;
                            if (mp2Var != null) {
                                mp2Var.L(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        np2 np2Var2 = no2Var.I;
                        if (np2Var2 != null) {
                            long j2 = no2Var.K;
                            mp2 mp2Var2 = np2Var2.h;
                            if (mp2Var2 != null) {
                                mp2Var2.L(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        np2 np2Var3 = no2Var.I;
                        if (np2Var3 != null) {
                            np2Var3.g(no2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        np2 np2Var4 = no2Var.I;
                        if (np2Var4 != null) {
                            np2Var4.g(no2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(k61Var, g2i.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        k61 k61Var2 = new k61(wueVar, context, true);
        k61Var2.setUseWrapContent(true);
        k61Var2.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        k61Var2.f();
        k61Var2.i(rf6.M0(2131754479, null), false, true);
        k61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final no2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                no2 no2Var = this.b;
                switch (b) {
                    case 0:
                        np2 np2Var = no2Var.I;
                        if (np2Var != null) {
                            long j = no2Var.K;
                            mp2 mp2Var = np2Var.h;
                            if (mp2Var != null) {
                                mp2Var.L(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        np2 np2Var2 = no2Var.I;
                        if (np2Var2 != null) {
                            long j2 = no2Var.K;
                            mp2 mp2Var2 = np2Var2.h;
                            if (mp2Var2 != null) {
                                mp2Var2.L(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        np2 np2Var3 = no2Var.I;
                        if (np2Var3 != null) {
                            np2Var3.g(no2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        np2 np2Var4 = no2Var.I;
                        if (np2Var4 != null) {
                            np2Var4.g(no2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(k61Var2, g2i.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, g2i.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, g2i.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = bwe.b;
        if (i != i2) {
            this.H = i2;
            try {
                k61 k61Var = this.r;
                if (k61Var != null) {
                    k61Var.setTextColor(ave.v0(null, ave.A6, false));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(pm.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, ave.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k45 k45Var;
        wf0 wf0Var;
        if (Build.VERSION.SDK_INT >= 31 && (k45Var = this.w) != null && view == (wf0Var = this.c)) {
            int M = pm.M(9.0f);
            int left = wf0Var.getLeft() - M;
            int top = wf0Var.getTop() - M;
            int M2 = pm.M(52.0f) + (M << 1);
            RecordingCanvas j2 = k45Var.j(M2, M2);
            j2.translate(-left, -top);
            j2.drawColor(ave.u0(ave.X5, this.a));
            j2.save();
            float f = M2 / 2.0f;
            j2.scale(1.125f, 1.125f, f, f);
            super.drawChild(j2, view, j);
            j2.restore();
            j2.drawColor(536870912);
            k45Var.k();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(pm.M(9.0f) + left, pm.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.f.setTextColor(ave.u0(i, wueVar));
        int i2 = ave.t6;
        this.h.setTextColor(ave.u0(i2, wueVar));
        this.n.setTextColor(ave.u0(i2, wueVar));
    }
}
