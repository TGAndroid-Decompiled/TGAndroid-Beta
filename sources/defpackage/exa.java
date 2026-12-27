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
import org.telegram.tgnet.tl.TL_account;
public class exa extends FrameLayout implements a38 {
    public final krd H;
    public final go I;
    public boolean J;
    public final go K;
    public long L;
    public z19 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public eod Q;
    public final vg0 a;
    public final qi9 b;
    public final i5b c;
    public final wk2 d;
    public final cxa e;
    public dxa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public exa(int i, krd krdVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = mfe.w0;
        d93 d93Var = d93.h;
        this.I = new go(this, 0L, 350L, d93Var);
        this.K = new go(this, 0L, 350L, d93Var);
        this.O = new Paint();
        this.H = krdVar;
        this.e = new cxa(this, krdVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(28.0f));
        if (i == 2) {
            addView(vg0Var, tzg.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(vg0Var, tzg.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        qi9 qi9Var = new qi9(context, (byte) 2);
        this.b = qi9Var;
        e38.i(qi9Var);
        if (this.J) {
            i2 = ord.w6;
        } else {
            i2 = ord.d5;
        }
        qsd.X(qi9Var, i2, krdVar);
        qi9Var.setTextSize(1, 12.0f);
        qi9Var.setMaxLines(2);
        qi9Var.setGravity(49);
        qi9Var.setLines(2);
        qi9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(qi9Var, tzg.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        qsd.W(i5bVar, ord.d5, krdVar);
        i5bVar.setTextSize(12);
        i5bVar.setMaxLines(2);
        i5bVar.setGravity(49);
        i5bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(i5bVar, tzg.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.d = wk2Var;
        wk2Var.b(ord.v5, ord.b5, ord.w5);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(4);
        wk2Var.setProgressDelegate(new qha(this, (byte) 4));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(wk2Var, tzg.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = ord.c6;
        Drawable W = ord.W(ord.u0(i3, krdVar), an.M(2.0f), an.M(2.0f));
        msd M = qsd.M(i3);
        setBackground(W);
        qsd.j(this, W, null, M, krdVar);
    }

    public String a() {
        return qo6.M0(2131750368, null);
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
        cxa cxaVar = this.e;
        cxaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        qi9 qi9Var = this.b;
        vg0 vg0Var = this.a;
        if (i2 == 0) {
            qi9Var.setText(a());
            dxa dxaVar = this.f;
            if (dxaVar == null) {
                dxa dxaVar2 = new dxa(getContext(), vg0Var, true, 2131231625, this.H);
                this.f = dxaVar2;
                dxaVar = dxaVar2;
            }
            vg0Var.m(null, null, dxaVar, null);
        } else {
            boolean D = dm3.D(j);
            go goVar = this.K;
            go goVar2 = this.I;
            int i3 = this.y;
            if (D) {
                this.h = kq7.w1(i3).b2(Long.valueOf(j));
                TL_account.RequirementToContact T2 = kq7.w1(i3).T2(j);
                this.J = T2 instanceof TL_account.requirementToContactPremium;
                this.L = dm3.j(T2);
                if (this.J) {
                    i = ord.w6;
                } else {
                    i = ord.d5;
                }
                krd krdVar = this.H;
                qsd.X(qi9Var, i, krdVar);
                goVar2.a(this.J);
                if (this.L > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                goVar.a(z2);
                invalidate();
                cxaVar.q(this.h);
                if (this.n != 2) {
                    if (zfe.B(this.h)) {
                        qi9Var.setText(qo6.M0(2131745828, null));
                        cxaVar.f(12);
                        vg0Var.m(null, null, cxaVar, this.h);
                    } else if (zfe.D(this.h)) {
                        qi9Var.setText(qo6.M0(2131745463, null));
                        cxaVar.f(1);
                        vg0Var.m(null, null, cxaVar, this.h);
                    }
                    vg0Var.setRoundRadius(an.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = b03.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && kq7.w1(i3).v2(j)) {
                    uba ubaVar = new uba(2);
                    ubaVar.b(ord.u0(ord.d9, krdVar));
                    hr2 hr2Var = new hr2(2, ubaVar);
                    hr2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(hr2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                qi9Var.setText(spannableStringBuilder);
                vg0Var.g(this.h, cxaVar);
                vg0Var.setRoundRadius(an.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                goVar2.f(true, 0.0f);
                this.L = kq7.w1(i3).Q1(j);
                goVar.getClass();
                goVar.f(true, 0.0f);
                TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    qi9Var.setText(spannableStringBuilder);
                } else if (O0 != null) {
                    if (O0.monoforum) {
                        qi9Var.setText(jx4.i(i3, O0, false));
                    } else {
                        qi9Var.setText(O0.title);
                    }
                } else {
                    qi9Var.setText("");
                }
                if (yg2.p0(O0)) {
                    jx4.n(i3, O0, cxaVar, vg0Var);
                } else {
                    cxaVar.p(O0);
                    vg0Var.g(O0, cxaVar);
                }
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    M = an.M(16.0f);
                } else {
                    M = an.M(28.0f);
                }
                vg0Var.setRoundRadius(M);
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
        i5b i5bVar = this.c;
        z8b z8bVar = (z8b) i5bVar.getTag(2131296665);
        if (z8bVar != null) {
            z8bVar.d();
        }
        if (z3) {
            if (z) {
                i5bVar.l(kq7.w1(this.y).E1(dm3.n(tL_forumTopic.from_id), false), false);
            } else {
                i5bVar.l(jx4.j(tL_forumTopic, i5bVar.getTextPaint(), null), false);
            }
            i5bVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            z8b z8bVar2 = new z8b(new mt4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            a9b a9bVar = new a9b(f2);
            a9bVar.b(1500.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            z8bVar2.b(new y30(this, (byte) 16));
            z8bVar2.a(new yy0(this, (byte) 13));
            i5bVar.setTag(2131296665, z8bVar2);
            z8bVar2.h();
        } else {
            qi9 qi9Var = this.b;
            if (z3) {
                i5bVar.setAlpha(1.0f);
                qi9Var.setAlpha(0.0f);
                i5bVar.setTranslationX(0.0f);
                qi9Var.setTranslationX(an.M(10.0f));
            } else {
                i5bVar.setAlpha(0.0f);
                qi9Var.setAlpha(1.0f);
                i5bVar.setTranslationX(-an.M(10.0f));
                qi9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == e38.o3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = kq7.w1(i4).T2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = kq7.w1(i4).Q1(this.w);
            } else {
                j = dm3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.J != z || this.L != j) {
                this.J = z;
                this.L = j;
                if (z) {
                    i3 = ord.w6;
                } else {
                    i3 = ord.d5;
                }
                qsd.X(this.b, i3, this.H);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.exa.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public vg0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.y).b(this, e38.o3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.y).n(this, e38.o3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        vg0 vg0Var = this.a;
        int measuredWidth = (vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft();
        int measuredHeight = (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop();
        ord.l0.setColor(ord.u0(ord.v5, this.H));
        ord.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = an.M(f);
        RectF rectF = an.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, vg0Var.getRoundRadius()[0], vg0Var.getRoundRadius()[0], ord.l0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(f), 1073741824));
    }
}
