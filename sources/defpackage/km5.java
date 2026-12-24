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
public final class km5 extends ViewGroup implements sn2, f38, hg4 {
    public static final Rect P = new Rect();
    public final rb5 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public hm5 M;
    public final a61 N;
    public final RectF O;
    public final fp0 a;
    public final fp0 b;
    public final tn2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final jh1 h;
    public final ImageReceiver n;
    public rn r;
    public pm9 s;
    public final e9b w;
    public im5 x;
    public boolean y;

    public km5(Context context) {
        super(context);
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 320L, false);
        this.b = new fp0(1, this, m93Var, 320L, false);
        this.c = new tn2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        jh1 jh1Var = new jh1();
        this.h = jh1Var;
        this.H = new rb5(this, (byte) 12);
        this.N = new a61(this, (byte) 6);
        this.O = new RectF();
        e9b e9bVar = new e9b(context);
        this.w = e9bVar;
        e9bVar.setDisablePaddingsOffset(true);
        e9bVar.setTextSize(14.0f);
        e9bVar.setTextColor(-1);
        e9bVar.setLinkTextColor(-11683585);
        e9bVar.setHintTextColor(-1);
        addView(e9bVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.p0(cn.M(11.0f));
        jh1Var.c.setStrokeWidth(cn.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final boolean D() {
        return true;
    }

    public final int a(float f, float f2) {
        im5 im5Var = this.x;
        if (im5Var != null) {
            RectF rectF = im5Var.e;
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
        if (i == j38.r4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        im5 im5Var = this.x;
        if (im5Var != null) {
            canvas.drawPath(im5Var.d, this.e);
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
    public final boolean e0(float f, float f2) {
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
        im5 im5Var = this.x;
        if (im5Var != null) {
            return im5Var.f.centerX();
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
        j38.e().b(this, j38.r4);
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
        j38.e().n(this, j38.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        im5 im5Var = this.x;
        if (im5Var == null) {
            return;
        }
        int round = Math.round(im5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        e9b e9bVar = this.w;
        e9bVar.layout(round, round2, e9bVar.getMeasuredWidth() + round, e9bVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        im5 im5Var = this.x;
        if (im5Var == null || this.y || im5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            pm9 pm9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - cn.M(44.0f), Integer.MIN_VALUE);
            e9b e9bVar = this.w;
            e9bVar.measure(makeMeasureSpec, 0);
            float measuredWidth = e9bVar.getMeasuredWidth();
            if (pm9Var == null) {
                ceil = cn.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + cn.M(70.0f);
            }
            int c = yz6.c(8.0f, e9bVar.getMeasuredHeight(), cn.M(28.0f));
            im5 im5Var2 = new im5();
            im5Var2.a = size;
            im5Var2.b = c;
            RectF rectF = im5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, c);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            im5Var2.d.addRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), Path.Direction.CW);
            if (e9bVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = im5Var2.e;
            rectF2.set(0.0f, 0.0f, cn.M(22.0f), cn.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-cn.M(4.0f)) - rectF2.width(), cn.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(cn.M(4.0f), cn.M(3.0f));
            }
            RectF rectF3 = im5Var2.f;
            rectF3.set(0.0f, 0.0f, cn.M(28.0f), cn.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + cn.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - cn.M(33.0f), 0.0f);
            }
            rectF3.inset(cn.M(1.0f), cn.M(1.0f));
            float M = (rectF.top + cn.M(19.0f)) - e9bVar.getLayout().getLineBaseline(0);
            PointF pointF = im5Var2.g;
            pointF.set(0.0f, M);
            if (z) {
                pointF.offset((rectF.right - cn.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + cn.M(32.0f), 0.0f);
            }
            this.x = im5Var2;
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
        rb5 rb5Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(rb5Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(rb5Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject e2 = pq7.v1(hwc.w0).e2(groupCallMessage.fromId);
        String l = km3.l(e2);
        le0 le0Var = new le0((h8c) null);
        le0Var.o(e2);
        this.d.T(e2, le0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.c0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        pm9 pm9Var = groupCallMessage.visibleReaction;
        e9b e9bVar = this.w;
        if (pm9Var == null) {
            CharSequence k0 = fi7.k0(groupCallMessage.message, false, true, e9bVar.getPaint());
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
        } else if (pm9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.c0(xz5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (pm9Var.g != 0) {
            rn rnVar = new rn(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = rnVar;
            rnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        e9bVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(hm5 hm5Var) {
        this.M = hm5Var;
    }

    @Override
    public final void v(float f, float f2) {
        hm5 hm5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (hm5Var = this.M) != null && (groupCallMessage = this.L) != null) {
            ((bk5) hm5Var).a(groupCallMessage);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        jh1 jh1Var = this.h;
        jh1Var.a.setAlpha(round);
        jh1Var.c.setAlpha(round);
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
    public final void v0(float f, int i) {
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
