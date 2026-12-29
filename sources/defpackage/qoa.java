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
public class qoa extends FrameLayout implements ax7 {
    public final ule H;
    public final sn I;
    public boolean J;
    public final sn K;
    public long L;
    public gv8 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public mie Q;
    public final cg0 a;
    public final r87 b;
    public final bwa c;
    public final ki2 d;
    public final ooa e;
    public poa f;
    public k2d h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public qoa(int i, ule uleVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = t9f.w0;
        i63 i63Var = i63.h;
        this.I = new sn(this, 0L, 350L, i63Var);
        this.K = new sn(this, 0L, 350L, i63Var);
        this.O = new Paint();
        this.H = uleVar;
        this.e = new ooa(this, uleVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(28.0f));
        if (i == 2) {
            addView(cg0Var, euh.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(cg0Var, euh.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        r87 r87Var = new r87(context, (byte) 7);
        this.b = r87Var;
        ex7.i(r87Var);
        if (this.J) {
            i2 = yle.w6;
        } else {
            i2 = yle.d5;
        }
        ane.X(r87Var, i2, uleVar);
        r87Var.setTextSize(1, 12.0f);
        r87Var.setMaxLines(2);
        r87Var.setGravity(49);
        r87Var.setLines(2);
        r87Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(r87Var, euh.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        ane.W(bwaVar, yle.d5, uleVar);
        bwaVar.setTextSize(12);
        bwaVar.setMaxLines(2);
        bwaVar.setGravity(49);
        bwaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(bwaVar, euh.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.d = ki2Var;
        ki2Var.b(yle.v5, yle.b5, yle.w5);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(4);
        ki2Var.setProgressDelegate(new w6a(this, (byte) 6));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(ki2Var, euh.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = yle.c6;
        Drawable W = yle.W(yle.u0(i3, uleVar), nm.M(2.0f), nm.M(2.0f));
        wme M = ane.M(i3);
        setBackground(W);
        ane.j(this, W, null, M, uleVar);
    }

    public String a() {
        return fj6.M0(2131750368, null);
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
        ooa ooaVar = this.e;
        ooaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        r87 r87Var = this.b;
        cg0 cg0Var = this.a;
        if (i2 == 0) {
            r87Var.setText(a());
            poa poaVar = this.f;
            if (poaVar == null) {
                poa poaVar2 = new poa(getContext(), cg0Var, true, 2131231625, this.H);
                this.f = poaVar2;
                poaVar = poaVar2;
            }
            cg0Var.m(null, null, poaVar, null);
        } else {
            boolean D = gj3.D(j);
            sn snVar = this.K;
            sn snVar2 = this.I;
            int i3 = this.y;
            if (D) {
                this.h = mk7.w1(i3).b2(Long.valueOf(j));
                koc R2 = mk7.w1(i3).R2(j);
                this.J = R2 instanceof noc;
                this.L = gj3.j(R2);
                if (this.J) {
                    i = yle.w6;
                } else {
                    i = yle.d5;
                }
                ule uleVar = this.H;
                ane.X(r87Var, i, uleVar);
                snVar2.a(this.J);
                if (this.L > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                snVar.a(z2);
                invalidate();
                ooaVar.p(this.h);
                if (this.n != 2) {
                    if (faf.B(this.h)) {
                        r87Var.setText(fj6.M0(2131745795, null));
                        ooaVar.f(12);
                        cg0Var.m(null, null, ooaVar, this.h);
                    } else if (faf.D(this.h)) {
                        r87Var.setText(fj6.M0(2131745430, null));
                        ooaVar.f(1);
                        cg0Var.m(null, null, ooaVar, this.h);
                    }
                    cg0Var.setRoundRadius(nm.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    k2d k2dVar = this.h;
                    if (k2dVar == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                    }
                }
                if (this.h != null && mk7.w1(i3).v2(j)) {
                    z3a z3aVar = new z3a(2);
                    z3aVar.b(yle.u0(yle.d9, uleVar));
                    to2 to2Var = new to2(2, z3aVar);
                    to2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(to2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                r87Var.setText(spannableStringBuilder);
                cg0Var.g(this.h, ooaVar);
                cg0Var.setRoundRadius(nm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                snVar2.f(true, 0.0f);
                this.L = mk7.w1(i3).Q1(j);
                snVar.getClass();
                snVar.f(true, 0.0f);
                bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    r87Var.setText(spannableStringBuilder);
                } else if (O0 != null) {
                    if (O0.monoforum) {
                        r87Var.setText(lt4.i(i3, O0, false));
                    } else {
                        r87Var.setText(O0.title);
                    }
                } else {
                    r87Var.setText("");
                }
                if (qe2.p0(O0)) {
                    lt4.n(i3, O0, ooaVar, cg0Var);
                } else {
                    ooaVar.o(O0);
                    cg0Var.g(O0, ooaVar);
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
        bwa bwaVar = this.c;
        sza szaVar = (sza) bwaVar.getTag(2131296665);
        if (szaVar != null) {
            szaVar.d();
        }
        if (z3) {
            if (z) {
                bwaVar.l(mk7.w1(this.y).E1(gj3.n(tL_forumTopic.from_id), false), false);
            } else {
                bwaVar.l(lt4.j(tL_forumTopic, bwaVar.getTextPaint(), null), false);
            }
            bwaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            sza szaVar2 = new sza(new pp4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            tza tzaVar = new tza(f2);
            tzaVar.b(1500.0f);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            szaVar2.b(new j30(this, (byte) 16));
            szaVar2.a(new yx0(this, (byte) 13));
            bwaVar.setTag(2131296665, szaVar2);
            szaVar2.h();
        } else {
            r87 r87Var = this.b;
            if (z3) {
                bwaVar.setAlpha(1.0f);
                r87Var.setAlpha(0.0f);
                bwaVar.setTranslationX(0.0f);
                r87Var.setTranslationX(nm.M(10.0f));
            } else {
                bwaVar.setAlpha(0.0f);
                r87Var.setAlpha(1.0f);
                bwaVar.setTranslationX(-nm.M(10.0f));
                r87Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        koc kocVar;
        long j;
        int i3;
        if (i == ex7.o3) {
            k2d k2dVar = this.h;
            int i4 = this.y;
            if (k2dVar != null) {
                kocVar = mk7.w1(i4).R2(this.h.id);
            } else {
                kocVar = null;
            }
            if (this.w < 0) {
                j = mk7.w1(i4).Q1(this.w);
            } else {
                j = gj3.j(kocVar);
            }
            boolean z = kocVar instanceof noc;
            if (this.J != z || this.L != j) {
                this.J = z;
                this.L = j;
                if (z) {
                    i3 = yle.w6;
                } else {
                    i3 = yle.d5;
                }
                ane.X(this.b, i3, this.H);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qoa.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        ex7.f(this.y).b(this, ex7.o3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.y).n(this, ex7.o3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        cg0 cg0Var = this.a;
        int measuredWidth = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
        int measuredHeight = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
        yle.l0.setColor(yle.u0(yle.v5, this.H));
        yle.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = nm.M(f);
        RectF rectF = nm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, cg0Var.getRoundRadius()[0], cg0Var.getRoundRadius()[0], yle.l0);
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
