package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jf5 extends ViewGroup implements al2, nu7, za4 {
    public static final Rect M = new Rect();
    public final cb5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public gf5 J;
    public final j41 K;
    public final RectF L;
    public final on0 a;
    public final on0 b;
    public final bl2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final pf1 h;
    public final ImageReceiver n;
    public pm r;
    public sc9 s;
    public final xxa w;
    public hf5 x;
    public boolean y;

    public jf5(Context context) {
        super(context);
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 320L, false);
        this.b = new on0(1, this, r63Var, 320L, false);
        this.c = new bl2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        pf1 pf1Var = new pf1();
        this.h = pf1Var;
        this.E = new cb5(this, (byte) 4);
        this.K = new j41(this, (byte) 6);
        this.L = new RectF();
        xxa xxaVar = new xxa(context);
        this.w = xxaVar;
        xxaVar.setDisablePaddingsOffset(true);
        xxaVar.setTextSize(14.0f);
        xxaVar.setTextColor(-1);
        xxaVar.setLinkTextColor(-11683585);
        xxaVar.setHintTextColor(-1);
        addView(xxaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.q0(am.M(11.0f));
        pf1Var.c.setStrokeWidth(am.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final void H(float f, float f2) {
        gf5 gf5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (gf5Var = this.J) != null && (groupCallMessage = this.I) != null) {
            ((bd5) gf5Var).a(groupCallMessage);
        }
    }

    @Override
    public final boolean R0(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean Y1() {
        return false;
    }

    public final int a(float f, float f2) {
        hf5 hf5Var = this.x;
        if (hf5Var != null) {
            RectF rectF = hf5Var.e;
            RectF rectF2 = this.L;
            rectF2.set(rectF);
            rectF2.inset(-am.M(5.0f), -am.M(5.0f));
            if (rectF2.contains(f, f2)) {
                return 1;
            }
            if (this.x.c.contains(f, f2)) {
                return 0;
            }
            return -1;
        }
        return -1;
    }

    @Override
    public final boolean d0() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hf5 hf5Var = this.x;
        if (hf5Var != null) {
            canvas.drawPath(hf5Var.d, this.e);
            if (Build.VERSION.SDK_INT >= 29 && this.F != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f = 0.0f;
                while (view != this.H) {
                    f += view.getY();
                    ViewParent parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        return;
                    }
                }
                canvas.save();
                canvas.clipPath(this.x.d);
                canvas.translate(0.0f, -f);
                float f2 = this.G;
                canvas.scale(f2, f2);
                canvas.drawRenderNode(this.F);
                canvas.restore();
            }
            Paint paint = this.f;
            if (paint.getAlpha() > 0) {
                canvas.drawPath(this.x.d, paint);
            }
            if (this.a.e > 0.0f) {
                RectF rectF = this.x.c;
                RectF rectF2 = this.L;
                rectF2.set(rectF);
                rectF2.inset(am.M(1.0f), am.M(1.0f));
                this.h.a(am.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.h(canvas, null);
            this.n.h(canvas, null);
            pm pmVar = this.r;
            if (pmVar != null) {
                pmVar.draw(canvas);
            }
        }
    }

    @Override
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.I;
    }

    public float getReactionCenterX() {
        hf5 hf5Var = this.x;
        if (hf5Var != null) {
            return hf5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.n.I();
        pm pmVar = this.r;
        if (pmVar != null) {
            pmVar.b(this);
        }
        ru7.e().b(this, ru7.n4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.subscribeToStateUpdates(this.E);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.n.K();
        pm pmVar = this.r;
        if (pmVar != null) {
            pmVar.o(this);
        }
        ru7.e().n(this, ru7.n4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hf5 hf5Var = this.x;
        if (hf5Var == null) {
            return;
        }
        int round = Math.round(hf5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        xxa xxaVar = this.w;
        xxaVar.layout(round, round2, xxaVar.getMeasuredWidth() + round, xxaVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        hf5 hf5Var = this.x;
        if (hf5Var == null || this.y || hf5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            sc9 sc9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - am.M(44.0f), Integer.MIN_VALUE);
            xxa xxaVar = this.w;
            xxaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = xxaVar.getMeasuredWidth();
            if (sc9Var == null) {
                ceil = am.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + am.M(70.0f);
            }
            int e = xz6.e(8.0f, xxaVar.getMeasuredHeight(), am.M(28.0f));
            hf5 hf5Var2 = new hf5();
            hf5Var2.a = size;
            hf5Var2.b = e;
            RectF rectF = hf5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, e);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            hf5Var2.d.addRoundRect(rectF, am.M(14.0f), am.M(14.0f), Path.Direction.CW);
            if (xxaVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = hf5Var2.e;
            rectF2.set(0.0f, 0.0f, am.M(22.0f), am.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-am.M(4.0f)) - rectF2.width(), am.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(am.M(4.0f), am.M(3.0f));
            }
            RectF rectF3 = hf5Var2.f;
            rectF3.set(0.0f, 0.0f, am.M(28.0f), am.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + am.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - am.M(33.0f), 0.0f);
            }
            rectF3.inset(am.M(1.0f), am.M(1.0f));
            float M2 = (rectF.top + am.M(19.0f)) - xxaVar.getLayout().getLineBaseline(0);
            PointF pointF = hf5Var2.g;
            pointF.set(0.0f, M2);
            if (z) {
                pointF.offset((rectF.right - am.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + am.M(32.0f), 0.0f);
            }
            this.x = hf5Var2;
            this.d.k0(rectF2);
            this.n.k0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = M;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + am.M(48.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        pf1 pf1Var = this.h;
        pf1Var.a.setAlpha(round);
        pf1Var.c.setAlpha(round);
        invalidate();
    }

    public void set(GroupCallMessage groupCallMessage) {
        char c;
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        cb5 cb5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(cb5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(cb5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject b2 = li7.s1(djc.t0).b2(groupCallMessage.fromId);
        String l = fi3.l(b2);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.o(b2);
        this.d.U(b2, zc0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.d0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        sc9 sc9Var = groupCallMessage.visibleReaction;
        xxa xxaVar = this.w;
        if (sc9Var == null) {
            CharSequence j0 = ca7.j0(groupCallMessage.message, false, true, xxaVar.getPaint());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            boolean b = b(spannableStringBuilder);
            boolean b3 = b(j0);
            if (b != b3) {
                if (b3) {
                    c = 8295;
                } else {
                    c = 8294;
                }
                spannableStringBuilder2.append(c);
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
                spannableStringBuilder2.append((char) 8297);
            } else {
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
            }
            spannableStringBuilder2.append((CharSequence) "  ");
            spannableStringBuilder2.append(j0);
            spannableStringBuilder = spannableStringBuilder2;
        } else if (sc9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.d0(vs5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (sc9Var.g != 0) {
            pm pmVar = new pm(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = pmVar;
            pmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        xxaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(gf5 gf5Var) {
        this.J = gf5Var;
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void I(float f, int i) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void E1(View view, float f, float f2) {
    }

    @Override
    public final void j(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
