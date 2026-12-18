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
public final class dl5 extends ViewGroup implements pm2, r18, df4 {
    public static final Rect P = new Rect();
    public final ff5 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public al5 M;
    public final a51 N;
    public final RectF O;
    public final fo0 a;
    public final fo0 b;
    public final qm2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final lg1 h;
    public final ImageReceiver n;
    public rm r;
    public vk9 s;
    public final h7b w;
    public bl5 x;
    public boolean y;

    public dl5(Context context) {
        super(context);
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 320L, false);
        this.b = new fo0(1, this, i83Var, 320L, false);
        this.c = new qm2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        lg1 lg1Var = new lg1();
        this.h = lg1Var;
        this.H = new ff5(this, (byte) 6);
        this.N = new a51(this, (byte) 6);
        this.O = new RectF();
        h7b h7bVar = new h7b(context);
        this.w = h7bVar;
        h7bVar.setDisablePaddingsOffset(true);
        h7bVar.setTextSize(14.0f);
        h7bVar.setTextColor(-1);
        h7bVar.setLinkTextColor(-11683585);
        h7bVar.setHintTextColor(-1);
        addView(h7bVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.p0(cm.M(11.0f));
        lg1Var.c.setStrokeWidth(cm.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(java.lang.CharSequence r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl5.b(java.lang.CharSequence):boolean");
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        lg1 lg1Var = this.h;
        lg1Var.a.setAlpha(round);
        lg1Var.c.setAlpha(round);
        invalidate();
    }

    public final int a(float f, float f2) {
        bl5 bl5Var = this.x;
        if (bl5Var != null) {
            RectF rectF = bl5Var.e;
            RectF rectF2 = this.O;
            rectF2.set(rectF);
            rectF2.inset(-cm.M(5.0f), -cm.M(5.0f));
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
    public final boolean b0(float f, float f2) {
        if (a(f, f2) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        bl5 bl5Var = this.x;
        if (bl5Var != null) {
            canvas.drawPath(bl5Var.d, this.e);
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
                rectF2.inset(cm.M(1.0f), cm.M(1.0f));
                this.h.a(cm.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.g(canvas);
            this.n.g(canvas);
            rm rmVar = this.r;
            if (rmVar != null) {
                rmVar.draw(canvas);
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
        bl5 bl5Var = this.x;
        if (bl5Var != null) {
            return bl5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.n.H();
        rm rmVar = this.r;
        if (rmVar != null) {
            rmVar.b(this);
        }
        v18.e().b(this, v18.n4);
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
        rm rmVar = this.r;
        if (rmVar != null) {
            rmVar.o(this);
        }
        v18.e().n(this, v18.n4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bl5 bl5Var = this.x;
        if (bl5Var == null) {
            return;
        }
        int round = Math.round(bl5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        h7b h7bVar = this.w;
        h7bVar.layout(round, round2, h7bVar.getMeasuredWidth() + round, h7bVar.getMeasuredHeight() + round2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int ceil;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        bl5 bl5Var = this.x;
        if (bl5Var == null || this.y || bl5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            vk9 vk9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - cm.M(44.0f), Integer.MIN_VALUE);
            h7b h7bVar = this.w;
            h7bVar.measure(makeMeasureSpec, 0);
            float measuredWidth = h7bVar.getMeasuredWidth();
            if (vk9Var == null) {
                ceil = cm.M(44.0f) + ((int) Math.ceil(measuredWidth));
            } else {
                ceil = ((int) Math.ceil(measuredWidth)) + cm.M(70.0f);
            }
            int c = ny6.c(8.0f, h7bVar.getMeasuredHeight(), cm.M(28.0f));
            bl5 bl5Var2 = new bl5();
            bl5Var2.a = size;
            bl5Var2.b = c;
            RectF rectF = bl5Var2.c;
            rectF.set(0.0f, 0.0f, ceil, c);
            rectF.offset((size - ceil) / 2.0f, 0.0f);
            bl5Var2.d.addRoundRect(rectF, cm.M(14.0f), cm.M(14.0f), Path.Direction.CW);
            if (h7bVar.getLayout().getParagraphDirection(0) == -1) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF2 = bl5Var2.e;
            rectF2.set(0.0f, 0.0f, cm.M(22.0f), cm.M(22.0f));
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-cm.M(4.0f)) - rectF2.width(), cm.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(cm.M(4.0f), cm.M(3.0f));
            }
            RectF rectF3 = bl5Var2.f;
            rectF3.set(0.0f, 0.0f, cm.M(28.0f), cm.M(28.0f));
            if (z) {
                rectF3.offset(rectF.left + cm.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - cm.M(33.0f), 0.0f);
            }
            rectF3.inset(cm.M(1.0f), cm.M(1.0f));
            float M = (rectF.top + cm.M(19.0f)) - h7bVar.getLayout().getLineBaseline(0);
            PointF pointF = bl5Var2.g;
            pointF.set(0.0f, M);
            if (z) {
                pointF.offset((rectF.right - cm.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + cm.M(32.0f), 0.0f);
            }
            this.x = bl5Var2;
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
        this.h.f = Math.round(this.x.c.width() + cm.M(48.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    @Override
    public final boolean r0() {
        return false;
    }

    public void set(GroupCallMessage groupCallMessage) {
        char c;
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        ff5 ff5Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(ff5Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(ff5Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject b2 = ep7.s1(ztc.w0).b2(groupCallMessage.fromId);
        String l = gl3.l(b2);
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.o(b2);
        this.d.T(b2, ld0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.c0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        vk9 vk9Var = groupCallMessage.visibleReaction;
        h7b h7bVar = this.w;
        if (vk9Var == null) {
            CharSequence j0 = ug7.j0(groupCallMessage.message, false, true, h7bVar.getPaint());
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
        } else if (vk9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.c0(qy5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (vk9Var.g != 0) {
            rm rmVar = new rm(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = rmVar;
            rmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        h7bVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(al5 al5Var) {
        this.M = al5Var;
    }

    @Override
    public final void v(float f, float f2) {
        al5 al5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) == 1 && (al5Var = this.M) != null && (groupCallMessage = this.L) != null) {
            ((ui5) al5Var).a(groupCallMessage);
        }
    }

    @Override
    public final void N() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void z0(float f, int i) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    @Override
    public final void j0(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
