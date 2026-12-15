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
public class tna extends FrameLayout implements kv7 {
    public final rxb E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public rt8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public mub N;
    public final mf0 a;
    public final ba9 b;
    public final sva c;
    public final yi2 d;
    public final rna e;
    public sna f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public tna(int i, rxb rxbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = wkc.t0;
        f73 f73Var = f73.h;
        this.F = new gn(this, 0L, 350L, f73Var);
        this.H = new gn(this, 0L, 350L, f73Var);
        this.L = new Paint();
        this.E = rxbVar;
        this.e = new rna(this, rxbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        if (i == 2) {
            addView(mf0Var, x2f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(mf0Var, x2f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        ba9 ba9Var = new ba9(context, (byte) 2);
        this.b = ba9Var;
        ov7.i(ba9Var);
        if (this.G) {
            i2 = vxb.w6;
        } else {
            i2 = vxb.d5;
        }
        xyb.X(ba9Var, i2, rxbVar);
        ba9Var.setTextSize(1, 12.0f);
        ba9Var.setMaxLines(2);
        ba9Var.setGravity(49);
        ba9Var.setLines(2);
        ba9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(ba9Var, x2f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        sva svaVar = new sva(context);
        this.c = svaVar;
        xyb.W(svaVar, vxb.d5, rxbVar);
        svaVar.setTextSize(12);
        svaVar.setMaxLines(2);
        svaVar.setGravity(49);
        svaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(svaVar, x2f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        yi2 yi2Var = new yi2(21, rxbVar, context);
        this.d = yi2Var;
        yi2Var.b(vxb.v5, vxb.b5, vxb.w5);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(4);
        yi2Var.setProgressDelegate(new qn9(this, (byte) 28));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(yi2Var, x2f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = vxb.c6;
        Drawable V = vxb.V(vxb.u0(i3, rxbVar), bm.M(2.0f), bm.M(2.0f));
        tyb M = xyb.M(i3);
        setBackground(V);
        xyb.j(this, V, null, M, rxbVar);
    }

    public String a() {
        return fi6.M0(2131750439, null);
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
        rna rnaVar = this.e;
        rnaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        ba9 ba9Var = this.b;
        mf0 mf0Var = this.a;
        if (i2 == 0) {
            ba9Var.setText(a());
            sna snaVar = this.f;
            if (snaVar == null) {
                sna snaVar2 = new sna(getContext(), mf0Var, true, 2131231622, this.E);
                this.f = snaVar2;
                snaVar = snaVar2;
            }
            mf0Var.n(null, null, snaVar, null);
        } else {
            boolean D = ri3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = ij7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = ij7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = ri3.j(P2);
                if (this.G) {
                    i = vxb.w6;
                } else {
                    i = vxb.d5;
                }
                rxb rxbVar = this.E;
                xyb.X(ba9Var, i, rxbVar);
                gnVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gnVar.a(z2);
                invalidate();
                rnaVar.q(this.h);
                if (this.n != 2) {
                    if (klc.B(this.h)) {
                        ba9Var.setText(fi6.M0(2131745906, null));
                        rnaVar.f(12);
                        mf0Var.n(null, null, rnaVar, this.h);
                    } else if (klc.D(this.h)) {
                        ba9Var.setText(fi6.M0(2131745541, null));
                        rnaVar.f(1);
                        mf0Var.n(null, null, rnaVar, this.h);
                    }
                    mf0Var.setRoundRadius(bm.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = by2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && ij7.s1(i3).r2(j)) {
                    s2a s2aVar = new s2a(2);
                    s2aVar.b(vxb.u0(vxb.d9, rxbVar));
                    ip2 ip2Var = new ip2(2, s2aVar);
                    ip2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(ip2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                ba9Var.setText(spannableStringBuilder);
                mf0Var.g(this.h, rnaVar);
                mf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.e(true, 0.0f);
                this.I = ij7.s1(i3).M1(j);
                gnVar.getClass();
                gnVar.e(true, 0.0f);
                TLRPC.Chat M0 = ij7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    ba9Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        ba9Var.setText(ms4.i(i3, M0, false));
                    } else {
                        ba9Var.setText(M0.title);
                    }
                } else {
                    ba9Var.setText("");
                }
                if (bf2.p0(M0)) {
                    ms4.n(i3, M0, rnaVar, mf0Var);
                } else {
                    rnaVar.p(M0);
                    mf0Var.g(M0, rnaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = bm.M(16.0f);
                } else {
                    M = bm.M(28.0f);
                }
                mf0Var.setRoundRadius(M);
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
        sva svaVar = this.c;
        jza jzaVar = (jza) svaVar.getTag(2131296665);
        if (jzaVar != null) {
            jzaVar.d();
        }
        if (z3) {
            if (z) {
                svaVar.l(ij7.s1(this.y).A1(ri3.n(tL_forumTopic.from_id), false), false);
            } else {
                svaVar.l(ms4.j(tL_forumTopic, svaVar.getTextPaint(), null), false);
            }
            svaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            jza jzaVar2 = new jza(new so4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            kza kzaVar = new kza(f2);
            kzaVar.b(1500.0f);
            kzaVar.a(1.0f);
            jzaVar2.m = kzaVar;
            jzaVar2.b(new p20(this, (byte) 16));
            jzaVar2.a(new qx0(this, (byte) 13));
            svaVar.setTag(2131296665, jzaVar2);
            jzaVar2.h();
        } else {
            ba9 ba9Var = this.b;
            if (z3) {
                svaVar.setAlpha(1.0f);
                ba9Var.setAlpha(0.0f);
                svaVar.setTranslationX(0.0f);
                ba9Var.setTranslationX(bm.M(10.0f));
            } else {
                svaVar.setAlpha(0.0f);
                ba9Var.setAlpha(1.0f);
                svaVar.setTranslationX(-bm.M(10.0f));
                ba9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == ov7.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = ij7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = ij7.s1(i4).M1(this.w);
            } else {
                j = ri3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = vxb.w6;
                } else {
                    i3 = vxb.d5;
                }
                xyb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tna.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public mf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.y).b(this, ov7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.y).n(this, ov7.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        mf0 mf0Var = this.a;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        vxb.l0.setColor(vxb.u0(vxb.v5, this.E));
        vxb.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = bm.M(f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, mf0Var.getRoundRadius()[0], mf0Var.getRoundRadius()[0], vxb.l0);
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
