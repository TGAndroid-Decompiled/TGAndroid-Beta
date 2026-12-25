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
public class mwa extends FrameLayout implements r28 {
    public final z6c H;
    public final io I;
    public boolean J;
    public final io K;
    public long L;
    public d19 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public t3c Q;
    public final yg0 a;
    public final wh9 b;
    public final q4b c;
    public final dl2 d;
    public final kwa e;
    public lwa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public mwa(int i, z6c z6cVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = yuc.w0;
        k93 k93Var = k93.h;
        this.I = new io(this, 0L, 350L, k93Var);
        this.K = new io(this, 0L, 350L, k93Var);
        this.O = new Paint();
        this.H = z6cVar;
        this.e = new kwa(this, z6cVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(28.0f));
        if (i == 2) {
            addView(yg0Var, eff.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(yg0Var, eff.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        wh9 wh9Var = new wh9(context, (byte) 2);
        this.b = wh9Var;
        v28.i(wh9Var);
        if (this.J) {
            i2 = d7c.w6;
        } else {
            i2 = d7c.d5;
        }
        f8c.X(wh9Var, i2, z6cVar);
        wh9Var.setTextSize(1, 12.0f);
        wh9Var.setMaxLines(2);
        wh9Var.setGravity(49);
        wh9Var.setLines(2);
        wh9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(wh9Var, eff.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        f8c.W(q4bVar, d7c.d5, z6cVar);
        q4bVar.setTextSize(12);
        q4bVar.setMaxLines(2);
        q4bVar.setGravity(49);
        q4bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(q4bVar, eff.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.d = dl2Var;
        dl2Var.b(d7c.v5, d7c.b5, d7c.w5);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(4);
        dl2Var.setProgressDelegate(new cka(this, (byte) 2));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(dl2Var, eff.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = d7c.c6;
        Drawable W = d7c.W(d7c.u0(i3, z6cVar), cn.M(2.0f), cn.M(2.0f));
        b8c M = f8c.M(i3);
        setBackground(W);
        f8c.j(this, W, null, M, z6cVar);
    }

    public String a() {
        return uo6.M0(2131750368, null);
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
        kwa kwaVar = this.e;
        kwaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        wh9 wh9Var = this.b;
        yg0 yg0Var = this.a;
        if (i2 == 0) {
            wh9Var.setText(a());
            lwa lwaVar = this.f;
            if (lwaVar == null) {
                lwa lwaVar2 = new lwa(getContext(), yg0Var, true, 2131231625, this.H);
                this.f = lwaVar2;
                lwaVar = lwaVar2;
            }
            yg0Var.m(null, null, lwaVar, null);
        } else {
            boolean D = im3.D(j);
            io ioVar = this.K;
            io ioVar2 = this.I;
            int i3 = this.y;
            if (D) {
                this.h = cq7.w1(i3).b2(Long.valueOf(j));
                TL_account.RequirementToContact T2 = cq7.w1(i3).T2(j);
                this.J = T2 instanceof TL_account.requirementToContactPremium;
                this.L = im3.j(T2);
                if (this.J) {
                    i = d7c.w6;
                } else {
                    i = d7c.d5;
                }
                z6c z6cVar = this.H;
                f8c.X(wh9Var, i, z6cVar);
                ioVar2.a(this.J);
                if (this.L > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ioVar.a(z2);
                invalidate();
                kwaVar.q(this.h);
                if (this.n != 2) {
                    if (lvc.B(this.h)) {
                        wh9Var.setText(uo6.M0(2131745828, null));
                        kwaVar.f(12);
                        yg0Var.m(null, null, kwaVar, this.h);
                    } else if (lvc.D(this.h)) {
                        wh9Var.setText(uo6.M0(2131745463, null));
                        kwaVar.f(1);
                        yg0Var.m(null, null, kwaVar, this.h);
                    }
                    yg0Var.setRoundRadius(cn.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = h03.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && cq7.w1(i3).v2(j)) {
                    cba cbaVar = new cba(2);
                    cbaVar.b(d7c.u0(d7c.d9, z6cVar));
                    nr2 nr2Var = new nr2(2, cbaVar);
                    nr2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(nr2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                wh9Var.setText(spannableStringBuilder);
                yg0Var.g(this.h, kwaVar);
                yg0Var.setRoundRadius(cn.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                ioVar2.f(true, 0.0f);
                this.L = cq7.w1(i3).Q1(j);
                ioVar.getClass();
                ioVar.f(true, 0.0f);
                TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    wh9Var.setText(spannableStringBuilder);
                } else if (O0 != null) {
                    if (O0.monoforum) {
                        wh9Var.setText(nx4.i(i3, O0, false));
                    } else {
                        wh9Var.setText(O0.title);
                    }
                } else {
                    wh9Var.setText("");
                }
                if (fh2.p0(O0)) {
                    nx4.n(i3, O0, kwaVar, yg0Var);
                } else {
                    kwaVar.p(O0);
                    yg0Var.g(O0, kwaVar);
                }
                if (O0 != null && (O0.forum || O0.monoforum)) {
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
        q4b q4bVar = this.c;
        h8b h8bVar = (h8b) q4bVar.getTag(2131296665);
        if (h8bVar != null) {
            h8bVar.d();
        }
        if (z3) {
            if (z) {
                q4bVar.l(cq7.w1(this.y).E1(im3.n(tL_forumTopic.from_id), false), false);
            } else {
                q4bVar.l(nx4.j(tL_forumTopic, q4bVar.getTextPaint(), null), false);
            }
            q4bVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            h8b h8bVar2 = new h8b(new rt4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            i8b i8bVar = new i8b(f2);
            i8bVar.b(1500.0f);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            h8bVar2.b(new a40(this, (byte) 16));
            h8bVar2.a(new cz0(this, (byte) 13));
            q4bVar.setTag(2131296665, h8bVar2);
            h8bVar2.h();
        } else {
            wh9 wh9Var = this.b;
            if (z3) {
                q4bVar.setAlpha(1.0f);
                wh9Var.setAlpha(0.0f);
                q4bVar.setTranslationX(0.0f);
                wh9Var.setTranslationX(cn.M(10.0f));
            } else {
                q4bVar.setAlpha(0.0f);
                wh9Var.setAlpha(1.0f);
                q4bVar.setTranslationX(-cn.M(10.0f));
                wh9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == v28.o3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = cq7.w1(i4).T2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = cq7.w1(i4).Q1(this.w);
            } else {
                j = im3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.J != z || this.L != j) {
                this.J = z;
                this.L = j;
                if (z) {
                    i3 = d7c.w6;
                } else {
                    i3 = d7c.d5;
                }
                f8c.X(this.b, i3, this.H);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mwa.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        v28.f(this.y).b(this, v28.o3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.y).n(this, v28.o3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        yg0 yg0Var = this.a;
        int measuredWidth = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
        int measuredHeight = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
        d7c.l0.setColor(d7c.u0(d7c.v5, this.H));
        d7c.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = cn.M(f);
        RectF rectF = cn.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, yg0Var.getRoundRadius()[0], yg0Var.getRoundRadius()[0], d7c.l0);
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
