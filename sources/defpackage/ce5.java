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
public final class ce5 extends ViewGroup implements jj2, ss7, ka4 {
    public static final Rect P = new Rect();
    public final u65 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public zd5 M;
    public final g41 N;
    public final RectF O;
    public final zn0 a;
    public final zn0 b;
    public final kj2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final gf1 h;
    public final ImageReceiver n;
    public en r;
    public p99 s;
    public final ysa w;
    public ae5 x;
    public boolean y;

    public ce5(Context context) {
        super(context);
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 320L, false);
        this.b = new zn0(1, this, t43Var, 320L, false);
        this.c = new kj2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        gf1 gf1Var = new gf1();
        this.h = gf1Var;
        this.H = new u65(this, (byte) 11);
        this.N = new g41(this, (byte) 6);
        this.O = new RectF();
        ysa ysaVar = new ysa(context);
        this.w = ysaVar;
        ysaVar.setDisablePaddingsOffset(true);
        ysaVar.setTextSize(14.0f);
        ysaVar.setTextColor(-1);
        ysaVar.setLinkTextColor(-11683585);
        ysaVar.setHintTextColor(-1);
        addView(ysaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.o0(pm.M(11.0f));
        gf1Var.c.setStrokeWidth(pm.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final boolean F0(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void J(float f, float f2) {
        zd5 zd5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (zd5Var = this.M) != null && (groupCallMessage = this.L) != null) {
            ((b93) zd5Var).C(groupCallMessage);
        }
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        gf1 gf1Var = this.h;
        gf1Var.a.setAlpha(round);
        gf1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final boolean U() {
        return true;
    }

    public final int a(float f, float f2) {
        ae5 ae5Var = this.x;
        if (ae5Var != null) {
            RectF rectF = ae5Var.e;
            RectF rectF2 = this.O;
            rectF2.set(rectF);
            rectF2.inset(-pm.M(5.0f), -pm.M(5.0f));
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
    public final boolean d1() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ae5 ae5Var = this.x;
        if (ae5Var != null) {
            canvas.drawPath(ae5Var.d, this.e);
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
                rectF2.inset(pm.M(1.0f), pm.M(1.0f));
                this.h.a(pm.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.g(canvas);
            this.n.g(canvas);
            en enVar = this.r;
            if (enVar != null) {
                enVar.draw(canvas);
            }
        }
    }

    @Override
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.L;
    }

    public float getReactionCenterX() {
        ae5 ae5Var = this.x;
        if (ae5Var != null) {
            return ae5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.n.H();
        en enVar = this.r;
        if (enVar != null) {
            enVar.b(this);
        }
        ws7.e().b(this, ws7.r4);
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
        en enVar = this.r;
        if (enVar != null) {
            enVar.o(this);
        }
        ws7.e().n(this, ws7.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ae5 ae5Var = this.x;
        if (ae5Var == null) {
            return;
        }
        int round = Math.round(ae5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        ysa ysaVar = this.w;
        ysaVar.layout(round, round2, ysaVar.getMeasuredWidth() + round, ysaVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        ae5 ae5Var = this.x;
        if (ae5Var == null || this.y || ae5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            p99 p99Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - pm.M(44.0f), Integer.MIN_VALUE);
            ysa ysaVar = this.w;
            ysaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = ysaVar.getMeasuredWidth();
            if (p99Var == null) {
                ceil = pm.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + pm.M(70.0f);
            }
            int f = zo6.f(8.0f, ysaVar.getMeasuredHeight(), pm.M(28.0f));
            ae5 ae5Var2 = new ae5();
            ae5Var2.a = size;
            ae5Var2.b = f;
            RectF rectF = ae5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, f);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            ae5Var2.d.addRoundRect(rectF, pm.M(14.0f), pm.M(14.0f), Path.Direction.CW);
            if (ysaVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = ae5Var2.e;
            rectF2.set(0.0f, 0.0f, pm.M(22.0f), pm.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-pm.M(4.0f)) - rectF2.width(), pm.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(pm.M(4.0f), pm.M(3.0f));
            }
            RectF rectF3 = ae5Var2.f;
            rectF3.set(0.0f, 0.0f, pm.M(28.0f), pm.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + pm.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - pm.M(33.0f), 0.0f);
            }
            rectF3.inset(pm.M(1.0f), pm.M(1.0f));
            float M = (rectF.top + pm.M(19.0f)) - ysaVar.getLayout().getLineBaseline(0);
            PointF pointF = ae5Var2.g;
            pointF.set(0.0f, M);
            if (z) {
                pointF.offset((rectF.right - pm.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + pm.M(32.0f), 0.0f);
            }
            this.x = ae5Var2;
            this.d.i0(rectF2);
            this.n.i0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = P;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + pm.M(48.0f));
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
        u65 u65Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(u65Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(u65Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject f2 = gg7.w1(zhf.w0).f2(groupCallMessage.fromId);
        String l = nth.l(f2);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.q(f2);
        this.d.S(f2, nd0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.b0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        p99 p99Var = groupCallMessage.visibleReaction;
        ysa ysaVar = this.w;
        if (p99Var == null) {
            CharSequence k0 = z77.k0(groupCallMessage.message, false, true, ysaVar.getPaint());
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
        } else if (p99Var.f != null) {
            blb blbVar = (blb) cw6.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (blbVar != null) {
                imageReceiver.b0(tq5.c(blbVar.select_animation), "28_28", null, null, null, 0);
            }
        } else if (p99Var.g != 0) {
            en enVar = new en(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = enVar;
            enVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        ysaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(zd5 zd5Var) {
        this.M = zd5Var;
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void G0(float f, int i) {
    }

    @Override
    public final void p(float f, float f2) {
    }

    @Override
    public final void S0(View view, float f, float f2) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
