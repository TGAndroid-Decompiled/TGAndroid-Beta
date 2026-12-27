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
public final class bm5 extends ViewGroup implements kn2, a38, ag4 {
    public static final Rect P = new Rect();
    public final lb5 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public yl5 M;
    public final u51 N;
    public final RectF O;
    public final bp0 a;
    public final bp0 b;
    public final ln2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final dh1 h;
    public final ImageReceiver n;
    public pn r;
    public jm9 s;
    public final x8b w;
    public zl5 x;
    public boolean y;

    public bm5(Context context) {
        super(context);
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 320L, false);
        this.b = new bp0(1, this, d93Var, 320L, false);
        this.c = new ln2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        dh1 dh1Var = new dh1();
        this.h = dh1Var;
        this.H = new lb5(this, (byte) 12);
        this.N = new u51(this, (byte) 6);
        this.O = new RectF();
        x8b x8bVar = new x8b(context);
        this.w = x8bVar;
        x8bVar.setDisablePaddingsOffset(true);
        x8bVar.setTextSize(14.0f);
        x8bVar.setTextColor(-1);
        x8bVar.setLinkTextColor(-11683585);
        x8bVar.setHintTextColor(-1);
        addView(x8bVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.p0(an.M(11.0f));
        dh1Var.c.setStrokeWidth(an.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final boolean G(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean I(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        dh1 dh1Var = this.h;
        dh1Var.a.setAlpha(round);
        dh1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final boolean Q() {
        return false;
    }

    public final int a(float f, float f2) {
        zl5 zl5Var = this.x;
        if (zl5Var != null) {
            RectF rectF = zl5Var.e;
            RectF rectF2 = this.O;
            rectF2.set(rectF);
            rectF2.inset(-an.M(5.0f), -an.M(5.0f));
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
        if (i == e38.r4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zl5 zl5Var = this.x;
        if (zl5Var != null) {
            canvas.drawPath(zl5Var.d, this.e);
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
                rectF2.inset(an.M(1.0f), an.M(1.0f));
                this.h.a(an.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.g(canvas);
            this.n.g(canvas);
            pn pnVar = this.r;
            if (pnVar != null) {
                pnVar.draw(canvas);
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
        zl5 zl5Var = this.x;
        if (zl5Var != null) {
            return zl5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.n.H();
        pn pnVar = this.r;
        if (pnVar != null) {
            pnVar.b(this);
        }
        e38.e().b(this, e38.r4);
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
        pn pnVar = this.r;
        if (pnVar != null) {
            pnVar.o(this);
        }
        e38.e().n(this, e38.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zl5 zl5Var = this.x;
        if (zl5Var == null) {
            return;
        }
        int round = Math.round(zl5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        x8b x8bVar = this.w;
        x8bVar.layout(round, round2, x8bVar.getMeasuredWidth() + round, x8bVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        zl5 zl5Var = this.x;
        if (zl5Var == null || this.y || zl5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            jm9 jm9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - an.M(44.0f), Integer.MIN_VALUE);
            x8b x8bVar = this.w;
            x8bVar.measure(makeMeasureSpec, 0);
            float measuredWidth = x8bVar.getMeasuredWidth();
            if (jm9Var == null) {
                ceil = an.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + an.M(70.0f);
            }
            int d = qz6.d(8.0f, x8bVar.getMeasuredHeight(), an.M(28.0f));
            zl5 zl5Var2 = new zl5();
            zl5Var2.a = size;
            zl5Var2.b = d;
            RectF rectF = zl5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, d);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            zl5Var2.d.addRoundRect(rectF, an.M(14.0f), an.M(14.0f), Path.Direction.CW);
            if (x8bVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = zl5Var2.e;
            rectF2.set(0.0f, 0.0f, an.M(22.0f), an.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-an.M(4.0f)) - rectF2.width(), an.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(an.M(4.0f), an.M(3.0f));
            }
            RectF rectF3 = zl5Var2.f;
            rectF3.set(0.0f, 0.0f, an.M(28.0f), an.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + an.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - an.M(33.0f), 0.0f);
            }
            rectF3.inset(an.M(1.0f), an.M(1.0f));
            float M = (rectF.top + an.M(19.0f)) - x8bVar.getLayout().getLineBaseline(0);
            PointF pointF = zl5Var2.g;
            pointF.set(0.0f, M);
            if (z) {
                pointF.offset((rectF.right - an.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + an.M(32.0f), 0.0f);
            }
            this.x = zl5Var2;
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
        this.h.f = Math.round(this.x.c.width() + an.M(48.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    @Override
    public final void p(float f, float f2) {
        yl5 yl5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (yl5Var = this.M) != null && (groupCallMessage = this.L) != null) {
            ((sj5) yl5Var).a(groupCallMessage);
        }
    }

    @Override
    public final boolean q() {
        return true;
    }

    public void set(GroupCallMessage groupCallMessage) {
        char c;
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        lb5 lb5Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(lb5Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(lb5Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject f2 = kq7.w1(mfe.w0).f2(groupCallMessage.fromId);
        String l = dm3.l(f2);
        je0 je0Var = new je0((krd) null);
        je0Var.o(f2);
        this.d.T(f2, je0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.c0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        jm9 jm9Var = groupCallMessage.visibleReaction;
        x8b x8bVar = this.w;
        if (jm9Var == null) {
            CharSequence k0 = vh7.k0(groupCallMessage.message, false, true, x8bVar.getPaint());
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
        } else if (jm9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.c0(oz5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (jm9Var.g != 0) {
            pn pnVar = new pn(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = pnVar;
            pnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        x8bVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(yl5 yl5Var) {
        this.M = yl5Var;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void e0(float f, int i) {
    }

    @Override
    public final void g(float f, float f2) {
    }

    @Override
    public final void K(View view, float f, float f2) {
    }

    @Override
    public final void c(View view, float f, float f2) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }
}
