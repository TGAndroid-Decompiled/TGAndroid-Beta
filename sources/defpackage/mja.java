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
public class mja extends FrameLayout implements kr7 {
    public final atb E;
    public final lm F;
    public boolean G;
    public final lm H;
    public long I;
    public rp8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public upb N;
    public final ne0 a;
    public final u59 b;
    public final era c;
    public final qh2 d;
    public final kja e;
    public lja f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public mja(int i, atb atbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = dgc.t0;
        q53 q53Var = q53.h;
        this.F = new lm(this, 0L, 350L, q53Var);
        this.H = new lm(this, 0L, 350L, q53Var);
        this.L = new Paint();
        this.E = atbVar;
        this.e = new kja(this, atbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(28.0f));
        if (i == 2) {
            addView(ne0Var, vxe.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(ne0Var, vxe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        u59 u59Var = new u59(context, (byte) 2);
        this.b = u59Var;
        or7.i(u59Var);
        if (this.G) {
            i2 = etb.C6;
        } else {
            i2 = etb.j5;
        }
        cub.X(u59Var, i2, atbVar);
        u59Var.setTextSize(1, 12.0f);
        u59Var.setMaxLines(2);
        u59Var.setGravity(49);
        u59Var.setLines(2);
        u59Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(u59Var, vxe.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        era eraVar = new era(context);
        this.c = eraVar;
        cub.W(eraVar, etb.j5, atbVar);
        eraVar.setTextSize(12);
        eraVar.setMaxLines(2);
        eraVar.setGravity(49);
        eraVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(eraVar, vxe.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        qh2 qh2Var = new qh2(21, atbVar, context);
        this.d = qh2Var;
        qh2Var.b(etb.B5, etb.h5, etb.C5);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(4);
        qh2Var.setProgressDelegate(new tj9(this, (byte) 27));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(qh2Var, vxe.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = etb.i6;
        Drawable Y = etb.Y(etb.v0(i3, atbVar), gl.M(2.0f), gl.M(2.0f));
        ytb M = cub.M(i3);
        setBackground(Y);
        cub.j(this, Y, null, M, atbVar);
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
        kja kjaVar = this.e;
        kjaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        u59 u59Var = this.b;
        ne0 ne0Var = this.a;
        if (i2 == 0) {
            u59Var.setText(a());
            lja ljaVar = this.f;
            if (ljaVar == null) {
                lja ljaVar2 = new lja(getContext(), ne0Var, true, 2131231622, this.E);
                this.f = ljaVar2;
                ljaVar = ljaVar2;
            }
            ne0Var.n(null, null, ljaVar, null);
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
                    i = etb.C6;
                } else {
                    i = etb.j5;
                }
                atb atbVar = this.E;
                cub.X(u59Var, i, atbVar);
                lmVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lmVar.a(z2);
                invalidate();
                kjaVar.q(this.h);
                if (this.n != 2) {
                    if (rgc.B(this.h)) {
                        u59Var.setText(ue6.M0(2131745983, null));
                        kjaVar.f(12);
                        ne0Var.n(null, null, kjaVar, this.h);
                    } else if (rgc.D(this.h)) {
                        u59Var.setText(ue6.M0(2131745619, null));
                        kjaVar.f(1);
                        ne0Var.n(null, null, kjaVar, this.h);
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
                    sy9 sy9Var = new sy9(2);
                    sy9Var.b(etb.v0(etb.j9, atbVar));
                    zn2 zn2Var = new zn2(2, sy9Var);
                    zn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(zn2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                u59Var.setText(spannableStringBuilder);
                ne0Var.g(this.h, kjaVar);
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
                    u59Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        u59Var.setText(qq4.j(i3, M0, false));
                    } else {
                        u59Var.setText(M0.title);
                    }
                } else {
                    u59Var.setText("");
                }
                if (ae2.p0(M0)) {
                    qq4.o(i3, M0, kjaVar, ne0Var);
                } else {
                    kjaVar.p(M0);
                    ne0Var.g(M0, kjaVar);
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
        era eraVar = this.c;
        uua uuaVar = (uua) eraVar.getTag(2131296665);
        if (uuaVar != null) {
            uuaVar.d();
        }
        if (z3) {
            if (z) {
                eraVar.l(fg7.s1(this.y).A1(bh3.n(tL_forumTopic.from_id), false), false);
            } else {
                eraVar.l(qq4.k(tL_forumTopic, eraVar.getTextPaint(), null), false);
            }
            eraVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            uua uuaVar2 = new uua(new vm4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            vua vuaVar = new vua(f2);
            vuaVar.b(1500.0f);
            vuaVar.a(1.0f);
            uuaVar2.m = vuaVar;
            uuaVar2.b(new s10(this, (byte) 16));
            uuaVar2.a(new tw0(this, (byte) 13));
            eraVar.setTag(2131296665, uuaVar2);
            uuaVar2.h();
        } else {
            u59 u59Var = this.b;
            if (z3) {
                eraVar.setAlpha(1.0f);
                u59Var.setAlpha(0.0f);
                eraVar.setTranslationX(0.0f);
                u59Var.setTranslationX(gl.M(10.0f));
            } else {
                eraVar.setAlpha(0.0f);
                u59Var.setAlpha(1.0f);
                eraVar.setTranslationX(-gl.M(10.0f));
                u59Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == or7.j3) {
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
                    i3 = etb.C6;
                } else {
                    i3 = etb.j5;
                }
                cub.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mja.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        or7.f(this.y).b(this, or7.j3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.y).n(this, or7.j3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ne0 ne0Var = this.a;
        int measuredWidth = (ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft();
        int measuredHeight = (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop();
        etb.n0.setColor(etb.v0(etb.B5, this.E));
        etb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = gl.M(f);
        RectF rectF = gl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, ne0Var.getRoundRadius()[0], ne0Var.getRoundRadius()[0], etb.n0);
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
