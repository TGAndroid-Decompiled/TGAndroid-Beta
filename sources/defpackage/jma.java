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
public class jma extends FrameLayout implements nu7 {
    public final ewb E;
    public final fn F;
    public boolean G;
    public final fn H;
    public long I;
    public rs8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public ysb N;
    public final lf0 a;
    public final a99 b;
    public final kua c;
    public final mi2 d;
    public final hma e;
    public ima f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public jma(int i, ewb ewbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = djc.t0;
        r63 r63Var = r63.h;
        this.F = new fn(this, 0L, 350L, r63Var);
        this.H = new fn(this, 0L, 350L, r63Var);
        this.L = new Paint();
        this.E = ewbVar;
        this.e = new hma(this, ewbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(28.0f));
        if (i == 2) {
            addView(lf0Var, b1f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(lf0Var, b1f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        a99 a99Var = new a99(context, (byte) 2);
        this.b = a99Var;
        ru7.i(a99Var);
        if (this.G) {
            i2 = jwb.C6;
        } else {
            i2 = jwb.j5;
        }
        hxb.X(a99Var, i2, ewbVar);
        a99Var.setTextSize(1, 12.0f);
        a99Var.setMaxLines(2);
        a99Var.setGravity(49);
        a99Var.setLines(2);
        a99Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(a99Var, b1f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        hxb.W(kuaVar, jwb.j5, ewbVar);
        kuaVar.setTextSize(12);
        kuaVar.setMaxLines(2);
        kuaVar.setGravity(49);
        kuaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(kuaVar, b1f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        mi2 mi2Var = new mi2(21, ewbVar, context);
        this.d = mi2Var;
        mi2Var.b(jwb.B5, jwb.h5, jwb.C5);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(4);
        mi2Var.setProgressDelegate(new hj9(this, (byte) 29));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(mi2Var, b1f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = jwb.i6;
        Drawable Y = jwb.Y(jwb.w0(i3, ewbVar), am.M(2.0f), am.M(2.0f));
        dxb M = hxb.M(i3);
        setBackground(Y);
        hxb.j(this, Y, null, M, ewbVar);
    }

    public String a() {
        return jh6.M0(2131750443, null);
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
        hma hmaVar = this.e;
        hmaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        a99 a99Var = this.b;
        lf0 lf0Var = this.a;
        if (i2 == 0) {
            a99Var.setText(a());
            ima imaVar = this.f;
            if (imaVar == null) {
                ima imaVar2 = new ima(getContext(), lf0Var, true, 2131231622, this.E);
                this.f = imaVar2;
                imaVar = imaVar2;
            }
            lf0Var.n(null, null, imaVar, null);
        } else {
            boolean D = fi3.D(j);
            fn fnVar = this.H;
            fn fnVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = li7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = li7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = fi3.j(P2);
                if (this.G) {
                    i = jwb.C6;
                } else {
                    i = jwb.j5;
                }
                ewb ewbVar = this.E;
                hxb.X(a99Var, i, ewbVar);
                fnVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fnVar.a(z2);
                invalidate();
                hmaVar.q(this.h);
                if (this.n != 2) {
                    if (rjc.B(this.h)) {
                        a99Var.setText(jh6.M0(2131745922, null));
                        hmaVar.f(12);
                        lf0Var.n(null, null, hmaVar, this.h);
                    } else if (rjc.D(this.h)) {
                        a99Var.setText(jh6.M0(2131745557, null));
                        hmaVar.f(1);
                        lf0Var.n(null, null, hmaVar, this.h);
                    }
                    lf0Var.setRoundRadius(am.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = px2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && li7.s1(i3).r2(j)) {
                    m1a m1aVar = new m1a(2);
                    m1aVar.b(jwb.w0(jwb.j9, ewbVar));
                    wo2 wo2Var = new wo2(2, m1aVar);
                    wo2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(wo2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                a99Var.setText(spannableStringBuilder);
                lf0Var.g(this.h, hmaVar);
                lf0Var.setRoundRadius(am.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                fnVar2.e(true, 0.0f);
                this.I = li7.s1(i3).M1(j);
                fnVar.getClass();
                fnVar.e(true, 0.0f);
                TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    a99Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        a99Var.setText(zr4.j(i3, M0, false));
                    } else {
                        a99Var.setText(M0.title);
                    }
                } else {
                    a99Var.setText("");
                }
                if (ve2.p0(M0)) {
                    zr4.o(i3, M0, hmaVar, lf0Var);
                } else {
                    hmaVar.p(M0);
                    lf0Var.g(M0, hmaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = am.M(16.0f);
                } else {
                    M = am.M(28.0f);
                }
                lf0Var.setRoundRadius(M);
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
        kua kuaVar = this.c;
        zxa zxaVar = (zxa) kuaVar.getTag(2131296665);
        if (zxaVar != null) {
            zxaVar.d();
        }
        if (z3) {
            if (z) {
                kuaVar.l(li7.s1(this.y).A1(fi3.n(tL_forumTopic.from_id), false), false);
            } else {
                kuaVar.l(zr4.k(tL_forumTopic, kuaVar.getTextPaint(), null), false);
            }
            kuaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            zxa zxaVar2 = new zxa(new eo4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            aya ayaVar = new aya(f2);
            ayaVar.b(1500.0f);
            ayaVar.a(1.0f);
            zxaVar2.m = ayaVar;
            zxaVar2.b(new p20(this, (byte) 16));
            zxaVar2.a(new qx0(this, (byte) 13));
            kuaVar.setTag(2131296665, zxaVar2);
            zxaVar2.h();
        } else {
            a99 a99Var = this.b;
            if (z3) {
                kuaVar.setAlpha(1.0f);
                a99Var.setAlpha(0.0f);
                kuaVar.setTranslationX(0.0f);
                a99Var.setTranslationX(am.M(10.0f));
            } else {
                kuaVar.setAlpha(0.0f);
                a99Var.setAlpha(1.0f);
                kuaVar.setTranslationX(-am.M(10.0f));
                a99Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == ru7.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = li7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = li7.s1(i4).M1(this.w);
            } else {
                j = fi3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = jwb.C6;
                } else {
                    i3 = jwb.j5;
                }
                hxb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jma.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public lf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.y).b(this, ru7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.y).n(this, ru7.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        lf0 lf0Var = this.a;
        int measuredWidth = (lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft();
        int measuredHeight = (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop();
        jwb.n0.setColor(jwb.w0(jwb.B5, this.E));
        jwb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = am.M(f);
        RectF rectF = am.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, lf0Var.getRoundRadius()[0], lf0Var.getRoundRadius()[0], jwb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(f), 1073741824));
    }
}
