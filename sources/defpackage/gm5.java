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
public final class gm5 extends ViewGroup implements qn2, r28, fg4 {
    public static final Rect P = new Rect();
    public final w85 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public dm5 M;
    public final y51 N;
    public final RectF O;
    public final ep0 a;
    public final ep0 b;
    public final rn2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final hh1 h;
    public final ImageReceiver n;
    public rn r;
    public pl9 s;
    public final f8b w;
    public em5 x;
    public boolean y;

    public gm5(Context context) {
        super(context);
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 320L, false);
        this.b = new ep0(1, this, k93Var, 320L, false);
        this.c = new rn2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        hh1 hh1Var = new hh1();
        this.h = hh1Var;
        this.H = new w85(this, (byte) 14);
        this.N = new y51(this, (byte) 6);
        this.O = new RectF();
        f8b f8bVar = new f8b(context);
        this.w = f8bVar;
        f8bVar.setDisablePaddingsOffset(true);
        f8bVar.setTextSize(14.0f);
        f8bVar.setTextColor(-1);
        f8bVar.setLinkTextColor(-11683585);
        f8bVar.setHintTextColor(-1);
        addView(f8bVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.p0(cn.M(11.0f));
        hh1Var.c.setStrokeWidth(cn.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gm5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final boolean D() {
        return true;
    }

    public final int a(float f, float f2) {
        em5 em5Var = this.x;
        if (em5Var != null) {
            RectF rectF = em5Var.e;
            RectF rectF2 = this.O;
            rectF2.set(rectF);
            rectF2.inset(-cn.M(5.0f), -cn.M(5.0f));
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
        if (i == v28.r4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        em5 em5Var = this.x;
        if (em5Var != null) {
            canvas.drawPath(em5Var.d, this.e);
            if (Build.VERSION.SDK_INT >= 29 && this.I != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f = 0.0f;
                while (view != this.K) {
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
                float f2 = this.J;
                canvas.scale(f2, f2);
                canvas.drawRenderNode(this.I);
                canvas.restore();
            }
            Paint paint = this.f;
            if (paint.getAlpha() > 0) {
                canvas.drawPath(this.x.d, paint);
            }
            if (this.a.e > 0.0f) {
                RectF rectF = this.x.c;
                RectF rectF2 = this.O;
                rectF2.set(rectF);
                rectF2.inset(cn.M(1.0f), cn.M(1.0f));
                this.h.a(cn.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.g(canvas);
            this.n.g(canvas);
            rn rnVar = this.r;
            if (rnVar != null) {
                rnVar.draw(canvas);
            }
        }
    }

    @Override
    public final boolean f0(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.L;
    }

    public float getReactionCenterX() {
        em5 em5Var = this.x;
        if (em5Var != null) {
            return em5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final boolean i0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.n.H();
        rn rnVar = this.r;
        if (rnVar != null) {
            rnVar.b(this);
        }
        v28.e().b(this, v28.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.subscribeToStateUpdates(this.H);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.n.J();
        rn rnVar = this.r;
        if (rnVar != null) {
            rnVar.o(this);
        }
        v28.e().n(this, v28.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        em5 em5Var = this.x;
        if (em5Var == null) {
            return;
        }
        int round = Math.round(em5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        f8b f8bVar = this.w;
        f8bVar.layout(round, round2, f8bVar.getMeasuredWidth() + round, f8bVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        em5 em5Var = this.x;
        if (em5Var == null || this.y || em5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            pl9 pl9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - cn.M(44.0f), Integer.MIN_VALUE);
            f8b f8bVar = this.w;
            f8bVar.measure(makeMeasureSpec, 0);
            float measuredWidth = f8bVar.getMeasuredWidth();
            if (pl9Var == null) {
                ceil = cn.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + cn.M(70.0f);
            }
            int d = jz6.d(8.0f, f8bVar.getMeasuredHeight(), cn.M(28.0f));
            em5 em5Var2 = new em5();
            em5Var2.a = size;
            em5Var2.b = d;
            RectF rectF = em5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, d);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            em5Var2.d.addRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), Path.Direction.CW);
            if (f8bVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = em5Var2.e;
            rectF2.set(0.0f, 0.0f, cn.M(22.0f), cn.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-cn.M(4.0f)) - rectF2.width(), cn.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(cn.M(4.0f), cn.M(3.0f));
            }
            RectF rectF3 = em5Var2.f;
            rectF3.set(0.0f, 0.0f, cn.M(28.0f), cn.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + cn.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - cn.M(33.0f), 0.0f);
            }
            rectF3.inset(cn.M(1.0f), cn.M(1.0f));
            float M = (rectF.top + cn.M(19.0f)) - f8bVar.getLayout().getLineBaseline(0);
            PointF pointF = em5Var2.g;
            pointF.set(0.0f, M);
            if (z) {
                pointF.offset((rectF.right - cn.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + cn.M(32.0f), 0.0f);
            }
            this.x = em5Var2;
            this.d.j0(rectF2);
            this.n.j0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = P;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + cn.M(48.0f));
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
        w85 w85Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(w85Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(w85Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject f2 = cq7.w1(yuc.w0).f2(groupCallMessage.fromId);
        String l = im3.l(f2);
        le0 le0Var = new le0((z6c) null);
        le0Var.o(f2);
        this.d.T(f2, le0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.c0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        pl9 pl9Var = groupCallMessage.visibleReaction;
        f8b f8bVar = this.w;
        if (pl9Var == null) {
            CharSequence k0 = qh7.k0(groupCallMessage.message, false, true, f8bVar.getPaint());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            boolean b = b(spannableStringBuilder);
            boolean b2 = b(k0);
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
            spannableStringBuilder2.append(k0);
            spannableStringBuilder = spannableStringBuilder2;
        } else if (pl9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.c0(tz5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (pl9Var.g != 0) {
            rn rnVar = new rn(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = rnVar;
            rnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        f8bVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(dm5 dm5Var) {
        this.M = dm5Var;
    }

    @Override
    public final void v(float f, float f2) {
        dm5 dm5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (dm5Var = this.M) != null && (groupCallMessage = this.L) != null) {
            ((xj5) dm5Var).a(groupCallMessage);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        hh1 hh1Var = this.h;
        hh1Var.a.setAlpha(round);
        hh1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final void P() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void u0(float f, int i) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    @Override
    public final void r0(View view, float f, float f2) {
    }
}
