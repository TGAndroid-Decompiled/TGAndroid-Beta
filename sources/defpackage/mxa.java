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
public class mxa extends FrameLayout implements f38 {
    public final h8c H;
    public final io I;
    public boolean J;
    public final io K;
    public long L;
    public c29 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public z4c Q;
    public final yg0 a;
    public final wi9 b;
    public final p5b c;
    public final fl2 d;
    public final kxa e;
    public lxa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public mxa(int i, h8c h8cVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = hwc.w0;
        m93 m93Var = m93.h;
        this.I = new io(this, 0L, 350L, m93Var);
        this.K = new io(this, 0L, 350L, m93Var);
        this.O = new Paint();
        this.H = h8cVar;
        this.e = new kxa(this, h8cVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(28.0f));
        if (i == 2) {
            addView(yg0Var, mgf.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(yg0Var, mgf.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        wi9 wi9Var = new wi9(context, (byte) 2);
        this.b = wi9Var;
        j38.i(wi9Var);
        if (this.J) {
            i2 = l8c.w6;
        } else {
            i2 = l8c.d5;
        }
        n9c.X(wi9Var, i2, h8cVar);
        wi9Var.setTextSize(1, 12.0f);
        wi9Var.setMaxLines(2);
        wi9Var.setGravity(49);
        wi9Var.setLines(2);
        wi9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(wi9Var, mgf.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.c = p5bVar;
        n9c.W(p5bVar, l8c.d5, h8cVar);
        p5bVar.setTextSize(12);
        p5bVar.setMaxLines(2);
        p5bVar.setGravity(49);
        p5bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(p5bVar, mgf.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        fl2 fl2Var = new fl2(21, h8cVar, context);
        this.d = fl2Var;
        fl2Var.b(l8c.v5, l8c.b5, l8c.w5);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(4);
        fl2Var.setProgressDelegate(new wka(this, (byte) 3));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(fl2Var, mgf.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = l8c.c6;
        Drawable W = l8c.W(l8c.u0(i3, h8cVar), cn.M(2.0f), cn.M(2.0f));
        j9c M = n9c.M(i3);
        setBackground(W);
        n9c.j(this, W, null, M, h8cVar);
    }

    public String a() {
        return xo6.M0(2131750369, null);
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
        kxa kxaVar = this.e;
        kxaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        wi9 wi9Var = this.b;
        yg0 yg0Var = this.a;
        if (i2 == 0) {
            wi9Var.setText(a());
            lxa lxaVar = this.f;
            if (lxaVar == null) {
                lxa lxaVar2 = new lxa(getContext(), yg0Var, true, 2131231625, this.H);
                this.f = lxaVar2;
                lxaVar = lxaVar2;
            }
            yg0Var.m(null, null, lxaVar, null);
        } else {
            boolean D = km3.D(j);
            io ioVar = this.K;
            io ioVar2 = this.I;
            int i3 = this.y;
            if (D) {
                this.h = pq7.v1(i3).a2(Long.valueOf(j));
                TL_account.RequirementToContact S2 = pq7.v1(i3).S2(j);
                this.J = S2 instanceof TL_account.requirementToContactPremium;
                this.L = km3.j(S2);
                if (this.J) {
                    i = l8c.w6;
                } else {
                    i = l8c.d5;
                }
                h8c h8cVar = this.H;
                n9c.X(wi9Var, i, h8cVar);
                ioVar2.a(this.J);
                if (this.L > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ioVar.a(z2);
                invalidate();
                kxaVar.q(this.h);
                if (this.n != 2) {
                    if (uwc.B(this.h)) {
                        wi9Var.setText(xo6.M0(2131745825, null));
                        kxaVar.f(12);
                        yg0Var.m(null, null, kxaVar, this.h);
                    } else if (uwc.D(this.h)) {
                        wi9Var.setText(xo6.M0(2131745460, null));
                        kxaVar.f(1);
                        yg0Var.m(null, null, kxaVar, this.h);
                    }
                    yg0Var.setRoundRadius(cn.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = j03.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && pq7.v1(i3).u2(j)) {
                    cca ccaVar = new cca(2);
                    ccaVar.b(l8c.u0(l8c.d9, h8cVar));
                    pr2 pr2Var = new pr2(2, ccaVar);
                    pr2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(pr2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                wi9Var.setText(spannableStringBuilder);
                yg0Var.g(this.h, kxaVar);
                yg0Var.setRoundRadius(cn.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                ioVar2.f(true, 0.0f);
                this.L = pq7.v1(i3).P1(j);
                ioVar.getClass();
                ioVar.f(true, 0.0f);
                TLRPC.Chat N0 = pq7.v1(i3).N0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    wi9Var.setText(spannableStringBuilder);
                } else if (N0 != null) {
                    if (N0.monoforum) {
                        wi9Var.setText(px4.i(i3, N0, false));
                    } else {
                        wi9Var.setText(N0.title);
                    }
                } else {
                    wi9Var.setText("");
                }
                if (hh2.p0(N0)) {
                    px4.n(i3, N0, kxaVar, yg0Var);
                } else {
                    kxaVar.p(N0);
                    yg0Var.g(N0, kxaVar);
                }
                if (N0 != null && (N0.forum || N0.monoforum)) {
                    M = cn.M(16.0f);
                } else {
                    M = cn.M(28.0f);
                }
                yg0Var.setRoundRadius(M);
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
        p5b p5bVar = this.c;
        g9b g9bVar = (g9b) p5bVar.getTag(2131296665);
        if (g9bVar != null) {
            g9bVar.d();
        }
        if (z3) {
            if (z) {
                p5bVar.l(pq7.v1(this.y).D1(km3.n(tL_forumTopic.from_id), false), false);
            } else {
                p5bVar.l(px4.j(tL_forumTopic, p5bVar.getTextPaint(), null), false);
            }
            p5bVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            g9b g9bVar2 = new g9b(new tt4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            h9b h9bVar = new h9b(f2);
            h9bVar.b(1500.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            g9bVar2.b(new a40(this, (byte) 16));
            g9bVar2.a(new dz0(this, (byte) 13));
            p5bVar.setTag(2131296665, g9bVar2);
            g9bVar2.h();
        } else {
            wi9 wi9Var = this.b;
            if (z3) {
                p5bVar.setAlpha(1.0f);
                wi9Var.setAlpha(0.0f);
                p5bVar.setTranslationX(0.0f);
                wi9Var.setTranslationX(cn.M(10.0f));
            } else {
                p5bVar.setAlpha(0.0f);
                wi9Var.setAlpha(1.0f);
                p5bVar.setTranslationX(-cn.M(10.0f));
                wi9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == j38.o3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = pq7.v1(i4).S2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = pq7.v1(i4).P1(this.w);
            } else {
                j = km3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.J != z || this.L != j) {
                this.J = z;
                this.L = j;
                if (z) {
                    i3 = l8c.w6;
                } else {
                    i3 = l8c.d5;
                }
                n9c.X(this.b, i3, this.H);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mxa.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public yg0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.y).b(this, j38.o3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.y).n(this, j38.o3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        yg0 yg0Var = this.a;
        int measuredWidth = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
        int measuredHeight = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
        l8c.l0.setColor(l8c.u0(l8c.v5, this.H));
        l8c.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = cn.M(f);
        RectF rectF = cn.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, yg0Var.getRoundRadius()[0], yg0Var.getRoundRadius()[0], l8c.l0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
    }
}
