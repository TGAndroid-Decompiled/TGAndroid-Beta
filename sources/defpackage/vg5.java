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
public final class vg5 extends ViewGroup implements ml2, tw7, nb4 {
    public static final Rect M = new Rect();
    public final ya5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public sg5 J;
    public final g41 K;
    public final RectF L;
    public final mn0 a;
    public final mn0 b;
    public final nl2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final qf1 h;
    public final ImageReceiver n;
    public qm r;
    public vf9 s;
    public final j1b w;
    public tg5 x;
    public boolean y;

    public vg5(Context context) {
        super(context);
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 320L, false);
        this.b = new mn0(1, this, a73Var, 320L, false);
        this.c = new nl2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        qf1 qf1Var = new qf1();
        this.h = qf1Var;
        this.E = new ya5(this, (byte) 6);
        this.K = new g41(this, (byte) 6);
        this.L = new RectF();
        j1b j1bVar = new j1b(context);
        this.w = j1bVar;
        j1bVar.setDisablePaddingsOffset(true);
        j1bVar.setTextSize(14.0f);
        j1bVar.setTextColor(-1);
        j1bVar.setLinkTextColor(-11683585);
        j1bVar.setHintTextColor(-1);
        addView(j1bVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.o0(bm.M(11.0f));
        qf1Var.c.setStrokeWidth(bm.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final void M(float f, float f2) {
        sg5 sg5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (sg5Var = this.J) != null && (groupCallMessage = this.I) != null) {
            ((le5) sg5Var).a(groupCallMessage);
        }
    }

    public final int a(float f, float f2) {
        tg5 tg5Var = this.x;
        if (tg5Var != null) {
            RectF rectF = tg5Var.e;
            RectF rectF2 = this.L;
            rectF2.set(rectF);
            rectF2.inset(-bm.M(5.0f), -bm.M(5.0f));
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
        if (i == xw7.q4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        tg5 tg5Var = this.x;
        if (tg5Var != null) {
            canvas.drawPath(tg5Var.d, this.e);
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
                rectF2.inset(bm.M(1.0f), bm.M(1.0f));
                this.h.a(bm.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.g(canvas);
            this.n.g(canvas);
            qm qmVar = this.r;
            if (qmVar != null) {
                qmVar.draw(canvas);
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
        tg5 tg5Var = this.x;
        if (tg5Var != null) {
            return tg5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final boolean h1(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final boolean k1(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean o2() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.n.H();
        qm qmVar = this.r;
        if (qmVar != null) {
            qmVar.b(this);
        }
        xw7.e().b(this, xw7.q4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.subscribeToStateUpdates(this.E);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.n.J();
        qm qmVar = this.r;
        if (qmVar != null) {
            qmVar.o(this);
        }
        xw7.e().n(this, xw7.q4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tg5 tg5Var = this.x;
        if (tg5Var == null) {
            return;
        }
        int round = Math.round(tg5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        j1b j1bVar = this.w;
        j1bVar.layout(round, round2, j1bVar.getMeasuredWidth() + round, j1bVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        tg5 tg5Var = this.x;
        if (tg5Var == null || this.y || tg5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            vf9 vf9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - bm.M(44.0f), Integer.MIN_VALUE);
            j1b j1bVar = this.w;
            j1bVar.measure(makeMeasureSpec, 0);
            float measuredWidth = j1bVar.getMeasuredWidth();
            if (vf9Var == null) {
                ceil = bm.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + bm.M(70.0f);
            }
            int e = j47.e(8.0f, j1bVar.getMeasuredHeight(), bm.M(28.0f));
            tg5 tg5Var2 = new tg5();
            tg5Var2.a = size;
            tg5Var2.b = e;
            RectF rectF = tg5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, e);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            tg5Var2.d.addRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), Path.Direction.CW);
            if (j1bVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = tg5Var2.e;
            rectF2.set(0.0f, 0.0f, bm.M(22.0f), bm.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-bm.M(4.0f)) - rectF2.width(), bm.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(bm.M(4.0f), bm.M(3.0f));
            }
            RectF rectF3 = tg5Var2.f;
            rectF3.set(0.0f, 0.0f, bm.M(28.0f), bm.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + bm.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - bm.M(33.0f), 0.0f);
            }
            rectF3.inset(bm.M(1.0f), bm.M(1.0f));
            float M2 = (rectF.top + bm.M(19.0f)) - j1bVar.getLayout().getLineBaseline(0);
            PointF pointF = tg5Var2.g;
            pointF.set(0.0f, M2);
            if (z) {
                pointF.offset((rectF.right - bm.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + bm.M(32.0f), 0.0f);
            }
            this.x = tg5Var2;
            this.d.i0(rectF2);
            this.n.i0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = M;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + bm.M(48.0f));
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
        ya5 ya5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(ya5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(ya5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject d2 = pk7.u1(znc.t0).d2(groupCallMessage.fromId);
        String l = qi3.l(d2);
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.o(d2);
        this.d.S(d2, ad0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.b0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        vf9 vf9Var = groupCallMessage.visibleReaction;
        j1b j1bVar = this.w;
        if (vf9Var == null) {
            CharSequence k0 = fc7.k0(groupCallMessage.message, false, true, j1bVar.getPaint());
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
        } else if (vf9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.b0(gu5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (vf9Var.g != 0) {
            qm qmVar = new qm(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = qmVar;
            qmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        j1bVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(sg5 sg5Var) {
        this.J = sg5Var;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        qf1 qf1Var = this.h;
        qf1Var.a.setAlpha(round);
        qf1Var.c.setAlpha(round);
        invalidate();
    }

    @Override
    public final void C0() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void o0(float f, int i) {
    }

    @Override
    public final void p(float f, float f2) {
    }

    @Override
    public final void O1(View view, float f, float f2) {
    }

    @Override
    public final void n(View view, float f, float f2) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
