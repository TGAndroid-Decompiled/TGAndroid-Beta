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
public final class pb5 extends ViewGroup implements jk2, kp7, v94 {
    public static final Rect M = new Rect();
    public final na5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public mb5 J;
    public final a41 K;
    public final RectF L;
    public final fn0 a;
    public final fn0 b;
    public final kk2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final ff1 h;
    public final ImageReceiver n;
    public wm r;
    public l79 s;
    public final osa w;
    public nb5 x;
    public boolean y;

    public pb5(Context context) {
        super(context);
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 320L, false);
        this.b = new fn0(1, this, r53Var, 320L, false);
        this.c = new kk2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        ff1 ff1Var = new ff1();
        this.h = ff1Var;
        this.E = new na5(this, (byte) 3);
        this.K = new a41(this, (byte) 5);
        this.L = new RectF();
        osa osaVar = new osa(context);
        this.w = osaVar;
        osaVar.setDisablePaddingsOffset(true);
        osaVar.setTextSize(14.0f);
        osaVar.setTextColor(-1);
        osaVar.setLinkTextColor(-11683585);
        osaVar.setHintTextColor(-1);
        addView(osaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.q0(hm.L(11.0f));
        ff1Var.c.setStrokeWidth(hm.L(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        ff1 ff1Var = this.h;
        ff1Var.a.setAlpha(round);
        ff1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final void I(float f, float f2) {
        mb5 mb5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (mb5Var = this.J) != null && (groupCallMessage = this.I) != null) {
            ((g95) mb5Var).a(groupCallMessage);
        }
    }

    @Override
    public final boolean V0(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean Y1() {
        return false;
    }

    public final int a(float f, float f2) {
        nb5 nb5Var = this.x;
        if (nb5Var != null) {
            RectF rectF = nb5Var.e;
            RectF rectF2 = this.L;
            rectF2.set(rectF);
            rectF2.inset(-hm.L(5.0f), -hm.L(5.0f));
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nb5 nb5Var = this.x;
        if (nb5Var != null) {
            canvas.drawPath(nb5Var.d, this.e);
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
                rectF2.inset(hm.L(1.0f), hm.L(1.0f));
                this.h.a(hm.L(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.h(canvas, null);
            this.n.h(canvas, null);
            wm wmVar = this.r;
            if (wmVar != null) {
                wmVar.draw(canvas);
            }
        }
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.I;
    }

    public float getReactionCenterX() {
        nb5 nb5Var = this.x;
        if (nb5Var != null) {
            return nb5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.n.I();
        wm wmVar = this.r;
        if (wmVar != null) {
            wmVar.b(this);
        }
        op7.e().b(this, op7.l4);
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
        wm wmVar = this.r;
        if (wmVar != null) {
            wmVar.o(this);
        }
        op7.e().n(this, op7.l4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nb5 nb5Var = this.x;
        if (nb5Var == null) {
            return;
        }
        int round = Math.round(nb5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        osa osaVar = this.w;
        osaVar.layout(round, round2, osaVar.getMeasuredWidth() + round, osaVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        nb5 nb5Var = this.x;
        if (nb5Var == null || this.y || nb5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            l79 l79Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - hm.L(44.0f), Integer.MIN_VALUE);
            osa osaVar = this.w;
            osaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = osaVar.getMeasuredWidth();
            if (l79Var == null) {
                ceil = hm.L(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + hm.L(70.0f);
            }
            int e = ow6.e(8.0f, osaVar.getMeasuredHeight(), hm.L(28.0f));
            nb5 nb5Var2 = new nb5();
            nb5Var2.a = size;
            nb5Var2.b = e;
            RectF rectF = nb5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, e);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            nb5Var2.d.addRoundRect(rectF, hm.L(14.0f), hm.L(14.0f), Path.Direction.CW);
            if (osaVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = nb5Var2.e;
            rectF2.set(0.0f, 0.0f, hm.L(22.0f), hm.L(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-hm.L(4.0f)) - rectF2.width(), hm.L(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(hm.L(4.0f), hm.L(3.0f));
            }
            RectF rectF3 = nb5Var2.f;
            rectF3.set(0.0f, 0.0f, hm.L(28.0f), hm.L(28.0f));
            if (z) {
                rectF3.offset(rectF.left + hm.L(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - hm.L(33.0f), 0.0f);
            }
            rectF3.inset(hm.L(1.0f), hm.L(1.0f));
            float L = (rectF.top + hm.L(19.0f)) - osaVar.getLayout().getLineBaseline(0);
            PointF pointF = nb5Var2.g;
            pointF.set(0.0f, L);
            if (z) {
                pointF.offset((rectF.right - hm.L(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + hm.L(32.0f), 0.0f);
            }
            this.x = nb5Var2;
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
        this.h.f = Math.round(this.x.c.width() + hm.L(48.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    public void set(GroupCallMessage groupCallMessage) {
        char c;
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        na5 na5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(na5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(na5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject c2 = ye7.t1(aec.t0).c2(groupCallMessage.fromId);
        String l = fh3.l(c2);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.o(c2);
        this.d.U(c2, rc0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.d0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        l79 l79Var = groupCallMessage.visibleReaction;
        osa osaVar = this.w;
        if (l79Var == null) {
            CharSequence j0 = s67.j0(groupCallMessage.message, false, true, osaVar.getPaint());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            boolean b = b(spannableStringBuilder);
            boolean b2 = b(j0);
            if (b != b2) {
                if (b2) {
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
        } else if (l79Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.d0(ep5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (l79Var.g != 0) {
            wm wmVar = new wm(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = wmVar;
            wmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        osaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(mb5 mb5Var) {
        this.J = mb5Var;
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void X(float f, int i) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void D1(View view, float f, float f2) {
    }

    @Override
    public final void g(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
