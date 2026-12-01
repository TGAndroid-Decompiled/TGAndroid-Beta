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
public final class vc5 extends ViewGroup implements ek2, kr7, y94 {
    public static final Rect M = new Rect();
    public final tb5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public sc5 J;
    public final m31 K;
    public final RectF L;
    public final qm0 a;
    public final qm0 b;
    public final fk2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final te1 h;
    public final ImageReceiver n;
    public vl r;
    public o99 s;
    public final sua w;
    public tc5 x;
    public boolean y;

    public vc5(Context context) {
        super(context);
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 320L, false);
        this.b = new qm0(1, this, q53Var, 320L, false);
        this.c = new fk2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        te1 te1Var = new te1();
        this.h = te1Var;
        this.E = new tb5(this, (byte) 3);
        this.K = new m31(this, (byte) 5);
        this.L = new RectF();
        sua suaVar = new sua(context);
        this.w = suaVar;
        suaVar.setDisablePaddingsOffset(true);
        suaVar.setTextSize(14.0f);
        suaVar.setTextColor(-1);
        suaVar.setLinkTextColor(-11683585);
        suaVar.setHintTextColor(-1);
        addView(suaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.q0(gl.M(11.0f));
        te1Var.c.setStrokeWidth(gl.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final void I(float f, float f2) {
        sc5 sc5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (sc5Var = this.J) != null && (groupCallMessage = this.I) != null) {
            ((ma5) sc5Var).a(groupCallMessage);
        }
    }

    public final int a(float f, float f2) {
        tc5 tc5Var = this.x;
        if (tc5Var != null) {
            RectF rectF = tc5Var.e;
            RectF rectF2 = this.L;
            rectF2.set(rectF);
            rectF2.inset(-gl.M(5.0f), -gl.M(5.0f));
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
    public final boolean a1(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b2() {
        return false;
    }

    @Override
    public final boolean c1(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.l4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        tc5 tc5Var = this.x;
        if (tc5Var != null) {
            canvas.drawPath(tc5Var.d, this.e);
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
                rectF2.inset(gl.M(1.0f), gl.M(1.0f));
                this.h.a(gl.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.h(canvas, null);
            this.n.h(canvas, null);
            vl vlVar = this.r;
            if (vlVar != null) {
                vlVar.draw(canvas);
            }
        }
    }

    @Override
    public final boolean f0() {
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
        tc5 tc5Var = this.x;
        if (tc5Var != null) {
            return tc5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.n.I();
        vl vlVar = this.r;
        if (vlVar != null) {
            vlVar.b(this);
        }
        or7.e().b(this, or7.l4);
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
        vl vlVar = this.r;
        if (vlVar != null) {
            vlVar.o(this);
        }
        or7.e().n(this, or7.l4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tc5 tc5Var = this.x;
        if (tc5Var == null) {
            return;
        }
        int round = Math.round(tc5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        sua suaVar = this.w;
        suaVar.layout(round, round2, suaVar.getMeasuredWidth() + round, suaVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        tc5 tc5Var = this.x;
        if (tc5Var == null || this.y || tc5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            o99 o99Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - gl.M(44.0f), Integer.MIN_VALUE);
            sua suaVar = this.w;
            suaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = suaVar.getMeasuredWidth();
            if (o99Var == null) {
                ceil = gl.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + gl.M(70.0f);
            }
            int e = rw6.e(8.0f, suaVar.getMeasuredHeight(), gl.M(28.0f));
            tc5 tc5Var2 = new tc5();
            tc5Var2.a = size;
            tc5Var2.b = e;
            RectF rectF = tc5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, e);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            tc5Var2.d.addRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), Path.Direction.CW);
            if (suaVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = tc5Var2.e;
            rectF2.set(0.0f, 0.0f, gl.M(22.0f), gl.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-gl.M(4.0f)) - rectF2.width(), gl.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(gl.M(4.0f), gl.M(3.0f));
            }
            RectF rectF3 = tc5Var2.f;
            rectF3.set(0.0f, 0.0f, gl.M(28.0f), gl.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + gl.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - gl.M(33.0f), 0.0f);
            }
            rectF3.inset(gl.M(1.0f), gl.M(1.0f));
            float M2 = (rectF.top + gl.M(19.0f)) - suaVar.getLayout().getLineBaseline(0);
            PointF pointF = tc5Var2.g;
            pointF.set(0.0f, M2);
            if (z) {
                pointF.offset((rectF.right - gl.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + gl.M(32.0f), 0.0f);
            }
            this.x = tc5Var2;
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
        this.h.f = Math.round(this.x.c.width() + gl.M(48.0f));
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
        tb5 tb5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(tb5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(tb5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject b2 = fg7.s1(dgc.t0).b2(groupCallMessage.fromId);
        String l = bh3.l(b2);
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.o(b2);
        this.d.U(b2, bc0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.d0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        o99 o99Var = groupCallMessage.visibleReaction;
        sua suaVar = this.w;
        if (o99Var == null) {
            CharSequence j0 = z77.j0(groupCallMessage.message, false, true, suaVar.getPaint());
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
        } else if (o99Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.d0(iq5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (o99Var.g != 0) {
            vl vlVar = new vl(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = vlVar;
            vlVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        suaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(sc5 sc5Var) {
        this.J = sc5Var;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        te1 te1Var = this.h;
        te1Var.a.setAlpha(round);
        te1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void j(float f, float f2) {
    }

    @Override
    public final void G1(View view, float f, float f2) {
    }

    @Override
    public final void i(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
