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
import org.telegram.tgnet.TLRPC;
public class uma extends FrameLayout implements uv7 {
    public final wie H;
    public final sn I;
    public boolean J;
    public final sn K;
    public long L;
    public ot8 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public qfe Q;
    public final cg0 a;
    public final l77 b;
    public final hua c;
    public final ji2 d;
    public final sma e;
    public tma f;
    public qzc h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public uma(int i, wie wieVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = b6f.w0;
        h63 h63Var = h63.h;
        this.I = new sn(this, 0L, 350L, h63Var);
        this.K = new sn(this, 0L, 350L, h63Var);
        this.O = new Paint();
        this.H = wieVar;
        this.e = new sma(this, wieVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(28.0f));
        if (i == 2) {
            addView(cg0Var, nqh.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(cg0Var, nqh.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        l77 l77Var = new l77(context, (byte) 7);
        this.b = l77Var;
        yv7.i(l77Var);
        if (this.J) {
            i2 = aje.w6;
        } else {
            i2 = aje.d5;
        }
        cke.X(l77Var, i2, wieVar);
        l77Var.setTextSize(1, 12.0f);
        l77Var.setMaxLines(2);
        l77Var.setGravity(49);
        l77Var.setLines(2);
        l77Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(l77Var, nqh.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        hua huaVar = new hua(context);
        this.c = huaVar;
        cke.W(huaVar, aje.d5, wieVar);
        huaVar.setTextSize(12);
        huaVar.setMaxLines(2);
        huaVar.setGravity(49);
        huaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(huaVar, nqh.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.d = ji2Var;
        ji2Var.b(aje.v5, aje.b5, aje.w5);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(4);
        ji2Var.setProgressDelegate(new saa(this, (byte) 2));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(ji2Var, nqh.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = aje.c6;
        Drawable W = aje.W(aje.u0(i3, wieVar), nm.M(2.0f), nm.M(2.0f));
        yje M = cke.M(i3);
        setBackground(W);
        cke.j(this, W, null, M, wieVar);
    }

    public String a() {
        return ki6.M0(2131750368, null);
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
        sma smaVar = this.e;
        smaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        l77 l77Var = this.b;
        cg0 cg0Var = this.a;
        if (i2 == 0) {
            l77Var.setText(a());
            tma tmaVar = this.f;
            if (tmaVar == null) {
                tma tmaVar2 = new tma(getContext(), cg0Var, true, 2131231625, this.H);
                this.f = tmaVar2;
                tmaVar = tmaVar2;
            }
            cg0Var.m(null, null, tmaVar, null);
        } else {
            boolean D = fj3.D(j);
            sn snVar = this.K;
            sn snVar2 = this.I;
            int i3 = this.y;
            if (D) {
                this.h = gj7.w1(i3).b2(Long.valueOf(j));
                slc T2 = gj7.w1(i3).T2(j);
                this.J = T2 instanceof vlc;
                this.L = fj3.j(T2);
                if (this.J) {
                    i = aje.w6;
                } else {
                    i = aje.d5;
                }
                wie wieVar = this.H;
                cke.X(l77Var, i, wieVar);
                snVar2.a(this.J);
                if (this.L > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                snVar.a(z2);
                invalidate();
                smaVar.p(this.h);
                if (this.n != 2) {
                    if (n6f.B(this.h)) {
                        l77Var.setText(ki6.M0(2131745828, null));
                        smaVar.f(12);
                        cg0Var.m(null, null, smaVar, this.h);
                    } else if (n6f.D(this.h)) {
                        l77Var.setText(ki6.M0(2131745463, null));
                        smaVar.f(1);
                        cg0Var.m(null, null, smaVar, this.h);
                    }
                    cg0Var.setRoundRadius(nm.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    qzc qzcVar = this.h;
                    if (qzcVar == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                    }
                }
                if (this.h != null && gj7.w1(i3).v2(j)) {
                    e2a e2aVar = new e2a(2);
                    e2aVar.b(aje.u0(aje.d9, wieVar));
                    so2 so2Var = new so2(2, e2aVar);
                    so2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(so2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                l77Var.setText(spannableStringBuilder);
                cg0Var.g(this.h, smaVar);
                cg0Var.setRoundRadius(nm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                snVar2.f(true, 0.0f);
                this.L = gj7.w1(i3).Q1(j);
                snVar.getClass();
                snVar.f(true, 0.0f);
                tub O0 = gj7.w1(i3).O0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    l77Var.setText(spannableStringBuilder);
                } else if (O0 != null) {
                    if (O0.monoforum) {
                        l77Var.setText(kt4.i(i3, O0, false));
                    } else {
                        l77Var.setText(O0.title);
                    }
                } else {
                    l77Var.setText("");
                }
                if (pe2.p0(O0)) {
                    kt4.n(i3, O0, smaVar, cg0Var);
                } else {
                    smaVar.o(O0);
                    cg0Var.g(O0, smaVar);
                }
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    M = nm.M(16.0f);
                } else {
                    M = nm.M(28.0f);
                }
                cg0Var.setRoundRadius(M);
            }
        }
        this.w = j;
        this.d.a(z, false);
    }

    public final void d(TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2) {
        boolean z3;
        float f;
        boolean z4 = this.x;
        if (tL_forumTopic != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z4 == z3 && z2) {
            return;
        }
        hua huaVar = this.c;
        xxa xxaVar = (xxa) huaVar.getTag(2131296665);
        if (xxaVar != null) {
            xxaVar.d();
        }
        if (z3) {
            if (z) {
                huaVar.l(gj7.w1(this.y).E1(fj3.n(tL_forumTopic.from_id), false), false);
            } else {
                huaVar.l(kt4.j(tL_forumTopic, huaVar.getTextPaint(), null), false);
            }
            huaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            xxa xxaVar2 = new xxa(new op4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            yxa yxaVar = new yxa(f2);
            yxaVar.b(1500.0f);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            xxaVar2.b(new j30(this, (byte) 16));
            xxaVar2.a(new yx0(this, (byte) 13));
            huaVar.setTag(2131296665, xxaVar2);
            xxaVar2.h();
        } else {
            l77 l77Var = this.b;
            if (z3) {
                huaVar.setAlpha(1.0f);
                l77Var.setAlpha(0.0f);
                huaVar.setTranslationX(0.0f);
                l77Var.setTranslationX(nm.M(10.0f));
            } else {
                huaVar.setAlpha(0.0f);
                l77Var.setAlpha(1.0f);
                huaVar.setTranslationX(-nm.M(10.0f));
                l77Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        slc slcVar;
        long j;
        int i3;
        if (i == yv7.o3) {
            qzc qzcVar = this.h;
            int i4 = this.y;
            if (qzcVar != null) {
                slcVar = gj7.w1(i4).T2(this.h.id);
            } else {
                slcVar = null;
            }
            if (this.w < 0) {
                j = gj7.w1(i4).Q1(this.w);
            } else {
                j = fj3.j(slcVar);
            }
            boolean z = slcVar instanceof vlc;
            if (this.J != z || this.L != j) {
                this.J = z;
                this.L = j;
                if (z) {
                    i3 = aje.w6;
                } else {
                    i3 = aje.d5;
                }
                cke.X(this.b, i3, this.H);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uma.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public cg0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.y).b(this, yv7.o3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.y).n(this, yv7.o3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        cg0 cg0Var = this.a;
        int measuredWidth = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
        int measuredHeight = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
        aje.l0.setColor(aje.u0(aje.v5, this.H));
        aje.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = nm.M(f);
        RectF rectF = nm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, cg0Var.getRoundRadius()[0], cg0Var.getRoundRadius()[0], aje.l0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(f), 1073741824));
    }
}
