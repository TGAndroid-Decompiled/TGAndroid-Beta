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
public final class fq2 extends FrameLayout implements fwb {
    public static final int I = 0;
    public int E;
    public cq2 F;
    public long G;
    public long H;
    public final iwb a;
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
    public final qm0 x;
    public boolean y;

    public fq2(int i, iwb iwbVar, Context context) {
        super(context);
        sm0 sm0Var;
        this.E = lxb.b;
        this.a = iwbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            v45 v45Var = new v45(null);
            this.w = v45Var;
            v45Var.l(bm.M(7.0f), gz.g());
            v45Var.n = true;
            sm0Var = new sm0(v45Var, v45Var, v45Var);
        } else {
            this.w = null;
            s45 s45Var = new s45();
            s45Var.a(-16777216);
            sm0Var = new sm0(s45Var, s45Var, s45Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(52.0f) / 2);
        addView(lf0Var, k1f.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        wo2 wo2Var = new wo2(2131231987, 0);
        this.s = wo2Var;
        wo2Var.r = bm.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(bm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(bm.M(1.0f), 0, bm.M(5.0f), 0);
        frameLayout.addView(textView, k1f.e(-2, -1, 81));
        addView(frameLayout, k1f.n(14.33f, 52, 48, 11, 48, 0, 0));
        qm0 c = sm0Var.c(textView, null, false);
        wm0 wm0Var = new wm0(iwbVar);
        wm0Var.e = new g10((byte) 22);
        wm0Var.d(1627389951, 1358954495);
        wm0Var.c(603979776, 603979776);
        wm0Var.b(0, 0);
        wm0Var.n = 0.0f;
        wm0Var.r = 0.0f;
        float O = bm.O(0.43f);
        float O2 = bm.O(0.43f);
        wm0Var.f = O;
        wm0Var.h = O2;
        c.q(wm0Var);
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
        linearLayout.addView(textView2, k1f.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        lf0 lf0Var2 = new lf0(context);
        this.e = lf0Var2;
        lf0Var2.setRoundRadius(bm.M(8.0f));
        lf0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final fq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fq2 fq2Var = this.b;
                switch (b) {
                    case 0:
                        cq2 cq2Var = fq2Var.F;
                        if (cq2Var != null) {
                            long j = fq2Var.H;
                            er2 er2Var = ((fr2) cq2Var).h;
                            if (er2Var != null) {
                                er2Var.M(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        cq2 cq2Var2 = fq2Var.F;
                        if (cq2Var2 != null) {
                            long j2 = fq2Var.H;
                            er2 er2Var2 = ((fr2) cq2Var2).h;
                            if (er2Var2 != null) {
                                er2Var2.M(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        cq2 cq2Var3 = fq2Var.F;
                        if (cq2Var3 != null) {
                            ((fr2) cq2Var3).g(fq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        cq2 cq2Var4 = fq2Var.F;
                        if (cq2Var4 != null) {
                            ((fr2) cq2Var4).g(fq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(lf0Var2, k1f.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final fq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fq2 fq2Var = this.b;
                switch (b) {
                    case 0:
                        cq2 cq2Var = fq2Var.F;
                        if (cq2Var != null) {
                            long j = fq2Var.H;
                            er2 er2Var = ((fr2) cq2Var).h;
                            if (er2Var != null) {
                                er2Var.M(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        cq2 cq2Var2 = fq2Var.F;
                        if (cq2Var2 != null) {
                            long j2 = fq2Var.H;
                            er2 er2Var2 = ((fr2) cq2Var2).h;
                            if (er2Var2 != null) {
                                er2Var2.M(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        cq2 cq2Var3 = fq2Var.F;
                        if (cq2Var3 != null) {
                            ((fr2) cq2Var3).g(fq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        cq2 cq2Var4 = fq2Var.F;
                        if (cq2Var4 != null) {
                            ((fr2) cq2Var4).g(fq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = js8.m(linearLayout, textView3, k1f.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = bm.M(12.0f);
        int i2 = nwb.D6;
        ShapeDrawable b0 = nwb.b0(M, nwb.r1(0.14f, nwb.w0(i2, iwbVar)));
        hxb K = lxb.K(0.14f, i2);
        m.setBackground(b0);
        lxb.j(m, b0, K, null, iwbVar);
        m.setPadding(bm.M(4.0f), bm.M(1.0f), bm.M(8.0f), bm.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new wo2(2131231950, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) kh6.M0(2131751857, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, k1f.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        l61 l61Var = new l61(iwbVar, context, true);
        this.r = l61Var;
        l61Var.setUseWrapContent(true);
        l61Var.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        l61Var.f();
        l61Var.e();
        int i3 = nwb.z6;
        l61Var.setColor(nwb.r1(0.14f, nwb.w0(i3, iwbVar)));
        l61Var.setTextColor(nwb.x0(null, nwb.G6, false));
        if (l61Var.getBackground() != null) {
            Drawable background = l61Var.getBackground();
            hxb K2 = lxb.K(0.14f, i3);
            l61Var.setBackground(background);
            lxb.j(l61Var, background, K2, null, iwbVar);
        }
        l61Var.i(kh6.M0(2131751562, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final fq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fq2 fq2Var = this.b;
                switch (b) {
                    case 0:
                        cq2 cq2Var = fq2Var.F;
                        if (cq2Var != null) {
                            long j = fq2Var.H;
                            er2 er2Var = ((fr2) cq2Var).h;
                            if (er2Var != null) {
                                er2Var.M(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        cq2 cq2Var2 = fq2Var.F;
                        if (cq2Var2 != null) {
                            long j2 = fq2Var.H;
                            er2 er2Var2 = ((fr2) cq2Var2).h;
                            if (er2Var2 != null) {
                                er2Var2.M(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        cq2 cq2Var3 = fq2Var.F;
                        if (cq2Var3 != null) {
                            ((fr2) cq2Var3).g(fq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        cq2 cq2Var4 = fq2Var.F;
                        if (cq2Var4 != null) {
                            ((fr2) cq2Var4).g(fq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var, k1f.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        l61 l61Var2 = new l61(iwbVar, context, true);
        l61Var2.setUseWrapContent(true);
        l61Var2.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        l61Var2.f();
        l61Var2.i(kh6.M0(2131754479, null), false, true);
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final fq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fq2 fq2Var = this.b;
                switch (b) {
                    case 0:
                        cq2 cq2Var = fq2Var.F;
                        if (cq2Var != null) {
                            long j = fq2Var.H;
                            er2 er2Var = ((fr2) cq2Var).h;
                            if (er2Var != null) {
                                er2Var.M(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        cq2 cq2Var2 = fq2Var.F;
                        if (cq2Var2 != null) {
                            long j2 = fq2Var.H;
                            er2 er2Var2 = ((fr2) cq2Var2).h;
                            if (er2Var2 != null) {
                                er2Var2.M(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        cq2 cq2Var3 = fq2Var.F;
                        if (cq2Var3 != null) {
                            ((fr2) cq2Var3).g(fq2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        cq2 cq2Var4 = fq2Var.F;
                        if (cq2Var4 != null) {
                            ((fr2) cq2Var4).g(fq2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var2, k1f.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, k1f.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, k1f.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = lxb.b;
        if (i != i2) {
            this.E = i2;
            try {
                l61 l61Var = this.r;
                if (l61Var != null) {
                    l61Var.setTextColor(nwb.x0(null, nwb.G6, false));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(bm.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, nwb.j0);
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
            int M = bm.M(9.0f);
            int left = lf0Var.getLeft() - M;
            int top = lf0Var.getTop() - M;
            int M2 = bm.M(52.0f) + (M << 1);
            RecordingCanvas h = v45Var.h(M2, M2);
            h.translate(-left, -top);
            h.drawColor(nwb.w0(nwb.d6, this.a));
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
        this.x.i(bm.M(9.0f) + left, bm.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.f.setTextColor(nwb.w0(i, iwbVar));
        int i2 = nwb.z6;
        this.h.setTextColor(nwb.w0(i2, iwbVar));
        this.n.setTextColor(nwb.w0(i2, iwbVar));
    }
}
