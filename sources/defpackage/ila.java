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
public class ila extends FrameLayout implements nt7 {
    public final hvb E;
    public final um F;
    public boolean G;
    public final um H;
    public long I;
    public pr8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public asb N;
    public final bf0 a;
    public final v79 b;
    public final gta c;
    public final di2 d;
    public final gla e;
    public hla f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public ila(int i, hvb hvbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = nic.t0;
        j63 j63Var = j63.h;
        this.F = new um(this, 0L, 350L, j63Var);
        this.H = new um(this, 0L, 350L, j63Var);
        this.L = new Paint();
        this.E = hvbVar;
        this.e = new gla(this, hvbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(28.0f));
        if (i == 2) {
            addView(bf0Var, j0f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(bf0Var, j0f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        v79 v79Var = new v79(context, (byte) 2);
        this.b = v79Var;
        rt7.i(v79Var);
        if (this.G) {
            i2 = lvb.C6;
        } else {
            i2 = lvb.j5;
        }
        jwb.X(v79Var, i2, hvbVar);
        v79Var.setTextSize(1, 12.0f);
        v79Var.setMaxLines(2);
        v79Var.setGravity(49);
        v79Var.setLines(2);
        v79Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(v79Var, j0f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.c = gtaVar;
        jwb.W(gtaVar, lvb.j5, hvbVar);
        gtaVar.setTextSize(12);
        gtaVar.setMaxLines(2);
        gtaVar.setGravity(49);
        gtaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(gtaVar, j0f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        di2 di2Var = new di2(21, hvbVar, context);
        this.d = di2Var;
        di2Var.b(lvb.B5, lvb.h5, lvb.C5);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(4);
        di2Var.setProgressDelegate(new pl9(this, (byte) 27));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(di2Var, j0f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = lvb.i6;
        Drawable Y = lvb.Y(lvb.v0(i3, hvbVar), pl.M(2.0f), pl.M(2.0f));
        fwb M = jwb.M(i3);
        setBackground(Y);
        jwb.j(this, Y, null, M, hvbVar);
    }

    public String a() {
        return ag6.M0(2131750441, null);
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
        gla glaVar = this.e;
        glaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        v79 v79Var = this.b;
        bf0 bf0Var = this.a;
        if (i2 == 0) {
            v79Var.setText(a());
            hla hlaVar = this.f;
            if (hlaVar == null) {
                hla hlaVar2 = new hla(getContext(), bf0Var, true, 2131231622, this.E);
                this.f = hlaVar2;
                hlaVar = hlaVar2;
            }
            bf0Var.n(null, null, hlaVar, null);
        } else {
            boolean D = uh3.D(j);
            um umVar = this.H;
            um umVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = kh7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = kh7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = uh3.j(P2);
                if (this.G) {
                    i = lvb.C6;
                } else {
                    i = lvb.j5;
                }
                hvb hvbVar = this.E;
                jwb.X(v79Var, i, hvbVar);
                umVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                umVar.a(z2);
                invalidate();
                glaVar.q(this.h);
                if (this.n != 2) {
                    if (bjc.B(this.h)) {
                        v79Var.setText(ag6.M0(2131745938, null));
                        glaVar.f(12);
                        bf0Var.n(null, null, glaVar, this.h);
                    } else if (bjc.D(this.h)) {
                        v79Var.setText(ag6.M0(2131745573, null));
                        glaVar.f(1);
                        bf0Var.n(null, null, glaVar, this.h);
                    }
                    bf0Var.setRoundRadius(pl.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = ix2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && kh7.s1(i3).r2(j)) {
                    p0a p0aVar = new p0a(2);
                    p0aVar.b(lvb.v0(lvb.j9, hvbVar));
                    no2 no2Var = new no2(2, p0aVar);
                    no2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(no2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                v79Var.setText(spannableStringBuilder);
                bf0Var.g(this.h, glaVar);
                bf0Var.setRoundRadius(pl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                umVar2.e(true, 0.0f);
                this.I = kh7.s1(i3).M1(j);
                umVar.getClass();
                umVar.e(true, 0.0f);
                TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    v79Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        v79Var.setText(tr4.j(i3, M0, false));
                    } else {
                        v79Var.setText(M0.title);
                    }
                } else {
                    v79Var.setText("");
                }
                if (ne2.p0(M0)) {
                    tr4.o(i3, M0, glaVar, bf0Var);
                } else {
                    glaVar.p(M0);
                    bf0Var.g(M0, glaVar);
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
        gta gtaVar = this.c;
        axa axaVar = (axa) gtaVar.getTag(2131296665);
        if (axaVar != null) {
            axaVar.d();
        }
        if (z3) {
            if (z) {
                gtaVar.l(kh7.s1(this.y).A1(uh3.n(tL_forumTopic.from_id), false), false);
            } else {
                gtaVar.l(tr4.k(tL_forumTopic, gtaVar.getTextPaint(), null), false);
            }
            gtaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            axa axaVar2 = new axa(new zn4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            bxa bxaVar = new bxa(f2);
            bxaVar.b(1500.0f);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            axaVar2.b(new g20(this, (byte) 16));
            axaVar2.a(new gx0(this, (byte) 13));
            gtaVar.setTag(2131296665, axaVar2);
            axaVar2.h();
        } else {
            v79 v79Var = this.b;
            if (z3) {
                gtaVar.setAlpha(1.0f);
                v79Var.setAlpha(0.0f);
                gtaVar.setTranslationX(0.0f);
                v79Var.setTranslationX(pl.M(10.0f));
            } else {
                gtaVar.setAlpha(0.0f);
                v79Var.setAlpha(1.0f);
                gtaVar.setTranslationX(-pl.M(10.0f));
                v79Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == rt7.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = kh7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = kh7.s1(i4).M1(this.w);
            } else {
                j = uh3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = lvb.C6;
                } else {
                    i3 = lvb.j5;
                }
                jwb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ila.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        rt7.f(this.y).b(this, rt7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.y).n(this, rt7.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        bf0 bf0Var = this.a;
        int measuredWidth = (bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft();
        int measuredHeight = (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop();
        lvb.n0.setColor(lvb.v0(lvb.B5, this.E));
        lvb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = pl.M(f);
        RectF rectF = pl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, bf0Var.getRoundRadius()[0], bf0Var.getRoundRadius()[0], lvb.n0);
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
