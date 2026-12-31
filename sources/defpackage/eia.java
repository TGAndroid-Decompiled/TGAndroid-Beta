package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
public class eia extends FrameLayout implements ss7 {
    public final wue H;
    public final un I;
    public boolean J;
    public final un K;
    public long L;
    public jq8 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public ore Q;
    public final wf0 a;
    public final s47 b;
    public final kpa c;
    public final xg2 d;
    public final cia e;
    public dia f;
    public s8d h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public eia(int i, wue wueVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = zhf.w0;
        t43 t43Var = t43.h;
        this.I = new un(this, 0L, 350L, t43Var);
        this.K = new un(this, 0L, 350L, t43Var);
        this.O = new Paint();
        this.H = wueVar;
        this.e = new cia(this, wueVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(28.0f));
        if (i == 2) {
            addView(wf0Var, g2i.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(wf0Var, g2i.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        s47 s47Var = new s47(context, (byte) 7);
        this.b = s47Var;
        ws7.i(s47Var);
        if (this.J) {
            i2 = ave.w6;
        } else {
            i2 = ave.d5;
        }
        bwe.X(s47Var, i2, wueVar);
        s47Var.setTextSize(1, 12.0f);
        s47Var.setMaxLines(2);
        s47Var.setGravity(49);
        s47Var.setLines(2);
        s47Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(s47Var, g2i.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        bwe.W(kpaVar, ave.d5, wueVar);
        kpaVar.setTextSize(12);
        kpaVar.setMaxLines(2);
        kpaVar.setGravity(49);
        kpaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(kpaVar, g2i.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.d = xg2Var;
        xg2Var.b(ave.v5, ave.b5, ave.w5);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(4);
        xg2Var.setProgressDelegate(new uv9(this, (byte) 8));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(xg2Var, g2i.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = ave.c6;
        Drawable W = ave.W(ave.u0(i3, wueVar), pm.M(2.0f), pm.M(2.0f));
        xve M = bwe.M(i3);
        setBackground(W);
        bwe.j(this, W, null, M, wueVar);
    }

    public String a() {
        return rf6.M0(2131750368, null);
    }

    public final void b(boolean z, boolean z2) {
        this.d.a(z, z2);
        if (!z) {
            d(null, false, true);
        }
    }

    public final void c(long j, boolean z, CharSequence charSequence) {
        int M;
        int i;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder = charSequence;
        cia ciaVar = this.e;
        ciaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        s47 s47Var = this.b;
        wf0 wf0Var = this.a;
        if (i2 == 0) {
            s47Var.setText(a());
            dia diaVar = this.f;
            if (diaVar == null) {
                dia diaVar2 = new dia(getContext(), wf0Var, true, 2131231625, this.H);
                this.f = diaVar2;
                diaVar = diaVar2;
            }
            wf0Var.n(null, null, diaVar, null);
        } else {
            boolean D = nth.D(j);
            un unVar = this.K;
            un unVar2 = this.I;
            int i3 = this.y;
            if (D) {
                this.h = gg7.w1(i3).b2(Long.valueOf(j));
                nrc R2 = gg7.w1(i3).R2(j);
                this.J = R2 instanceof qrc;
                this.L = nth.j(R2);
                if (this.J) {
                    i = ave.w6;
                } else {
                    i = ave.d5;
                }
                wue wueVar = this.H;
                bwe.X(s47Var, i, wueVar);
                unVar2.a(this.J);
                if (this.L > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                unVar.a(z2);
                invalidate();
                ciaVar.p(this.h);
                if (this.n != 2) {
                    if (iif.B(this.h)) {
                        s47Var.setText(rf6.M0(2131745795, null));
                        ciaVar.f(12);
                        wf0Var.n(null, null, ciaVar, this.h);
                    } else if (iif.D(this.h)) {
                        s47Var.setText(rf6.M0(2131745430, null));
                        ciaVar.f(1);
                        wf0Var.n(null, null, ciaVar, this.h);
                    }
                    wf0Var.setRoundRadius(pm.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    s8d s8dVar = this.h;
                    if (s8dVar == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                    }
                }
                if (this.h != null && gg7.w1(i3).v2(j)) {
                    by9 by9Var = new by9(2);
                    by9Var.b(ave.u0(ave.d9, wueVar));
                    fn2 fn2Var = new fn2(2, by9Var);
                    fn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(fn2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                s47Var.setText(spannableStringBuilder);
                wf0Var.g(this.h, ciaVar);
                wf0Var.setRoundRadius(pm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                unVar2.f(true, 0.0f);
                this.L = gg7.w1(i3).Q1(j);
                unVar.getClass();
                unVar.f(true, 0.0f);
                iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    s47Var.setText(spannableStringBuilder);
                } else if (O0 != null) {
                    if (O0.monoforum) {
                        s47Var.setText(xq4.i(i3, O0, false));
                    } else {
                        s47Var.setText(O0.title);
                    }
                } else {
                    s47Var.setText("");
                }
                if (gd2.p0(O0)) {
                    xq4.n(i3, O0, ciaVar, wf0Var);
                } else {
                    ciaVar.o(O0);
                    wf0Var.g(O0, ciaVar);
                }
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    M = pm.M(16.0f);
                } else {
                    M = pm.M(28.0f);
                }
                wf0Var.setRoundRadius(M);
            }
        }
        this.w = j;
        this.d.a(z, false);
    }

    public final void d(fyb fybVar, boolean z, boolean z2) {
        boolean z3;
        float f;
        boolean z4 = this.x;
        if (fybVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z4 == z3 && z2) {
            return;
        }
        kpa kpaVar = this.c;
        ata ataVar = (ata) kpaVar.getTag(2131296665);
        if (ataVar != null) {
            ataVar.d();
        }
        if (z3) {
            if (z) {
                kpaVar.l(gg7.w1(this.y).E1(nth.n(fybVar.from_id), false), false);
            } else {
                kpaVar.l(xq4.j(fybVar, kpaVar.getTextPaint(), null), false);
            }
            kpaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            ata ataVar2 = new ata(new dn4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            bta btaVar = new bta(f2);
            btaVar.b(1500.0f);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            ataVar2.b(new e30(this, (byte) 16));
            ataVar2.a(new nx0(this, (byte) 13));
            kpaVar.setTag(2131296665, ataVar2);
            ataVar2.h();
        } else {
            s47 s47Var = this.b;
            if (z3) {
                kpaVar.setAlpha(1.0f);
                s47Var.setAlpha(0.0f);
                kpaVar.setTranslationX(0.0f);
                s47Var.setTranslationX(pm.M(10.0f));
            } else {
                kpaVar.setAlpha(0.0f);
                s47Var.setAlpha(1.0f);
                kpaVar.setTranslationX(-pm.M(10.0f));
                s47Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nrc nrcVar;
        long j;
        int i3;
        if (i == ws7.o3) {
            s8d s8dVar = this.h;
            int i4 = this.y;
            if (s8dVar != null) {
                nrcVar = gg7.w1(i4).R2(this.h.id);
            } else {
                nrcVar = null;
            }
            if (this.w < 0) {
                j = gg7.w1(i4).Q1(this.w);
            } else {
                j = nth.j(nrcVar);
            }
            boolean z = nrcVar instanceof qrc;
            if (this.J != z || this.L != j) {
                this.J = z;
                this.L = j;
                if (z) {
                    i3 = ave.w6;
                } else {
                    i3 = ave.d5;
                }
                bwe.X(this.b, i3, this.H);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eia.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public wf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.y).b(this, ws7.o3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.y).n(this, ws7.o3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        wf0 wf0Var = this.a;
        int measuredWidth = (wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft();
        int measuredHeight = (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop();
        ave.l0.setColor(ave.u0(ave.v5, this.H));
        ave.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = pm.M(f);
        RectF rectF = pm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, wf0Var.getRoundRadius()[0], wf0Var.getRoundRadius()[0], ave.l0);
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.n == 2) {
            f = 95.0f;
        } else {
            f = 103.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(f), 1073741824));
    }
}
