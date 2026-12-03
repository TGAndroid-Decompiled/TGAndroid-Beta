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
public final class pd5 extends ViewGroup implements rk2, zr7, sa4 {
    public static final Rect M = new Rect();
    public final qc5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public md5 J;
    public final y31 K;
    public final RectF L;
    public final cn0 a;
    public final cn0 b;
    public final sk2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final gf1 h;
    public final ImageReceiver n;
    public dm r;
    public ea9 s;
    public final kva w;
    public nd5 x;
    public boolean y;

    public pd5(Context context) {
        super(context);
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 320L, false);
        this.b = new cn0(1, this, j63Var, 320L, false);
        this.c = new sk2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        gf1 gf1Var = new gf1();
        this.h = gf1Var;
        this.E = new qc5(this, (byte) 2);
        this.K = new y31(this, (byte) 5);
        this.L = new RectF();
        kva kvaVar = new kva(context);
        this.w = kvaVar;
        kvaVar.setDisablePaddingsOffset(true);
        kvaVar.setTextSize(14.0f);
        kvaVar.setTextColor(-1);
        kvaVar.setLinkTextColor(-11683585);
        kvaVar.setHintTextColor(-1);
        addView(kvaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.q0(ol.M(11.0f));
        gf1Var.c.setStrokeWidth(ol.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        gf1 gf1Var = this.h;
        gf1Var.a.setAlpha(round);
        gf1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final void I(float f, float f2) {
        md5 md5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (md5Var = this.J) != null && (groupCallMessage = this.I) != null) {
            ((gb5) md5Var).a(groupCallMessage);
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
        nd5 nd5Var = this.x;
        if (nd5Var != null) {
            RectF rectF = nd5Var.e;
            RectF rectF2 = this.L;
            rectF2.set(rectF);
            rectF2.inset(-ol.M(5.0f), -ol.M(5.0f));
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
        if (i == ds7.l4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nd5 nd5Var = this.x;
        if (nd5Var != null) {
            canvas.drawPath(nd5Var.d, this.e);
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
                rectF2.inset(ol.M(1.0f), ol.M(1.0f));
                this.h.a(ol.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.h(canvas, null);
            this.n.h(canvas, null);
            dm dmVar = this.r;
            if (dmVar != null) {
                dmVar.draw(canvas);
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
        nd5 nd5Var = this.x;
        if (nd5Var != null) {
            return nd5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.n.I();
        dm dmVar = this.r;
        if (dmVar != null) {
            dmVar.b(this);
        }
        ds7.e().b(this, ds7.l4);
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
        dm dmVar = this.r;
        if (dmVar != null) {
            dmVar.o(this);
        }
        ds7.e().n(this, ds7.l4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nd5 nd5Var = this.x;
        if (nd5Var == null) {
            return;
        }
        int round = Math.round(nd5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        kva kvaVar = this.w;
        kvaVar.layout(round, round2, kvaVar.getMeasuredWidth() + round, kvaVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        nd5 nd5Var = this.x;
        if (nd5Var == null || this.y || nd5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            ea9 ea9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - ol.M(44.0f), Integer.MIN_VALUE);
            kva kvaVar = this.w;
            kvaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = kvaVar.getMeasuredWidth();
            if (ea9Var == null) {
                ceil = ol.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + ol.M(70.0f);
            }
            int e = my6.e(8.0f, kvaVar.getMeasuredHeight(), ol.M(28.0f));
            nd5 nd5Var2 = new nd5();
            nd5Var2.a = size;
            nd5Var2.b = e;
            RectF rectF = nd5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, e);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            nd5Var2.d.addRoundRect(rectF, ol.M(14.0f), ol.M(14.0f), Path.Direction.CW);
            if (kvaVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = nd5Var2.e;
            rectF2.set(0.0f, 0.0f, ol.M(22.0f), ol.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-ol.M(4.0f)) - rectF2.width(), ol.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(ol.M(4.0f), ol.M(3.0f));
            }
            RectF rectF3 = nd5Var2.f;
            rectF3.set(0.0f, 0.0f, ol.M(28.0f), ol.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + ol.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - ol.M(33.0f), 0.0f);
            }
            rectF3.inset(ol.M(1.0f), ol.M(1.0f));
            float M2 = (rectF.top + ol.M(19.0f)) - kvaVar.getLayout().getLineBaseline(0);
            PointF pointF = nd5Var2.g;
            pointF.set(0.0f, M2);
            if (z) {
                pointF.offset((rectF.right - ol.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + ol.M(32.0f), 0.0f);
            }
            this.x = nd5Var2;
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
        this.h.f = Math.round(this.x.c.width() + ol.M(48.0f));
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
        qc5 qc5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(qc5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(qc5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject b2 = yg7.s1(xgc.t0).b2(groupCallMessage.fromId);
        String l = uh3.l(b2);
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.o(b2);
        this.d.U(b2, oc0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.d0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        ea9 ea9Var = groupCallMessage.visibleReaction;
        kva kvaVar = this.w;
        if (ea9Var == null) {
            CharSequence j0 = s87.j0(groupCallMessage.message, false, true, kvaVar.getPaint());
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
        } else if (ea9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.d0(cr5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (ea9Var.g != 0) {
            dm dmVar = new dm(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = dmVar;
            dmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        kvaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(md5 md5Var) {
        this.J = md5Var;
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void G(float f, int i) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void D1(View view, float f, float f2) {
    }

    @Override
    public final void i(View view, float f, float f2) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
