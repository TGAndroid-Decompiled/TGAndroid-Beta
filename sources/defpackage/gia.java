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
public class gia extends FrameLayout implements hq7 {
    public final trb E;
    public final mm F;
    public boolean G;
    public final mm H;
    public long I;
    public lo8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public mob N;
    public final de0 a;
    public final q49 b;
    public final xpa c;
    public final yg2 d;
    public final eia e;
    public fia f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public gia(int i, trb trbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = wec.t0;
        v43 v43Var = v43.h;
        this.F = new mm(this, 0L, 350L, v43Var);
        this.H = new mm(this, 0L, 350L, v43Var);
        this.L = new Paint();
        this.E = trbVar;
        this.e = new eia(this, trbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(28.0f));
        if (i == 2) {
            addView(de0Var, rwe.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(de0Var, rwe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        q49 q49Var = new q49(context, (byte) 2);
        this.b = q49Var;
        lq7.i(q49Var);
        if (this.G) {
            i2 = xrb.C6;
        } else {
            i2 = xrb.j5;
        }
        vsb.X(q49Var, i2, trbVar);
        q49Var.setTextSize(1, 12.0f);
        q49Var.setMaxLines(2);
        q49Var.setGravity(49);
        q49Var.setLines(2);
        q49Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(q49Var, rwe.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        vsb.W(xpaVar, xrb.j5, trbVar);
        xpaVar.setTextSize(12);
        xpaVar.setMaxLines(2);
        xpaVar.setGravity(49);
        xpaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(xpaVar, rwe.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        yg2 yg2Var = new yg2(21, trbVar, context);
        this.d = yg2Var;
        yg2Var.b(xrb.B5, xrb.h5, xrb.C5);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(4);
        yg2Var.setProgressDelegate(new pi9(this, (byte) 27));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(yg2Var, rwe.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = xrb.i6;
        Drawable Y = xrb.Y(xrb.v0(i3, trbVar), hl.M(2.0f), hl.M(2.0f));
        rsb M = vsb.M(i3);
        setBackground(Y);
        vsb.j(this, Y, null, M, trbVar);
    }

    public String a() {
        return xd6.M0(2131750441, null);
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
        eia eiaVar = this.e;
        eiaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        q49 q49Var = this.b;
        de0 de0Var = this.a;
        if (i2 == 0) {
            q49Var.setText(a());
            fia fiaVar = this.f;
            if (fiaVar == null) {
                fia fiaVar2 = new fia(getContext(), de0Var, true, 2131231622, this.E);
                this.f = fiaVar2;
                fiaVar = fiaVar2;
            }
            de0Var.n(null, null, fiaVar, null);
        } else {
            boolean D = ig3.D(j);
            mm mmVar = this.H;
            mm mmVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = ef7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = ef7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = ig3.j(P2);
                if (this.G) {
                    i = xrb.C6;
                } else {
                    i = xrb.j5;
                }
                trb trbVar = this.E;
                vsb.X(q49Var, i, trbVar);
                mmVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mmVar.a(z2);
                invalidate();
                eiaVar.q(this.h);
                if (this.n != 2) {
                    if (jfc.B(this.h)) {
                        q49Var.setText(xd6.M0(2131745985, null));
                        eiaVar.f(12);
                        de0Var.n(null, null, eiaVar, this.h);
                    } else if (jfc.D(this.h)) {
                        q49Var.setText(xd6.M0(2131745621, null));
                        eiaVar.f(1);
                        de0Var.n(null, null, eiaVar, this.h);
                    }
                    de0Var.setRoundRadius(hl.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = wv2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && ef7.s1(i3).r2(j)) {
                    px9 px9Var = new px9(2);
                    px9Var.b(xrb.v0(xrb.j9, trbVar));
                    gn2 gn2Var = new gn2(2, px9Var);
                    gn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(gn2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                q49Var.setText(spannableStringBuilder);
                de0Var.g(this.h, eiaVar);
                de0Var.setRoundRadius(hl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                mmVar2.e(true, 0.0f);
                this.I = ef7.s1(i3).M1(j);
                mmVar.getClass();
                mmVar.e(true, 0.0f);
                TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    q49Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        q49Var.setText(up4.j(i3, M0, false));
                    } else {
                        q49Var.setText(M0.title);
                    }
                } else {
                    q49Var.setText("");
                }
                if (gd2.p0(M0)) {
                    up4.o(i3, M0, eiaVar, de0Var);
                } else {
                    eiaVar.p(M0);
                    de0Var.g(M0, eiaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = hl.M(16.0f);
                } else {
                    M = hl.M(28.0f);
                }
                de0Var.setRoundRadius(M);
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
        xpa xpaVar = this.c;
        pta ptaVar = (pta) xpaVar.getTag(2131296665);
        if (ptaVar != null) {
            ptaVar.d();
        }
        if (z3) {
            if (z) {
                xpaVar.l(ef7.s1(this.y).A1(ig3.n(tL_forumTopic.from_id), false), false);
            } else {
                xpaVar.l(up4.k(tL_forumTopic, xpaVar.getTextPaint(), null), false);
            }
            xpaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            pta ptaVar2 = new pta(new yl4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            qta qtaVar = new qta(f2);
            qtaVar.b(1500.0f);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            ptaVar2.b(new h10(this, (byte) 17));
            ptaVar2.a(new iw0(this, (byte) 12));
            xpaVar.setTag(2131296665, ptaVar2);
            ptaVar2.h();
        } else {
            q49 q49Var = this.b;
            if (z3) {
                xpaVar.setAlpha(1.0f);
                q49Var.setAlpha(0.0f);
                xpaVar.setTranslationX(0.0f);
                q49Var.setTranslationX(hl.M(10.0f));
            } else {
                xpaVar.setAlpha(0.0f);
                q49Var.setAlpha(1.0f);
                xpaVar.setTranslationX(-hl.M(10.0f));
                q49Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == lq7.j3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = ef7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = ef7.s1(i4).M1(this.w);
            } else {
                j = ig3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = xrb.C6;
                } else {
                    i3 = xrb.j5;
                }
                vsb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gia.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public de0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.y).b(this, lq7.j3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.y).n(this, lq7.j3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        de0 de0Var = this.a;
        int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
        int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
        xrb.n0.setColor(xrb.v0(xrb.B5, this.E));
        xrb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = hl.M(f);
        RectF rectF = hl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, de0Var.getRoundRadius()[0], de0Var.getRoundRadius()[0], xrb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(f), 1073741824));
    }
}
