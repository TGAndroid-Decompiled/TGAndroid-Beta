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
public class hha extends FrameLayout implements kp7 {
    public final wqb E;
    public final mn F;
    public boolean G;
    public final mn H;
    public long I;
    public mn8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public qnb N;
    public final df0 a;
    public final r39 b;
    public final yoa c;
    public final vh2 d;
    public final fha e;
    public gha f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public hha(int i, wqb wqbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = aec.t0;
        r53 r53Var = r53.h;
        this.F = new mn(this, 0L, 350L, r53Var);
        this.H = new mn(this, 0L, 350L, r53Var);
        this.L = new Paint();
        this.E = wqbVar;
        this.e = new fha(this, wqbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(28.0f));
        if (i == 2) {
            addView(df0Var, dve.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(df0Var, dve.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        r39 r39Var = new r39(context, (byte) 2);
        this.b = r39Var;
        op7.i(r39Var);
        if (this.G) {
            i2 = brb.C6;
        } else {
            i2 = brb.j5;
        }
        asb.X(r39Var, i2, wqbVar);
        r39Var.setTextSize(1, 12.0f);
        r39Var.setMaxLines(2);
        r39Var.setGravity(49);
        r39Var.setLines(2);
        r39Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(r39Var, dve.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        asb.W(yoaVar, brb.j5, wqbVar);
        yoaVar.setTextSize(12);
        yoaVar.setMaxLines(2);
        yoaVar.setGravity(49);
        yoaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(yoaVar, dve.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.d = vh2Var;
        vh2Var.b(brb.B5, brb.h5, brb.C5);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(4);
        vh2Var.setProgressDelegate(new eha(this, (byte) 0));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(vh2Var, dve.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = brb.i6;
        Drawable Y = brb.Y(brb.v0(i3, wqbVar), hm.L(2.0f), hm.L(2.0f));
        wrb M = asb.M(i3);
        setBackground(Y);
        asb.j(this, Y, null, M, wqbVar);
    }

    public String a() {
        return nd6.M0(2131750417, null);
    }

    public final void b(boolean z, boolean z2) {
        this.d.a(z, z2);
        if (!z) {
            d(null, false, true);
        }
    }

    public final void c(long j, boolean z, CharSequence charSequence) {
        int L;
        int i;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder = charSequence;
        fha fhaVar = this.e;
        fhaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        r39 r39Var = this.b;
        df0 df0Var = this.a;
        if (i2 == 0) {
            r39Var.setText(a());
            gha ghaVar = this.f;
            if (ghaVar == null) {
                gha ghaVar2 = new gha(getContext(), df0Var, true, 2131231620, this.E);
                this.f = ghaVar2;
                ghaVar = ghaVar2;
            }
            df0Var.n(null, null, ghaVar, null);
        } else {
            boolean D = fh3.D(j);
            mn mnVar = this.H;
            mn mnVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = ye7.t1(i3).Y1(Long.valueOf(j));
                TL_account.RequirementToContact Q2 = ye7.t1(i3).Q2(j);
                this.G = Q2 instanceof TL_account.requirementToContactPremium;
                this.I = fh3.j(Q2);
                if (this.G) {
                    i = brb.C6;
                } else {
                    i = brb.j5;
                }
                wqb wqbVar = this.E;
                asb.X(r39Var, i, wqbVar);
                mnVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mnVar.a(z2);
                invalidate();
                fhaVar.q(this.h);
                if (this.n != 2) {
                    if (nec.B(this.h)) {
                        r39Var.setText(nd6.M0(2131745961, null));
                        fhaVar.f(12);
                        df0Var.n(null, null, fhaVar, this.h);
                    } else if (nec.D(this.h)) {
                        r39Var.setText(nd6.M0(2131745597, null));
                        fhaVar.f(1);
                        df0Var.n(null, null, fhaVar, this.h);
                    }
                    df0Var.setRoundRadius(hm.L(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = rw2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && ye7.t1(i3).s2(j)) {
                    rw9 rw9Var = new rw9(2);
                    rw9Var.b(brb.v0(brb.j9, wqbVar));
                    do2 do2Var = new do2(2, rw9Var);
                    do2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(do2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                r39Var.setText(spannableStringBuilder);
                df0Var.g(this.h, fhaVar);
                df0Var.setRoundRadius(hm.L(28.0f));
            } else {
                this.h = null;
                this.G = false;
                mnVar2.e(true, 0.0f);
                this.I = ye7.t1(i3).N1(j);
                mnVar.getClass();
                mnVar.e(true, 0.0f);
                TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    r39Var.setText(spannableStringBuilder);
                } else if (N0 != null) {
                    if (N0.monoforum) {
                        r39Var.setText(up4.j(i3, N0, false));
                    } else {
                        r39Var.setText(N0.title);
                    }
                } else {
                    r39Var.setText("");
                }
                if (de2.p0(N0)) {
                    up4.o(i3, N0, fhaVar, df0Var);
                } else {
                    fhaVar.p(N0);
                    df0Var.g(N0, fhaVar);
                }
                if (N0 != null && (N0.forum || N0.monoforum)) {
                    L = hm.L(16.0f);
                } else {
                    L = hm.L(28.0f);
                }
                df0Var.setRoundRadius(L);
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
        yoa yoaVar = this.c;
        qsa qsaVar = (qsa) yoaVar.getTag(2131296665);
        if (qsaVar != null) {
            qsaVar.d();
        }
        if (z3) {
            if (z) {
                yoaVar.l(ye7.t1(this.y).B1(fh3.n(tL_forumTopic.from_id), false), false);
            } else {
                yoaVar.l(up4.k(tL_forumTopic, yoaVar.getTextPaint(), null), false);
            }
            yoaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            qsa qsaVar2 = new qsa(new bm4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            rsa rsaVar = new rsa(f2);
            rsaVar.b(1500.0f);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            qsaVar2.b(new h20(this, (byte) 17));
            qsaVar2.a(new hx0(this, (byte) 12));
            yoaVar.setTag(2131296665, qsaVar2);
            qsaVar2.h();
        } else {
            r39 r39Var = this.b;
            if (z3) {
                yoaVar.setAlpha(1.0f);
                r39Var.setAlpha(0.0f);
                yoaVar.setTranslationX(0.0f);
                r39Var.setTranslationX(hm.L(10.0f));
            } else {
                yoaVar.setAlpha(0.0f);
                r39Var.setAlpha(1.0f);
                yoaVar.setTranslationX(-hm.L(10.0f));
                r39Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == op7.j3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = ye7.t1(i4).Q2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = ye7.t1(i4).N1(this.w);
            } else {
                j = fh3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = brb.C6;
                } else {
                    i3 = brb.j5;
                }
                asb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hha.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public df0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.y).b(this, op7.j3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.y).n(this, op7.j3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        df0 df0Var = this.a;
        int measuredWidth = (df0Var.getMeasuredWidth() / 2) + df0Var.getLeft();
        int measuredHeight = (df0Var.getMeasuredHeight() / 2) + df0Var.getTop();
        brb.n0.setColor(brb.v0(brb.B5, this.E));
        brb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int L = hm.L(f);
        RectF rectF = hm.P;
        rectF.set(measuredWidth - L, measuredHeight - L, measuredWidth + L, measuredHeight + L);
        canvas.drawRoundRect(rectF, df0Var.getRoundRadius()[0], df0Var.getRoundRadius()[0], brb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(f), 1073741824));
    }
}
