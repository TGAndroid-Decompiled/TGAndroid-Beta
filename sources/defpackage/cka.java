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
public class cka extends FrameLayout implements as7 {
    public final stb E;
    public final um F;
    public boolean G;
    public final um H;
    public long I;
    public gq8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public nqb N;
    public final bf0 a;
    public final m69 b;
    public final ura c;
    public final ei2 d;
    public final aka e;
    public bka f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public cka(int i, stb stbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = ygc.t0;
        k63 k63Var = k63.h;
        this.F = new um(this, 0L, 350L, k63Var);
        this.H = new um(this, 0L, 350L, k63Var);
        this.L = new Paint();
        this.E = stbVar;
        this.e = new aka(this, stbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(28.0f));
        if (i == 2) {
            addView(bf0Var, sye.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(bf0Var, sye.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        m69 m69Var = new m69(context, (byte) 2);
        this.b = m69Var;
        es7.i(m69Var);
        if (this.G) {
            i2 = wtb.C6;
        } else {
            i2 = wtb.j5;
        }
        uub.X(m69Var, i2, stbVar);
        m69Var.setTextSize(1, 12.0f);
        m69Var.setMaxLines(2);
        m69Var.setGravity(49);
        m69Var.setLines(2);
        m69Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(m69Var, sye.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        ura uraVar = new ura(context);
        this.c = uraVar;
        uub.W(uraVar, wtb.j5, stbVar);
        uraVar.setTextSize(12);
        uraVar.setMaxLines(2);
        uraVar.setGravity(49);
        uraVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(uraVar, sye.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        ei2 ei2Var = new ei2(21, stbVar, context);
        this.d = ei2Var;
        ei2Var.b(wtb.B5, wtb.h5, wtb.C5);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(4);
        ei2Var.setProgressDelegate(new jk9(this, (byte) 27));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(ei2Var, sye.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = wtb.i6;
        Drawable Y = wtb.Y(wtb.v0(i3, stbVar), pl.M(2.0f), pl.M(2.0f));
        qub M = uub.M(i3);
        setBackground(Y);
        uub.j(this, Y, null, M, stbVar);
    }

    public String a() {
        return qf6.M0(2131750441, null);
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
        aka akaVar = this.e;
        akaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        m69 m69Var = this.b;
        bf0 bf0Var = this.a;
        if (i2 == 0) {
            m69Var.setText(a());
            bka bkaVar = this.f;
            if (bkaVar == null) {
                bka bkaVar2 = new bka(getContext(), bf0Var, true, 2131231622, this.E);
                this.f = bkaVar2;
                bkaVar = bkaVar2;
            }
            bf0Var.n(null, null, bkaVar, null);
        } else {
            boolean D = vh3.D(j);
            um umVar = this.H;
            um umVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = ah7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = ah7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = vh3.j(P2);
                if (this.G) {
                    i = wtb.C6;
                } else {
                    i = wtb.j5;
                }
                stb stbVar = this.E;
                uub.X(m69Var, i, stbVar);
                umVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                umVar.a(z2);
                invalidate();
                akaVar.q(this.h);
                if (this.n != 2) {
                    if (mhc.B(this.h)) {
                        m69Var.setText(qf6.M0(2131745978, null));
                        akaVar.f(12);
                        bf0Var.n(null, null, akaVar, this.h);
                    } else if (mhc.D(this.h)) {
                        m69Var.setText(qf6.M0(2131745613, null));
                        akaVar.f(1);
                        bf0Var.n(null, null, akaVar, this.h);
                    }
                    bf0Var.setRoundRadius(pl.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = jx2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && ah7.s1(i3).r2(j)) {
                    iz9 iz9Var = new iz9(2);
                    iz9Var.b(wtb.v0(wtb.j9, stbVar));
                    no2 no2Var = new no2(2, iz9Var);
                    no2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(no2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                m69Var.setText(spannableStringBuilder);
                bf0Var.g(this.h, akaVar);
                bf0Var.setRoundRadius(pl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                umVar2.e(true, 0.0f);
                this.I = ah7.s1(i3).M1(j);
                umVar.getClass();
                umVar.e(true, 0.0f);
                TLRPC.Chat M0 = ah7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    m69Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        m69Var.setText(lr4.j(i3, M0, false));
                    } else {
                        m69Var.setText(M0.title);
                    }
                } else {
                    m69Var.setText("");
                }
                if (oe2.p0(M0)) {
                    lr4.o(i3, M0, akaVar, bf0Var);
                } else {
                    akaVar.p(M0);
                    bf0Var.g(M0, akaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = pl.M(16.0f);
                } else {
                    M = pl.M(28.0f);
                }
                bf0Var.setRoundRadius(M);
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
        ura uraVar = this.c;
        nva nvaVar = (nva) uraVar.getTag(2131296665);
        if (nvaVar != null) {
            nvaVar.d();
        }
        if (z3) {
            if (z) {
                uraVar.l(ah7.s1(this.y).A1(vh3.n(tL_forumTopic.from_id), false), false);
            } else {
                uraVar.l(lr4.k(tL_forumTopic, uraVar.getTextPaint(), null), false);
            }
            uraVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            nva nvaVar2 = new nva(new qn4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            ova ovaVar = new ova(f2);
            ovaVar.b(1500.0f);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            nvaVar2.b(new g20(this, (byte) 16));
            nvaVar2.a(new gx0(this, (byte) 13));
            uraVar.setTag(2131296665, nvaVar2);
            nvaVar2.h();
        } else {
            m69 m69Var = this.b;
            if (z3) {
                uraVar.setAlpha(1.0f);
                m69Var.setAlpha(0.0f);
                uraVar.setTranslationX(0.0f);
                m69Var.setTranslationX(pl.M(10.0f));
            } else {
                uraVar.setAlpha(0.0f);
                m69Var.setAlpha(1.0f);
                uraVar.setTranslationX(-pl.M(10.0f));
                m69Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == es7.j3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = ah7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = ah7.s1(i4).M1(this.w);
            } else {
                j = vh3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = wtb.C6;
                } else {
                    i3 = wtb.j5;
                }
                uub.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cka.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public bf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.y).b(this, es7.j3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.y).n(this, es7.j3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        bf0 bf0Var = this.a;
        int measuredWidth = (bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft();
        int measuredHeight = (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop();
        wtb.n0.setColor(wtb.v0(wtb.B5, this.E));
        wtb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = pl.M(f);
        RectF rectF = pl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, bf0Var.getRoundRadius()[0], bf0Var.getRoundRadius()[0], wtb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(f), 1073741824));
    }
}
