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
public class tla extends FrameLayout implements ut7 {
    public final nvb E;
    public final zm F;
    public boolean G;
    public final zm H;
    public long I;
    public wr8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public hsb N;
    public final gf0 a;
    public final e89 b;
    public final tta c;
    public final ii2 d;
    public final rla e;
    public sla f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public tla(int i, nvb nvbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = uic.t0;
        n63 n63Var = n63.h;
        this.F = new zm(this, 0L, 350L, n63Var);
        this.H = new zm(this, 0L, 350L, n63Var);
        this.L = new Paint();
        this.E = nvbVar;
        this.e = new rla(this, nvbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(28.0f));
        if (i == 2) {
            addView(gf0Var, n0f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(gf0Var, n0f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        e89 e89Var = new e89(context, (byte) 2);
        this.b = e89Var;
        yt7.i(e89Var);
        if (this.G) {
            i2 = svb.C6;
        } else {
            i2 = svb.j5;
        }
        qwb.X(e89Var, i2, nvbVar);
        e89Var.setTextSize(1, 12.0f);
        e89Var.setMaxLines(2);
        e89Var.setGravity(49);
        e89Var.setLines(2);
        e89Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(e89Var, n0f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        qwb.W(ttaVar, svb.j5, nvbVar);
        ttaVar.setTextSize(12);
        ttaVar.setMaxLines(2);
        ttaVar.setGravity(49);
        ttaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(ttaVar, n0f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.d = ii2Var;
        ii2Var.b(svb.B5, svb.h5, svb.C5);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(4);
        ii2Var.setProgressDelegate(new am9(this, (byte) 27));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(ii2Var, n0f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = svb.i6;
        Drawable Y = svb.Y(svb.w0(i3, nvbVar), ul.M(2.0f), ul.M(2.0f));
        mwb M = qwb.M(i3);
        setBackground(Y);
        qwb.j(this, Y, null, M, nvbVar);
    }

    public String a() {
        return fg6.M0(2131750442, null);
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
        rla rlaVar = this.e;
        rlaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        e89 e89Var = this.b;
        gf0 gf0Var = this.a;
        if (i2 == 0) {
            e89Var.setText(a());
            sla slaVar = this.f;
            if (slaVar == null) {
                sla slaVar2 = new sla(getContext(), gf0Var, true, 2131231622, this.E);
                this.f = slaVar2;
                slaVar = slaVar2;
            }
            gf0Var.n(null, null, slaVar, null);
        } else {
            boolean D = ai3.D(j);
            zm zmVar = this.H;
            zm zmVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = qh7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = qh7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = ai3.j(P2);
                if (this.G) {
                    i = svb.C6;
                } else {
                    i = svb.j5;
                }
                nvb nvbVar = this.E;
                qwb.X(e89Var, i, nvbVar);
                zmVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zmVar.a(z2);
                invalidate();
                rlaVar.q(this.h);
                if (this.n != 2) {
                    if (ijc.B(this.h)) {
                        e89Var.setText(fg6.M0(2131745939, null));
                        rlaVar.f(12);
                        gf0Var.n(null, null, rlaVar, this.h);
                    } else if (ijc.D(this.h)) {
                        e89Var.setText(fg6.M0(2131745574, null));
                        rlaVar.f(1);
                        gf0Var.n(null, null, rlaVar, this.h);
                    }
                    gf0Var.setRoundRadius(ul.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = nx2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && qh7.s1(i3).r2(j)) {
                    a1a a1aVar = new a1a(2);
                    a1aVar.b(svb.w0(svb.j9, nvbVar));
                    ro2 ro2Var = new ro2(2, a1aVar);
                    ro2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(ro2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                e89Var.setText(spannableStringBuilder);
                gf0Var.g(this.h, rlaVar);
                gf0Var.setRoundRadius(ul.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                zmVar2.e(true, 0.0f);
                this.I = qh7.s1(i3).M1(j);
                zmVar.getClass();
                zmVar.e(true, 0.0f);
                TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    e89Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        e89Var.setText(vr4.j(i3, M0, false));
                    } else {
                        e89Var.setText(M0.title);
                    }
                } else {
                    e89Var.setText("");
                }
                if (se2.p0(M0)) {
                    vr4.o(i3, M0, rlaVar, gf0Var);
                } else {
                    rlaVar.p(M0);
                    gf0Var.g(M0, rlaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = ul.M(16.0f);
                } else {
                    M = ul.M(28.0f);
                }
                gf0Var.setRoundRadius(M);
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
        tta ttaVar = this.c;
        jxa jxaVar = (jxa) ttaVar.getTag(2131296665);
        if (jxaVar != null) {
            jxaVar.d();
        }
        if (z3) {
            if (z) {
                ttaVar.l(qh7.s1(this.y).A1(ai3.n(tL_forumTopic.from_id), false), false);
            } else {
                ttaVar.l(vr4.k(tL_forumTopic, ttaVar.getTextPaint(), null), false);
            }
            ttaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            jxa jxaVar2 = new jxa(new ao4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            kxa kxaVar = new kxa(f2);
            kxaVar.b(1500.0f);
            kxaVar.a(1.0f);
            jxaVar2.m = kxaVar;
            jxaVar2.b(new l20(this, (byte) 16));
            jxaVar2.a(new lx0(this, (byte) 13));
            ttaVar.setTag(2131296665, jxaVar2);
            jxaVar2.h();
        } else {
            e89 e89Var = this.b;
            if (z3) {
                ttaVar.setAlpha(1.0f);
                e89Var.setAlpha(0.0f);
                ttaVar.setTranslationX(0.0f);
                e89Var.setTranslationX(ul.M(10.0f));
            } else {
                ttaVar.setAlpha(0.0f);
                e89Var.setAlpha(1.0f);
                ttaVar.setTranslationX(-ul.M(10.0f));
                e89Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == yt7.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = qh7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = qh7.s1(i4).M1(this.w);
            } else {
                j = ai3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = svb.C6;
                } else {
                    i3 = svb.j5;
                }
                qwb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public gf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.y).b(this, yt7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.y).n(this, yt7.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        gf0 gf0Var = this.a;
        int measuredWidth = (gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft();
        int measuredHeight = (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop();
        svb.n0.setColor(svb.w0(svb.B5, this.E));
        svb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = ul.M(f);
        RectF rectF = ul.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, gf0Var.getRoundRadius()[0], gf0Var.getRoundRadius()[0], svb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(f), 1073741824));
    }
}
