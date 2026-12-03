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
public class bka extends FrameLayout implements zr7 {
    public final rtb E;
    public final tm F;
    public boolean G;
    public final tm H;
    public long I;
    public fq8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public mqb N;
    public final af0 a;
    public final l69 b;
    public final tra c;
    public final di2 d;
    public final zja e;
    public aka f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public bka(int i, rtb rtbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = xgc.t0;
        j63 j63Var = j63.h;
        this.F = new tm(this, 0L, 350L, j63Var);
        this.H = new tm(this, 0L, 350L, j63Var);
        this.L = new Paint();
        this.E = rtbVar;
        this.e = new zja(this, rtbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(28.0f));
        if (i == 2) {
            addView(af0Var, sye.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(af0Var, sye.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        l69 l69Var = new l69(context, (byte) 2);
        this.b = l69Var;
        ds7.i(l69Var);
        if (this.G) {
            i2 = wtb.C6;
        } else {
            i2 = wtb.j5;
        }
        uub.X(l69Var, i2, rtbVar);
        l69Var.setTextSize(1, 12.0f);
        l69Var.setMaxLines(2);
        l69Var.setGravity(49);
        l69Var.setLines(2);
        l69Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(l69Var, sye.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        tra traVar = new tra(context);
        this.c = traVar;
        uub.W(traVar, wtb.j5, rtbVar);
        traVar.setTextSize(12);
        traVar.setMaxLines(2);
        traVar.setGravity(49);
        traVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(traVar, sye.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        di2 di2Var = new di2(21, rtbVar, context);
        this.d = di2Var;
        di2Var.b(wtb.B5, wtb.h5, wtb.C5);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(4);
        di2Var.setProgressDelegate(new ik9(this, (byte) 27));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(di2Var, sye.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = wtb.i6;
        Drawable Y = wtb.Y(wtb.v0(i3, rtbVar), ol.M(2.0f), ol.M(2.0f));
        qub M = uub.M(i3);
        setBackground(Y);
        uub.j(this, Y, null, M, rtbVar);
    }

    public String a() {
        return of6.M0(2131750441, null);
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
        zja zjaVar = this.e;
        zjaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        l69 l69Var = this.b;
        af0 af0Var = this.a;
        if (i2 == 0) {
            l69Var.setText(a());
            aka akaVar = this.f;
            if (akaVar == null) {
                aka akaVar2 = new aka(getContext(), af0Var, true, 2131231622, this.E);
                this.f = akaVar2;
                akaVar = akaVar2;
            }
            af0Var.n(null, null, akaVar, null);
        } else {
            boolean D = uh3.D(j);
            tm tmVar = this.H;
            tm tmVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = yg7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact O2 = yg7.s1(i3).O2(j);
                this.G = O2 instanceof TL_account.requirementToContactPremium;
                this.I = uh3.j(O2);
                if (this.G) {
                    i = wtb.C6;
                } else {
                    i = wtb.j5;
                }
                rtb rtbVar = this.E;
                uub.X(l69Var, i, rtbVar);
                tmVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tmVar.a(z2);
                invalidate();
                zjaVar.q(this.h);
                if (this.n != 2) {
                    if (lhc.B(this.h)) {
                        l69Var.setText(of6.M0(2131745980, null));
                        zjaVar.f(12);
                        af0Var.n(null, null, zjaVar, this.h);
                    } else if (lhc.D(this.h)) {
                        l69Var.setText(of6.M0(2131745616, null));
                        zjaVar.f(1);
                        af0Var.n(null, null, zjaVar, this.h);
                    }
                    af0Var.setRoundRadius(ol.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = ix2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && yg7.s1(i3).r2(j)) {
                    hz9 hz9Var = new hz9(2);
                    hz9Var.b(wtb.v0(wtb.j9, rtbVar));
                    mo2 mo2Var = new mo2(2, hz9Var);
                    mo2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(mo2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                l69Var.setText(spannableStringBuilder);
                af0Var.g(this.h, zjaVar);
                af0Var.setRoundRadius(ol.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                tmVar2.e(true, 0.0f);
                this.I = yg7.s1(i3).M1(j);
                tmVar.getClass();
                tmVar.e(true, 0.0f);
                TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    l69Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        l69Var.setText(jr4.j(i3, M0, false));
                    } else {
                        l69Var.setText(M0.title);
                    }
                } else {
                    l69Var.setText("");
                }
                if (ne2.p0(M0)) {
                    jr4.o(i3, M0, zjaVar, af0Var);
                } else {
                    zjaVar.p(M0);
                    af0Var.g(M0, zjaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = ol.M(16.0f);
                } else {
                    M = ol.M(28.0f);
                }
                af0Var.setRoundRadius(M);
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
        tra traVar = this.c;
        mva mvaVar = (mva) traVar.getTag(2131296665);
        if (mvaVar != null) {
            mvaVar.d();
        }
        if (z3) {
            if (z) {
                traVar.l(yg7.s1(this.y).A1(uh3.n(tL_forumTopic.from_id), false), false);
            } else {
                traVar.l(jr4.k(tL_forumTopic, traVar.getTextPaint(), null), false);
            }
            traVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            mva mvaVar2 = new mva(new on4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            nva nvaVar = new nva(f2);
            nvaVar.b(1500.0f);
            nvaVar.a(1.0f);
            mvaVar2.m = nvaVar;
            mvaVar2.b(new f20(this, (byte) 16));
            mvaVar2.a(new fx0(this, (byte) 13));
            traVar.setTag(2131296665, mvaVar2);
            mvaVar2.h();
        } else {
            l69 l69Var = this.b;
            if (z3) {
                traVar.setAlpha(1.0f);
                l69Var.setAlpha(0.0f);
                traVar.setTranslationX(0.0f);
                l69Var.setTranslationX(ol.M(10.0f));
            } else {
                traVar.setAlpha(0.0f);
                l69Var.setAlpha(1.0f);
                traVar.setTranslationX(-ol.M(10.0f));
                l69Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == ds7.j3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = yg7.s1(i4).O2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = yg7.s1(i4).M1(this.w);
            } else {
                j = uh3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bka.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public af0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.y).b(this, ds7.j3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.y).n(this, ds7.j3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        af0 af0Var = this.a;
        int measuredWidth = (af0Var.getMeasuredWidth() / 2) + af0Var.getLeft();
        int measuredHeight = (af0Var.getMeasuredHeight() / 2) + af0Var.getTop();
        wtb.n0.setColor(wtb.v0(wtb.B5, this.E));
        wtb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = ol.M(f);
        RectF rectF = ol.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, af0Var.getRoundRadius()[0], af0Var.getRoundRadius()[0], wtb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(f), 1073741824));
    }
}
