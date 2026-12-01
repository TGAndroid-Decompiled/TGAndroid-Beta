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
public class ija extends FrameLayout implements gr7 {
    public final vsb E;
    public final lm F;
    public boolean G;
    public final lm H;
    public long I;
    public np8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public ppb N;
    public final ne0 a;
    public final p59 b;
    public final ara c;
    public final qh2 d;
    public final gja e;
    public hja f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public ija(int i, vsb vsbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = yfc.t0;
        q53 q53Var = q53.h;
        this.F = new lm(this, 0L, 350L, q53Var);
        this.H = new lm(this, 0L, 350L, q53Var);
        this.L = new Paint();
        this.E = vsbVar;
        this.e = new gja(this, vsbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(28.0f));
        if (i == 2) {
            addView(ne0Var, rxe.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(ne0Var, rxe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        p59 p59Var = new p59(context, (byte) 2);
        this.b = p59Var;
        kr7.i(p59Var);
        if (this.G) {
            i2 = zsb.C6;
        } else {
            i2 = zsb.j5;
        }
        xtb.X(p59Var, i2, vsbVar);
        p59Var.setTextSize(1, 12.0f);
        p59Var.setMaxLines(2);
        p59Var.setGravity(49);
        p59Var.setLines(2);
        p59Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(p59Var, rxe.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        ara araVar = new ara(context);
        this.c = araVar;
        xtb.W(araVar, zsb.j5, vsbVar);
        araVar.setTextSize(12);
        araVar.setMaxLines(2);
        araVar.setGravity(49);
        araVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(araVar, rxe.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        qh2 qh2Var = new qh2(21, vsbVar, context);
        this.d = qh2Var;
        qh2Var.b(zsb.B5, zsb.h5, zsb.C5);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(4);
        qh2Var.setProgressDelegate(new cg9(this, (byte) 28));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(qh2Var, rxe.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = zsb.i6;
        Drawable Y = zsb.Y(zsb.v0(i3, vsbVar), gl.M(2.0f), gl.M(2.0f));
        ttb M = xtb.M(i3);
        setBackground(Y);
        xtb.j(this, Y, null, M, vsbVar);
    }

    public String a() {
        return ue6.M0(2131750441, null);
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
        gja gjaVar = this.e;
        gjaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        p59 p59Var = this.b;
        ne0 ne0Var = this.a;
        if (i2 == 0) {
            p59Var.setText(a());
            hja hjaVar = this.f;
            if (hjaVar == null) {
                hja hjaVar2 = new hja(getContext(), ne0Var, true, 2131231622, this.E);
                this.f = hjaVar2;
                hjaVar = hjaVar2;
            }
            ne0Var.n(null, null, hjaVar, null);
        } else {
            boolean D = bh3.D(j);
            lm lmVar = this.H;
            lm lmVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = fg7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = fg7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = bh3.j(P2);
                if (this.G) {
                    i = zsb.C6;
                } else {
                    i = zsb.j5;
                }
                vsb vsbVar = this.E;
                xtb.X(p59Var, i, vsbVar);
                lmVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lmVar.a(z2);
                invalidate();
                gjaVar.q(this.h);
                if (this.n != 2) {
                    if (lgc.B(this.h)) {
                        p59Var.setText(ue6.M0(2131745985, null));
                        gjaVar.f(12);
                        ne0Var.n(null, null, gjaVar, this.h);
                    } else if (lgc.D(this.h)) {
                        p59Var.setText(ue6.M0(2131745621, null));
                        gjaVar.f(1);
                        ne0Var.n(null, null, gjaVar, this.h);
                    }
                    ne0Var.setRoundRadius(gl.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = pw2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && fg7.s1(i3).r2(j)) {
                    oy9 oy9Var = new oy9(2);
                    oy9Var.b(zsb.v0(zsb.j9, vsbVar));
                    zn2 zn2Var = new zn2(2, oy9Var);
                    zn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(zn2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                p59Var.setText(spannableStringBuilder);
                ne0Var.g(this.h, gjaVar);
                ne0Var.setRoundRadius(gl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                lmVar2.e(true, 0.0f);
                this.I = fg7.s1(i3).M1(j);
                lmVar.getClass();
                lmVar.e(true, 0.0f);
                TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    p59Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        p59Var.setText(qq4.j(i3, M0, false));
                    } else {
                        p59Var.setText(M0.title);
                    }
                } else {
                    p59Var.setText("");
                }
                if (ae2.p0(M0)) {
                    qq4.o(i3, M0, gjaVar, ne0Var);
                } else {
                    gjaVar.p(M0);
                    ne0Var.g(M0, gjaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = gl.M(16.0f);
                } else {
                    M = gl.M(28.0f);
                }
                ne0Var.setRoundRadius(M);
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
        ara araVar = this.c;
        qua quaVar = (qua) araVar.getTag(2131296665);
        if (quaVar != null) {
            quaVar.d();
        }
        if (z3) {
            if (z) {
                araVar.l(fg7.s1(this.y).A1(bh3.n(tL_forumTopic.from_id), false), false);
            } else {
                araVar.l(qq4.k(tL_forumTopic, araVar.getTextPaint(), null), false);
            }
            araVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            qua quaVar2 = new qua(new vm4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            rua ruaVar = new rua(f2);
            ruaVar.b(1500.0f);
            ruaVar.a(1.0f);
            quaVar2.m = ruaVar;
            quaVar2.b(new s10(this, (byte) 16));
            quaVar2.a(new tw0(this, (byte) 13));
            araVar.setTag(2131296665, quaVar2);
            quaVar2.h();
        } else {
            p59 p59Var = this.b;
            if (z3) {
                araVar.setAlpha(1.0f);
                p59Var.setAlpha(0.0f);
                araVar.setTranslationX(0.0f);
                p59Var.setTranslationX(gl.M(10.0f));
            } else {
                araVar.setAlpha(0.0f);
                p59Var.setAlpha(1.0f);
                araVar.setTranslationX(-gl.M(10.0f));
                p59Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == kr7.j3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = fg7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = fg7.s1(i4).M1(this.w);
            } else {
                j = bh3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = zsb.C6;
                } else {
                    i3 = zsb.j5;
                }
                xtb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ija.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public ne0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.f(this.y).b(this, kr7.j3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.f(this.y).n(this, kr7.j3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ne0 ne0Var = this.a;
        int measuredWidth = (ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft();
        int measuredHeight = (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop();
        zsb.n0.setColor(zsb.v0(zsb.B5, this.E));
        zsb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = gl.M(f);
        RectF rectF = gl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, ne0Var.getRoundRadius()[0], ne0Var.getRoundRadius()[0], zsb.n0);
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
