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
public final class fe5 extends ViewGroup implements wk2, ut7, wa4 {
    public static final Rect M = new Rect();
    public final dd5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public ce5 J;
    public final e41 K;
    public final RectF L;
    public final in0 a;
    public final in0 b;
    public final xk2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final mf1 h;
    public final ImageReceiver n;
    public jm r;
    public wb9 s;
    public final hxa w;
    public de5 x;
    public boolean y;

    public fe5(Context context) {
        super(context);
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 320L, false);
        this.b = new in0(1, this, n63Var, 320L, false);
        this.c = new xk2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        mf1 mf1Var = new mf1();
        this.h = mf1Var;
        this.E = new dd5(this, (byte) 3);
        this.K = new e41(this, (byte) 6);
        this.L = new RectF();
        hxa hxaVar = new hxa(context);
        this.w = hxaVar;
        hxaVar.setDisablePaddingsOffset(true);
        hxaVar.setTextSize(14.0f);
        hxaVar.setTextColor(-1);
        hxaVar.setLinkTextColor(-11683585);
        hxaVar.setHintTextColor(-1);
        addView(hxaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.q0(ul.M(11.0f));
        mf1Var.c.setStrokeWidth(ul.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final void I(float f, float f2) {
        ce5 ce5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (ce5Var = this.J) != null && (groupCallMessage = this.I) != null) {
            ((wb5) ce5Var).a(groupCallMessage);
        }
    }

    @Override
    public final boolean Q0(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean X1() {
        return false;
    }

    public final int a(float f, float f2) {
        de5 de5Var = this.x;
        if (de5Var != null) {
            RectF rectF = de5Var.e;
            RectF rectF2 = this.L;
            rectF2.set(rectF);
            rectF2.inset(-ul.M(5.0f), -ul.M(5.0f));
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
        if (i == yt7.n4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        de5 de5Var = this.x;
        if (de5Var != null) {
            canvas.drawPath(de5Var.d, this.e);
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
                rectF2.inset(ul.M(1.0f), ul.M(1.0f));
                this.h.a(ul.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.h(canvas, null);
            this.n.h(canvas, null);
            jm jmVar = this.r;
            if (jmVar != null) {
                jmVar.draw(canvas);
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
        de5 de5Var = this.x;
        if (de5Var != null) {
            return de5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.n.I();
        jm jmVar = this.r;
        if (jmVar != null) {
            jmVar.b(this);
        }
        yt7.e().b(this, yt7.n4);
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
        jm jmVar = this.r;
        if (jmVar != null) {
            jmVar.o(this);
        }
        yt7.e().n(this, yt7.n4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        de5 de5Var = this.x;
        if (de5Var == null) {
            return;
        }
        int round = Math.round(de5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        hxa hxaVar = this.w;
        hxaVar.layout(round, round2, hxaVar.getMeasuredWidth() + round, hxaVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        de5 de5Var = this.x;
        if (de5Var == null || this.y || de5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            wb9 wb9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - ul.M(44.0f), Integer.MIN_VALUE);
            hxa hxaVar = this.w;
            hxaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = hxaVar.getMeasuredWidth();
            if (wb9Var == null) {
                ceil = ul.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + ul.M(70.0f);
            }
            int e = ez6.e(8.0f, hxaVar.getMeasuredHeight(), ul.M(28.0f));
            de5 de5Var2 = new de5();
            de5Var2.a = size;
            de5Var2.b = e;
            RectF rectF = de5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, e);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            de5Var2.d.addRoundRect(rectF, ul.M(14.0f), ul.M(14.0f), Path.Direction.CW);
            if (hxaVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = de5Var2.e;
            rectF2.set(0.0f, 0.0f, ul.M(22.0f), ul.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-ul.M(4.0f)) - rectF2.width(), ul.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(ul.M(4.0f), ul.M(3.0f));
            }
            RectF rectF3 = de5Var2.f;
            rectF3.set(0.0f, 0.0f, ul.M(28.0f), ul.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + ul.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - ul.M(33.0f), 0.0f);
            }
            rectF3.inset(ul.M(1.0f), ul.M(1.0f));
            float M2 = (rectF.top + ul.M(19.0f)) - hxaVar.getLayout().getLineBaseline(0);
            PointF pointF = de5Var2.g;
            pointF.set(0.0f, M2);
            if (z) {
                pointF.offset((rectF.right - ul.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + ul.M(32.0f), 0.0f);
            }
            this.x = de5Var2;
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
        this.h.f = Math.round(this.x.c.width() + ul.M(48.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        mf1 mf1Var = this.h;
        mf1Var.a.setAlpha(round);
        mf1Var.c.setAlpha(round);
        invalidate();
    }

    public void set(GroupCallMessage groupCallMessage) {
        char c;
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        dd5 dd5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(dd5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(dd5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject b2 = qh7.s1(uic.t0).b2(groupCallMessage.fromId);
        String l = ai3.l(b2);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.o(b2);
        this.d.U(b2, uc0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.d0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        wb9 wb9Var = groupCallMessage.visibleReaction;
        hxa hxaVar = this.w;
        if (wb9Var == null) {
            CharSequence j0 = k97.j0(groupCallMessage.message, false, true, hxaVar.getPaint());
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
        } else if (wb9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.d0(sr5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (wb9Var.g != 0) {
            jm jmVar = new jm(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = jmVar;
            jmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        hxaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(ce5 ce5Var) {
        this.J = ce5Var;
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void i(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    @Override
    public final void z1(View view, float f, float f2) {
    }
}
