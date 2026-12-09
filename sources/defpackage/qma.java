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
public class qma extends FrameLayout implements zu7 {
    public final iwb E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public bt8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public dtb N;
    public final lf0 a;
    public final j99 b;
    public final qua c;
    public final mi2 d;
    public final oma e;
    public pma f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public qma(int i, iwb iwbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = njc.t0;
        t63 t63Var = t63.h;
        this.F = new gn(this, 0L, 350L, t63Var);
        this.H = new gn(this, 0L, 350L, t63Var);
        this.L = new Paint();
        this.E = iwbVar;
        this.e = new oma(this, iwbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(28.0f));
        if (i == 2) {
            addView(lf0Var, k1f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(lf0Var, k1f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        j99 j99Var = new j99(context, (byte) 2);
        this.b = j99Var;
        dv7.i(j99Var);
        if (this.G) {
            i2 = nwb.C6;
        } else {
            i2 = nwb.j5;
        }
        lxb.X(j99Var, i2, iwbVar);
        j99Var.setTextSize(1, 12.0f);
        j99Var.setMaxLines(2);
        j99Var.setGravity(49);
        j99Var.setLines(2);
        j99Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(j99Var, k1f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        qua quaVar = new qua(context);
        this.c = quaVar;
        lxb.W(quaVar, nwb.j5, iwbVar);
        quaVar.setTextSize(12);
        quaVar.setMaxLines(2);
        quaVar.setGravity(49);
        quaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(quaVar, k1f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        mi2 mi2Var = new mi2(21, iwbVar, context);
        this.d = mi2Var;
        mi2Var.b(nwb.B5, nwb.h5, nwb.C5);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(4);
        mi2Var.setProgressDelegate(new qj9(this, (byte) 28));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(mi2Var, k1f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = nwb.i6;
        Drawable Y = nwb.Y(nwb.w0(i3, iwbVar), bm.M(2.0f), bm.M(2.0f));
        hxb M = lxb.M(i3);
        setBackground(Y);
        lxb.j(this, Y, null, M, iwbVar);
    }

    public String a() {
        return kh6.M0(2131750442, null);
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
        oma omaVar = this.e;
        omaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        j99 j99Var = this.b;
        lf0 lf0Var = this.a;
        if (i2 == 0) {
            j99Var.setText(a());
            pma pmaVar = this.f;
            if (pmaVar == null) {
                pma pmaVar2 = new pma(getContext(), lf0Var, true, 2131231622, this.E);
                this.f = pmaVar2;
                pmaVar = pmaVar2;
            }
            lf0Var.n(null, null, pmaVar, null);
        } else {
            boolean D = gi3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = xi7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = xi7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = gi3.j(P2);
                if (this.G) {
                    i = nwb.C6;
                } else {
                    i = nwb.j5;
                }
                iwb iwbVar = this.E;
                lxb.X(j99Var, i, iwbVar);
                gnVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gnVar.a(z2);
                invalidate();
                omaVar.q(this.h);
                if (this.n != 2) {
                    if (bkc.B(this.h)) {
                        j99Var.setText(kh6.M0(2131745930, null));
                        omaVar.f(12);
                        lf0Var.n(null, null, omaVar, this.h);
                    } else if (bkc.D(this.h)) {
                        j99Var.setText(kh6.M0(2131745565, null));
                        omaVar.f(1);
                        lf0Var.n(null, null, omaVar, this.h);
                    }
                    lf0Var.setRoundRadius(bm.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = sx2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && xi7.s1(i3).r2(j)) {
                    v1a v1aVar = new v1a(2);
                    v1aVar.b(nwb.w0(nwb.j9, iwbVar));
                    wo2 wo2Var = new wo2(2, v1aVar);
                    wo2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(wo2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                j99Var.setText(spannableStringBuilder);
                lf0Var.g(this.h, omaVar);
                lf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.e(true, 0.0f);
                this.I = xi7.s1(i3).M1(j);
                gnVar.getClass();
                gnVar.e(true, 0.0f);
                TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    j99Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        j99Var.setText(bs4.j(i3, M0, false));
                    } else {
                        j99Var.setText(M0.title);
                    }
                } else {
                    j99Var.setText("");
                }
                if (we2.p0(M0)) {
                    bs4.o(i3, M0, omaVar, lf0Var);
                } else {
                    omaVar.p(M0);
                    lf0Var.g(M0, omaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = bm.M(16.0f);
                } else {
                    M = bm.M(28.0f);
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
        qua quaVar = this.c;
        fya fyaVar = (fya) quaVar.getTag(2131296665);
        if (fyaVar != null) {
            fyaVar.d();
        }
        if (z3) {
            if (z) {
                quaVar.l(xi7.s1(this.y).A1(gi3.n(tL_forumTopic.from_id), false), false);
            } else {
                quaVar.l(bs4.k(tL_forumTopic, quaVar.getTextPaint(), null), false);
            }
            quaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            fya fyaVar2 = new fya(new fo4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            gya gyaVar = new gya(f2);
            gyaVar.b(1500.0f);
            gyaVar.a(1.0f);
            fyaVar2.m = gyaVar;
            fyaVar2.b(new q20(this, (byte) 16));
            fyaVar2.a(new qx0(this, (byte) 13));
            quaVar.setTag(2131296665, fyaVar2);
            fyaVar2.h();
        } else {
            j99 j99Var = this.b;
            if (z3) {
                quaVar.setAlpha(1.0f);
                j99Var.setAlpha(0.0f);
                quaVar.setTranslationX(0.0f);
                j99Var.setTranslationX(bm.M(10.0f));
            } else {
                quaVar.setAlpha(0.0f);
                j99Var.setAlpha(1.0f);
                quaVar.setTranslationX(-bm.M(10.0f));
                j99Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == dv7.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = xi7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = xi7.s1(i4).M1(this.w);
            } else {
                j = gi3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = nwb.C6;
                } else {
                    i3 = nwb.j5;
                }
                lxb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qma.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        dv7.f(this.y).b(this, dv7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.y).n(this, dv7.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        lf0 lf0Var = this.a;
        int measuredWidth = (lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft();
        int measuredHeight = (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop();
        nwb.n0.setColor(nwb.w0(nwb.B5, this.E));
        nwb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = bm.M(f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, lf0Var.getRoundRadius()[0], lf0Var.getRoundRadius()[0], nwb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}
