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
public final class qs2 extends FrameLayout implements hrd {
    public static final int L = 0;
    public int H;
    public ns2 I;
    public long J;
    public long K;
    public final krd a;
    public final int b;
    public final vg0 c;
    public final TextView d;
    public final vg0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final z71 r;
    public final hr2 s;
    public final fb5 w;
    public final eo0 x;
    public boolean y;

    public qs2(int i, krd krdVar, Context context) {
        super(context);
        go0 go0Var;
        this.H = qsd.b;
        this.a = krdVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            fb5 fb5Var = new fb5(null);
            this.w = fb5Var;
            fb5Var.n(an.M(7.0f), k00.g());
            fb5Var.n = true;
            go0Var = new go0(fb5Var, fb5Var, fb5Var);
        } else {
            this.w = null;
            bb5 bb5Var = new bb5();
            bb5Var.a(-16777216);
            go0Var = new go0(bb5Var, bb5Var, bb5Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(52.0f) / 2);
        addView(vg0Var, tzg.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        hr2 hr2Var = new hr2(2131231992, 0);
        this.s = hr2Var;
        hr2Var.r = an.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(an.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(an.M(1.0f), 0, an.M(5.0f), 0);
        frameLayout.addView(textView, tzg.e(-2, -1, 81));
        addView(frameLayout, tzg.n(14.33f, 52, 48, 11, 48, 0, 0));
        eo0 c = go0Var.c(textView, null, false);
        jo0 jo0Var = new jo0(krdVar);
        jo0Var.e = new yz((byte) 24);
        jo0Var.f(1627389951, 1358954495);
        jo0Var.e(603979776, 603979776);
        jo0Var.d(0, 0);
        jo0Var.n = 0.0f;
        jo0Var.r = 0.0f;
        float O = an.O(0.43f);
        float O2 = an.O(0.43f);
        jo0Var.f = O;
        jo0Var.h = O2;
        c.q(jo0Var);
        c.s(an.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, tzg.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        vg0 vg0Var2 = new vg0(context);
        this.e = vg0Var2;
        vg0Var2.setRoundRadius(an.M(8.0f));
        vg0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final qs2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qs2 qs2Var = this.b;
                switch (b) {
                    case 0:
                        ns2 ns2Var = qs2Var.I;
                        if (ns2Var != null) {
                            long j = qs2Var.K;
                            pt2 pt2Var = ((qt2) ns2Var).h;
                            if (pt2Var != null) {
                                pt2Var.B(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ns2 ns2Var2 = qs2Var.I;
                        if (ns2Var2 != null) {
                            long j2 = qs2Var.K;
                            pt2 pt2Var2 = ((qt2) ns2Var2).h;
                            if (pt2Var2 != null) {
                                pt2Var2.B(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ns2 ns2Var3 = qs2Var.I;
                        if (ns2Var3 != null) {
                            ((qt2) ns2Var3).g(qs2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        ns2 ns2Var4 = qs2Var.I;
                        if (ns2Var4 != null) {
                            ((qt2) ns2Var4).g(qs2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(vg0Var2, tzg.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final qs2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qs2 qs2Var = this.b;
                switch (b) {
                    case 0:
                        ns2 ns2Var = qs2Var.I;
                        if (ns2Var != null) {
                            long j = qs2Var.K;
                            pt2 pt2Var = ((qt2) ns2Var).h;
                            if (pt2Var != null) {
                                pt2Var.B(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ns2 ns2Var2 = qs2Var.I;
                        if (ns2Var2 != null) {
                            long j2 = qs2Var.K;
                            pt2 pt2Var2 = ((qt2) ns2Var2).h;
                            if (pt2Var2 != null) {
                                pt2Var2.B(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ns2 ns2Var3 = qs2Var.I;
                        if (ns2Var3 != null) {
                            ((qt2) ns2Var3).g(qs2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        ns2 ns2Var4 = qs2Var.I;
                        if (ns2Var4 != null) {
                            ((qt2) ns2Var4).g(qs2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView l = de9.l(linearLayout, textView3, tzg.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = l;
        l.setTextSize(1, 13.0f);
        int M = an.M(12.0f);
        int i2 = ord.x6;
        ShapeDrawable Z = ord.Z(M, ord.q1(0.14f, ord.u0(i2, krdVar)));
        msd K = qsd.K(0.14f, i2);
        l.setBackground(Z);
        qsd.j(l, Z, K, null, krdVar);
        l.setPadding(an.M(4.0f), an.M(1.0f), an.M(8.0f), an.M(1.66f));
        l.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new hr2(2131231955, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qo6.M0(2131751822, null));
        l.setText(spannableStringBuilder);
        l.setVisibility(8);
        linearLayout.addView(l, tzg.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        z71 z71Var = new z71(krdVar, context, true);
        this.r = z71Var;
        z71Var.setUseWrapContent(true);
        z71Var.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        z71Var.f();
        z71Var.e();
        int i3 = ord.t6;
        z71Var.setColor(ord.q1(0.14f, ord.u0(i3, krdVar)));
        z71Var.setTextColor(ord.v0(null, ord.A6, false));
        if (z71Var.getBackground() != null) {
            Drawable background = z71Var.getBackground();
            msd K2 = qsd.K(0.14f, i3);
            z71Var.setBackground(background);
            qsd.j(z71Var, background, K2, null, krdVar);
        }
        z71Var.i(qo6.M0(2131751527, null), false, true);
        z71Var.setOnClickListener(new View.OnClickListener(this) {
            public final qs2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qs2 qs2Var = this.b;
                switch (b) {
                    case 0:
                        ns2 ns2Var = qs2Var.I;
                        if (ns2Var != null) {
                            long j = qs2Var.K;
                            pt2 pt2Var = ((qt2) ns2Var).h;
                            if (pt2Var != null) {
                                pt2Var.B(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ns2 ns2Var2 = qs2Var.I;
                        if (ns2Var2 != null) {
                            long j2 = qs2Var.K;
                            pt2 pt2Var2 = ((qt2) ns2Var2).h;
                            if (pt2Var2 != null) {
                                pt2Var2.B(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ns2 ns2Var3 = qs2Var.I;
                        if (ns2Var3 != null) {
                            ((qt2) ns2Var3).g(qs2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        ns2 ns2Var4 = qs2Var.I;
                        if (ns2Var4 != null) {
                            ((qt2) ns2Var4).g(qs2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(z71Var, tzg.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        z71 z71Var2 = new z71(krdVar, context, true);
        z71Var2.setUseWrapContent(true);
        z71Var2.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        z71Var2.f();
        z71Var2.i(qo6.M0(2131754479, null), false, true);
        z71Var2.setOnClickListener(new View.OnClickListener(this) {
            public final qs2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qs2 qs2Var = this.b;
                switch (b) {
                    case 0:
                        ns2 ns2Var = qs2Var.I;
                        if (ns2Var != null) {
                            long j = qs2Var.K;
                            pt2 pt2Var = ((qt2) ns2Var).h;
                            if (pt2Var != null) {
                                pt2Var.B(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ns2 ns2Var2 = qs2Var.I;
                        if (ns2Var2 != null) {
                            long j2 = qs2Var.K;
                            pt2 pt2Var2 = ((qt2) ns2Var2).h;
                            if (pt2Var2 != null) {
                                pt2Var2.B(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ns2 ns2Var3 = qs2Var.I;
                        if (ns2Var3 != null) {
                            ((qt2) ns2Var3).g(qs2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        ns2 ns2Var4 = qs2Var.I;
                        if (ns2Var4 != null) {
                            ((qt2) ns2Var4).g(qs2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(z71Var2, tzg.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, tzg.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, tzg.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = qsd.b;
        if (i != i2) {
            this.H = i2;
            try {
                z71 z71Var = this.r;
                if (z71Var != null) {
                    z71Var.setTextColor(ord.v0(null, ord.A6, false));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(an.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, ord.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fb5 fb5Var;
        vg0 vg0Var;
        if (Build.VERSION.SDK_INT >= 31 && (fb5Var = this.w) != null && view == (vg0Var = this.c)) {
            int M = an.M(9.0f);
            int left = vg0Var.getLeft() - M;
            int top = vg0Var.getTop() - M;
            int M2 = an.M(52.0f) + (M << 1);
            RecordingCanvas j2 = fb5Var.j(M2, M2);
            j2.translate(-left, -top);
            j2.drawColor(ord.u0(ord.X5, this.a));
            j2.save();
            float f = M2 / 2.0f;
            j2.scale(1.125f, 1.125f, f, f);
            super.drawChild(j2, view, j);
            j2.restore();
            j2.drawColor(536870912);
            fb5Var.k();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(an.M(9.0f) + left, an.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        this.f.setTextColor(ord.u0(i, krdVar));
        int i2 = ord.t6;
        this.h.setTextColor(ord.u0(i2, krdVar));
        this.n.setTextColor(ord.u0(i2, krdVar));
    }
}
