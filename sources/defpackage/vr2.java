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
public final class vr2 extends FrameLayout implements c6c {
    public static final int L = 0;
    public int H;
    public sr2 I;
    public long J;
    public long K;
    public final f6c a;
    public final int b;
    public final xf0 c;
    public final TextView d;
    public final xf0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final f71 r;
    public final mq2 s;
    public final ca5 w;
    public final hn0 x;
    public boolean y;

    public vr2(int i, f6c f6cVar, Context context) {
        super(context);
        jn0 jn0Var;
        this.H = m7c.b;
        this.a = f6cVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            ca5 ca5Var = new ca5(null);
            this.w = ca5Var;
            ca5Var.l(cm.M(7.0f), kz.g());
            ca5Var.n = true;
            jn0Var = new jn0(ca5Var, ca5Var, ca5Var);
        } else {
            this.w = null;
            y95 y95Var = new y95();
            y95Var.a(-16777216);
            jn0Var = new jn0(y95Var, y95Var, y95Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(52.0f) / 2);
        addView(xf0Var, zdf.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        mq2 mq2Var = new mq2(2131231991, 0);
        this.s = mq2Var;
        mq2Var.r = cm.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(cm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(cm.M(1.0f), 0, cm.M(5.0f), 0);
        frameLayout.addView(textView, zdf.e(-2, -1, 81));
        addView(frameLayout, zdf.n(14.33f, 52, 48, 11, 48, 0, 0));
        hn0 c = jn0Var.c(textView, null, false);
        nn0 nn0Var = new nn0(f6cVar);
        nn0Var.e = new xz((byte) 24);
        nn0Var.d(1627389951, 1358954495);
        nn0Var.c(603979776, 603979776);
        nn0Var.b(0, 0);
        nn0Var.n = 0.0f;
        nn0Var.r = 0.0f;
        float O = cm.O(0.43f);
        float O2 = cm.O(0.43f);
        nn0Var.f = O;
        nn0Var.h = O2;
        c.q(nn0Var);
        c.s(cm.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(cm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, zdf.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        xf0 xf0Var2 = new xf0(context);
        this.e = xf0Var2;
        xf0Var2.setRoundRadius(cm.M(8.0f));
        xf0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final vr2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vr2 vr2Var = this.b;
                switch (b) {
                    case 0:
                        sr2 sr2Var = vr2Var.I;
                        if (sr2Var != null) {
                            long j = vr2Var.K;
                            us2 us2Var = ((vs2) sr2Var).h;
                            if (us2Var != null) {
                                us2Var.r(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sr2 sr2Var2 = vr2Var.I;
                        if (sr2Var2 != null) {
                            long j2 = vr2Var.K;
                            us2 us2Var2 = ((vs2) sr2Var2).h;
                            if (us2Var2 != null) {
                                us2Var2.r(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        sr2 sr2Var3 = vr2Var.I;
                        if (sr2Var3 != null) {
                            ((vs2) sr2Var3).g(vr2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        sr2 sr2Var4 = vr2Var.I;
                        if (sr2Var4 != null) {
                            ((vs2) sr2Var4).g(vr2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(xf0Var2, zdf.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final vr2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vr2 vr2Var = this.b;
                switch (b) {
                    case 0:
                        sr2 sr2Var = vr2Var.I;
                        if (sr2Var != null) {
                            long j = vr2Var.K;
                            us2 us2Var = ((vs2) sr2Var).h;
                            if (us2Var != null) {
                                us2Var.r(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sr2 sr2Var2 = vr2Var.I;
                        if (sr2Var2 != null) {
                            long j2 = vr2Var.K;
                            us2 us2Var2 = ((vs2) sr2Var2).h;
                            if (us2Var2 != null) {
                                us2Var2.r(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        sr2 sr2Var3 = vr2Var.I;
                        if (sr2Var3 != null) {
                            ((vs2) sr2Var3).g(vr2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        sr2 sr2Var4 = vr2Var.I;
                        if (sr2Var4 != null) {
                            ((vs2) sr2Var4).g(vr2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = wz8.m(linearLayout, textView3, zdf.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = cm.M(12.0f);
        int i2 = j6c.x6;
        ShapeDrawable Y = j6c.Y(M, j6c.p1(0.14f, j6c.u0(i2, f6cVar)));
        i7c K = m7c.K(0.14f, i2);
        m.setBackground(Y);
        m7c.j(m, Y, K, null, f6cVar);
        m.setPadding(cm.M(4.0f), cm.M(1.0f), cm.M(8.0f), cm.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new mq2(2131231954, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) on6.M0(2131751858, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, zdf.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        f71 f71Var = new f71(f6cVar, context, true);
        this.r = f71Var;
        f71Var.setUseWrapContent(true);
        f71Var.setPadding(cm.M(15.0f), 0, cm.M(15.0f), 0);
        f71Var.f();
        f71Var.e();
        int i3 = j6c.t6;
        f71Var.setColor(j6c.p1(0.14f, j6c.u0(i3, f6cVar)));
        f71Var.setTextColor(j6c.v0(null, j6c.A6, false));
        if (f71Var.getBackground() != null) {
            Drawable background = f71Var.getBackground();
            i7c K2 = m7c.K(0.14f, i3);
            f71Var.setBackground(background);
            m7c.j(f71Var, background, K2, null, f6cVar);
        }
        f71Var.i(on6.M0(2131751563, null), false, true);
        f71Var.setOnClickListener(new View.OnClickListener(this) {
            public final vr2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vr2 vr2Var = this.b;
                switch (b) {
                    case 0:
                        sr2 sr2Var = vr2Var.I;
                        if (sr2Var != null) {
                            long j = vr2Var.K;
                            us2 us2Var = ((vs2) sr2Var).h;
                            if (us2Var != null) {
                                us2Var.r(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sr2 sr2Var2 = vr2Var.I;
                        if (sr2Var2 != null) {
                            long j2 = vr2Var.K;
                            us2 us2Var2 = ((vs2) sr2Var2).h;
                            if (us2Var2 != null) {
                                us2Var2.r(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        sr2 sr2Var3 = vr2Var.I;
                        if (sr2Var3 != null) {
                            ((vs2) sr2Var3).g(vr2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        sr2 sr2Var4 = vr2Var.I;
                        if (sr2Var4 != null) {
                            ((vs2) sr2Var4).g(vr2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(f71Var, zdf.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        f71 f71Var2 = new f71(f6cVar, context, true);
        f71Var2.setUseWrapContent(true);
        f71Var2.setPadding(cm.M(15.0f), 0, cm.M(15.0f), 0);
        f71Var2.f();
        f71Var2.i(on6.M0(2131754479, null), false, true);
        f71Var2.setOnClickListener(new View.OnClickListener(this) {
            public final vr2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vr2 vr2Var = this.b;
                switch (b) {
                    case 0:
                        sr2 sr2Var = vr2Var.I;
                        if (sr2Var != null) {
                            long j = vr2Var.K;
                            us2 us2Var = ((vs2) sr2Var).h;
                            if (us2Var != null) {
                                us2Var.r(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sr2 sr2Var2 = vr2Var.I;
                        if (sr2Var2 != null) {
                            long j2 = vr2Var.K;
                            us2 us2Var2 = ((vs2) sr2Var2).h;
                            if (us2Var2 != null) {
                                us2Var2.r(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        sr2 sr2Var3 = vr2Var.I;
                        if (sr2Var3 != null) {
                            ((vs2) sr2Var3).g(vr2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        sr2 sr2Var4 = vr2Var.I;
                        if (sr2Var4 != null) {
                            ((vs2) sr2Var4).g(vr2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(f71Var2, zdf.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, zdf.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, zdf.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = m7c.b;
        if (i != i2) {
            this.H = i2;
            try {
                f71 f71Var = this.r;
                if (f71Var != null) {
                    f71Var.setTextColor(j6c.v0(null, j6c.A6, false));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(cm.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, j6c.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ca5 ca5Var;
        xf0 xf0Var;
        if (Build.VERSION.SDK_INT >= 31 && (ca5Var = this.w) != null && view == (xf0Var = this.c)) {
            int M = cm.M(9.0f);
            int left = xf0Var.getLeft() - M;
            int top = xf0Var.getTop() - M;
            int M2 = cm.M(52.0f) + (M << 1);
            RecordingCanvas h = ca5Var.h(M2, M2);
            h.translate(-left, -top);
            h.drawColor(j6c.u0(j6c.X5, this.a));
            h.save();
            float f = M2 / 2.0f;
            h.scale(1.125f, 1.125f, f, f);
            super.drawChild(h, view, j);
            h.restore();
            h.drawColor(536870912);
            ca5Var.i();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(cm.M(9.0f) + left, cm.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.f.setTextColor(j6c.u0(i, f6cVar));
        int i2 = j6c.t6;
        this.h.setTextColor(j6c.u0(i2, f6cVar));
        this.n.setTextColor(j6c.u0(i2, f6cVar));
    }
}
