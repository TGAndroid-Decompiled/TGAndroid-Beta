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
public class aha extends FrameLayout implements ap7 {
    public final kqb E;
    public final lm F;
    public boolean G;
    public final lm H;
    public long I;
    public dn8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public enb N;
    public final de0 a;
    public final k39 b;
    public final qoa c;
    public final xg2 d;
    public final yga e;
    public zga f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public aha(int i, kqb kqbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = pdc.t0;
        t43 t43Var = t43.h;
        this.F = new lm(this, 0L, 350L, t43Var);
        this.H = new lm(this, 0L, 350L, t43Var);
        this.L = new Paint();
        this.E = kqbVar;
        this.e = new yga(this, kqbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(28.0f));
        if (i == 2) {
            addView(de0Var, que.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(de0Var, que.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        k39 k39Var = new k39(context, (byte) 2);
        this.b = k39Var;
        ep7.i(k39Var);
        if (this.G) {
            i2 = pqb.C6;
        } else {
            i2 = pqb.j5;
        }
        nrb.X(k39Var, i2, kqbVar);
        k39Var.setTextSize(1, 12.0f);
        k39Var.setMaxLines(2);
        k39Var.setGravity(49);
        k39Var.setLines(2);
        k39Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(k39Var, que.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        nrb.W(qoaVar, pqb.j5, kqbVar);
        qoaVar.setTextSize(12);
        qoaVar.setMaxLines(2);
        qoaVar.setGravity(49);
        qoaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(qoaVar, que.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        xg2 xg2Var = new xg2(21, kqbVar, context);
        this.d = xg2Var;
        xg2Var.b(pqb.B5, pqb.h5, pqb.C5);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(4);
        xg2Var.setProgressDelegate(new ud9(this, (byte) 28));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(xg2Var, que.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = pqb.i6;
        Drawable Y = pqb.Y(pqb.v0(i3, kqbVar), gl.M(2.0f), gl.M(2.0f));
        jrb M = nrb.M(i3);
        setBackground(Y);
        nrb.j(this, Y, null, M, kqbVar);
    }

    public String a() {
        return sc6.M0(2131750441, null);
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
        yga ygaVar = this.e;
        ygaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        k39 k39Var = this.b;
        de0 de0Var = this.a;
        if (i2 == 0) {
            k39Var.setText(a());
            zga zgaVar = this.f;
            if (zgaVar == null) {
                zga zgaVar2 = new zga(getContext(), de0Var, true, 2131231622, this.E);
                this.f = zgaVar2;
                zgaVar = zgaVar2;
            }
            de0Var.n(null, null, zgaVar, null);
        } else {
            boolean D = fg3.D(j);
            lm lmVar = this.H;
            lm lmVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = ce7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = ce7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = fg3.j(P2);
                if (this.G) {
                    i = pqb.C6;
                } else {
                    i = pqb.j5;
                }
                kqb kqbVar = this.E;
                nrb.X(k39Var, i, kqbVar);
                lmVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lmVar.a(z2);
                invalidate();
                ygaVar.q(this.h);
                if (this.n != 2) {
                    if (cec.B(this.h)) {
                        k39Var.setText(sc6.M0(2131745985, null));
                        ygaVar.f(12);
                        de0Var.n(null, null, ygaVar, this.h);
                    } else if (cec.D(this.h)) {
                        k39Var.setText(sc6.M0(2131745621, null));
                        ygaVar.f(1);
                        de0Var.n(null, null, ygaVar, this.h);
                    }
                    de0Var.setRoundRadius(gl.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = uv2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && ce7.s1(i3).r2(j)) {
                    hw9 hw9Var = new hw9(2);
                    hw9Var.b(pqb.v0(pqb.j9, kqbVar));
                    fn2 fn2Var = new fn2(2, hw9Var);
                    fn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(fn2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                k39Var.setText(spannableStringBuilder);
                de0Var.g(this.h, ygaVar);
                de0Var.setRoundRadius(gl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                lmVar2.e(true, 0.0f);
                this.I = ce7.s1(i3).M1(j);
                lmVar.getClass();
                lmVar.e(true, 0.0f);
                TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    k39Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        k39Var.setText(pp4.j(i3, M0, false));
                    } else {
                        k39Var.setText(M0.title);
                    }
                } else {
                    k39Var.setText("");
                }
                if (fd2.p0(M0)) {
                    pp4.o(i3, M0, ygaVar, de0Var);
                } else {
                    ygaVar.p(M0);
                    de0Var.g(M0, ygaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = gl.M(16.0f);
                } else {
                    M = gl.M(28.0f);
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
        qoa qoaVar = this.c;
        hsa hsaVar = (hsa) qoaVar.getTag(2131296665);
        if (hsaVar != null) {
            hsaVar.d();
        }
        if (z3) {
            if (z) {
                qoaVar.l(ce7.s1(this.y).A1(fg3.n(tL_forumTopic.from_id), false), false);
            } else {
                qoaVar.l(pp4.k(tL_forumTopic, qoaVar.getTextPaint(), null), false);
            }
            qoaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            hsa hsaVar2 = new hsa(new tl4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            isa isaVar = new isa(f2);
            isaVar.b(1500.0f);
            isaVar.a(1.0f);
            hsaVar2.m = isaVar;
            hsaVar2.b(new h10(this, (byte) 17));
            hsaVar2.a(new iw0(this, (byte) 12));
            qoaVar.setTag(2131296665, hsaVar2);
            hsaVar2.h();
        } else {
            k39 k39Var = this.b;
            if (z3) {
                qoaVar.setAlpha(1.0f);
                k39Var.setAlpha(0.0f);
                qoaVar.setTranslationX(0.0f);
                k39Var.setTranslationX(gl.M(10.0f));
            } else {
                qoaVar.setAlpha(0.0f);
                k39Var.setAlpha(1.0f);
                qoaVar.setTranslationX(-gl.M(10.0f));
                k39Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == ep7.k3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = ce7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = ce7.s1(i4).M1(this.w);
            } else {
                j = fg3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = pqb.C6;
                } else {
                    i3 = pqb.j5;
                }
                nrb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aha.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        ep7.f(this.y).b(this, ep7.k3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.y).n(this, ep7.k3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        de0 de0Var = this.a;
        int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
        int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
        pqb.n0.setColor(pqb.v0(pqb.B5, this.E));
        pqb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = gl.M(f);
        RectF rectF = gl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, de0Var.getRoundRadius()[0], de0Var.getRoundRadius()[0], pqb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(f), 1073741824));
    }
}
