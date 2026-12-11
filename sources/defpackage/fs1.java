package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fs1 extends zu1 {
    public final zxa A3;
    public final eo4 B3;
    public final zxa C3;
    public boolean D3;
    private Path E3;
    public boolean F3;
    public int G3;
    public final hw1 H3;
    public int h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public int n3;
    public int o3;
    public int p3;
    public long q3;
    public float r3;
    public float s3;
    public boolean t3;
    public final float u3;
    public final Paint v3;
    public final Paint w3;
    public final eo4 x3;
    public final zxa y3;
    public final eo4 z3;

    public fs1(hw1 hw1Var, Context context, fw1 fw1Var) {
        super(hw1Var, context, fw1Var);
        this.H3 = hw1Var;
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList(10);
        this.u3 = 2000.0f;
        Paint paint = new Paint(1);
        this.v3 = paint;
        Paint paint2 = new Paint(1);
        this.w3 = paint2;
        eo4 eo4Var = new eo4(0.0f);
        this.x3 = eo4Var;
        zxa zxaVar = new zxa(eo4Var);
        zxaVar.h = 0.0f;
        zxaVar.g = 2000.0f;
        zxaVar.m = kq1.l(0.0f, 1500.0f, 1.0f);
        zxaVar.b(new av3(this) {
            public final fs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(zxa zxaVar2, float f, float f2) {
                byte b = r2;
                fs1 fs1Var = this.b;
                switch (b) {
                    case 0:
                        fs1Var.invalidate();
                        return;
                    case 1:
                        fs1Var.invalidate();
                        return;
                    default:
                        fs1Var.invalidate();
                        return;
                }
            }
        });
        this.y3 = zxaVar;
        eo4 eo4Var2 = new eo4(0.0f);
        this.z3 = eo4Var2;
        zxa zxaVar2 = new zxa(eo4Var2);
        zxaVar2.h = 0.0f;
        zxaVar2.m = kq1.l(0.0f, 400.0f, 0.5f);
        zxaVar2.b(new av3(this) {
            public final fs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(zxa zxaVar22, float f, float f2) {
                byte b = r2;
                fs1 fs1Var = this.b;
                switch (b) {
                    case 0:
                        fs1Var.invalidate();
                        return;
                    case 1:
                        fs1Var.invalidate();
                        return;
                    default:
                        fs1Var.invalidate();
                        return;
                }
            }
        });
        this.A3 = zxaVar2;
        eo4 eo4Var3 = new eo4(0.0f);
        this.B3 = eo4Var3;
        zxa zxaVar3 = new zxa(eo4Var3);
        zxaVar3.h = 0.0f;
        zxaVar3.m = kq1.l(0.0f, 200.0f, 1.0f);
        zxaVar3.b(new av3(this) {
            public final fs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(zxa zxaVar22, float f, float f2) {
                byte b = r2;
                fs1 fs1Var = this.b;
                switch (b) {
                    case 0:
                        fs1Var.invalidate();
                        return;
                    case 1:
                        fs1Var.invalidate();
                        return;
                    default:
                        fs1Var.invalidate();
                        return;
                }
            }
        });
        this.C3 = zxaVar3;
        this.E3 = new Path();
        this.G3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(am.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(am.M(2.0f));
    }

    public final void G1(android.graphics.Canvas r31, android.graphics.RectF r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs1.G1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void H1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs1.H1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        hw1 hw1Var = this.H3;
        if (z && (velocityTracker = hw1Var.D9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = hw1Var.D9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = hw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            hw1Var.D9 = null;
        }
        hw1Var.A9 = false;
        hw1Var.C0.R = true;
        s8c s8cVar = hw1Var.n0;
        if (s8cVar != null) {
            s8cVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        x97 U6;
        ca7 ca7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        hw1 hw1Var = this.H3;
        if (motionEvent != null) {
            hw1Var.R4 = true;
        }
        if (hw1Var.l8() && hw1Var.x9 == null) {
            if (motionEvent == null) {
                if (hw1Var.A9) {
                    I1(false);
                }
                hw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) hw1Var).inPreviewMode;
                    if (!z2 && !hw1Var.B7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hw1Var.z9 = z3;
                    if (!z3) {
                        hw1Var.A9 = false;
                    } else {
                        hw1Var.A9 = false;
                        hw1Var.B9 = motionEvent.getX();
                        hw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = hw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        hw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (hw1Var.z9 || hw1Var.A9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = hw1Var.D9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - hw1Var.B9;
                        float abs = Math.abs(motionEvent.getY() - hw1Var.C9);
                        if (hw1Var.z9 && !hw1Var.A9 && getScrollState() == 0 && x <= (-am.c1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && hw1Var.D6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            hw1Var.C0.R = false;
                            hw1Var.z9 = false;
                            hw1Var.A9 = true;
                            hw1Var.B9 = motionEvent.getX();
                            s8c s8cVar = hw1Var.n0;
                            ValueAnimator valueAnimator = s8cVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                s8cVar.K = null;
                            }
                            am.w1(hw1Var.m1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (hw1Var.A9) {
                            hw1Var.n0.setProgress((-(motionEvent.getX() - hw1Var.B9)) / hw1Var.n0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (hw1Var.A9) {
                            VelocityTracker velocityTracker3 = hw1Var.D9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            I1(z4);
                        }
                        hw1Var.z9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !hw1Var.E9 && !hw1Var.y9 && hw1Var.x9 == null) {
            z = ((e) hw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof td2)) {
                    if (pressedChildView instanceof mm1) {
                        mm1 mm1Var = (mm1) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (mm1Var.S()) {
                            kxc kxcVar = mm1Var.I0;
                            float f3 = (x2 - mm1Var.K0) - (mm1Var.j0 / 2.0f);
                            float paddingTop = (y - mm1Var.L0) - mm1Var.getPaddingTop();
                            jxc jxcVar = kxcVar.m;
                            if (jxcVar != null && jxcVar.n && kxcVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (hw1Var.x9 != null) {
                    hw1Var.Dc(0.0f);
                }
                hw1Var.x9 = pressedChildView;
                ca7 q7 = hw1Var.q7();
                boolean P4 = hw1Var.P4(q7);
                int i = hw1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && hw1Var.s4 == hw1Var.getUserConfig().e())) && (((arrayList = hw1Var.p4) == null || !arrayList.contains(q7)) && ((hw1Var.a7(q7) != 1 || (ca7.B0(q7.k) != hw1Var.d7 && !q7.o5())) && ((hw1Var.h != null || q7.f1() >= 0) && (((chat2 = hw1Var.e) == null || !ve2.c0(chat2) || P4) && !hw1Var.B7() && (!ca7.d3(q7.k) || !q7.O3())))))) {
                    this.p3 = motionEvent.getPointerId(0);
                    hw1Var.y9 = true;
                    this.n3 = (int) motionEvent.getX();
                    this.o3 = (int) motionEvent.getY();
                    return;
                }
                hw1Var.Dc(0.0f);
                hw1Var.x9 = null;
                return;
            }
        }
        if (hw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.p3) {
            int max = Math.max(am.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.n3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.o3);
            if (getScrollState() == 0 && hw1Var.y9 && !hw1Var.E9 && max <= (-am.c1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                hw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                hw1Var.C0.R = false;
                hw1Var.y9 = false;
                hw1Var.E9 = true;
                this.n3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (hw1Var.E9) {
                if (Math.abs(max) >= am.M(50.0f)) {
                    if (!this.t3) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.t3 = true;
                    }
                } else {
                    this.t3 = false;
                }
                float f4 = max;
                hw1Var.Dc(f4);
                ca7 q72 = hw1Var.q7();
                if (q72 != null && (q72.h4() || ca7.L4(q72.k))) {
                    hw1Var.yd(false, false);
                }
                View view = hw1Var.x9;
                if (view instanceof td2) {
                    K1((td2) view, f4);
                }
                invalidate();
            }
        } else if (hw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) == this.p3) {
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = hw1Var.x9;
                if (view2 instanceof td2) {
                    f2 = ((td2) view2).W1(false);
                } else if (view2 instanceof mm1) {
                    f2 = ((mm1) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= am.M(50.0f)) {
                    ca7 q73 = hw1Var.q7();
                    boolean P42 = hw1Var.P4(q73);
                    at1 at1Var = hw1Var.d1;
                    if ((at1Var != null && at1Var.getVisibility() == 0 && ((!hw1Var.X0 || !P42) && !q73.X1)) || ((chat = hw1Var.e) != null && ((ve2.r0(chat) && !hw1Var.k8()) || ((ve2.T(hw1Var.e) && !ve2.w(5, hw1Var.e) && !hw1Var.e.megagroup) || !ve2.n(hw1Var.e))))) {
                        if (q73.d1() != 0 && (U6 = hw1Var.U6(q73.d1())) != null && (ca7Var = U6.h) != null) {
                            q73 = ca7Var;
                        }
                        hw1Var.F5 = q73;
                        Bundle j = ah4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        hw1Var.Xa(j, q73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        am3 am3Var = new am3(j);
                        am3Var.E2 = hw1Var;
                        hw1Var.presentFragment(am3Var);
                    } else {
                        hw1Var.fc(hw1Var.q7());
                    }
                }
            }
            View view3 = hw1Var.x9;
            if (view3 instanceof td2) {
                f = ((td2) view3).getSlidingOffsetX();
            } else if (view3 instanceof mm1) {
                f = ((mm1) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.s3 = f;
            if (f == 0.0f) {
                hw1Var.x9 = null;
            }
            this.q3 = System.currentTimeMillis();
            this.r3 = 0.0f;
            invalidate();
            hw1Var.y9 = false;
            hw1Var.E9 = false;
            hw1Var.C0.R = true;
        }
    }

    @Override
    public final boolean K0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void K1(td2 td2Var, float f) {
        x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != td2Var && (childAt instanceof td2)) {
                td2 td2Var2 = (td2) childAt;
                if (td2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    td2Var2.setSlidingOffset(f);
                    td2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.H3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        hw1 hw1Var = this.H3;
        hw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (hw1Var.qa != 0.0f) {
            int save = canvas.save();
            if (hw1Var.xa != 0.0f) {
                f = (hw1Var.A0.getMeasuredHeight() - hw1Var.qa) * hw1Var.xa;
            } else {
                f = 0.0f;
            }
            float f2 = (-hw1Var.qa) - f;
            hw1Var.cb = f2;
            canvas.translate(0.0f, f2);
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
        }
        canvas.restore();
    }

    @Override
    public final void draw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.H3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h99 h99Var;
        a aVar;
        hw1 hw1Var = this.H3;
        wu1 wu1Var = hw1Var.w9;
        wu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            am.r(wu1Var.f0);
            wu1Var.z = false;
        }
        if (!this.W1 && ((h99Var = hw1Var.Aa) == null || !h99Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) hw1Var).actionBar;
            if (!aVar.C() && !hw1Var.c8()) {
                J1(motionEvent);
                if (onInterceptTouchEvent || hw1Var.A9) {
                    return true;
                }
            } else {
                return onInterceptTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fs1 fs1Var;
        qu1 qu1Var;
        View view;
        ca7 messageObject;
        int i5;
        float f;
        hw1 hw1Var = this.H3;
        if (hw1Var.Gb && hw1Var.Fb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            hw1Var.ga = true;
            hw1Var.Tc();
        }
        if (hw1Var.Gb && hw1Var.Fb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && hw1Var.D0 != null) {
            hw1Var.Gb = false;
            hw1Var.C0.G = false;
            ca7 ca7Var = (ca7) hw1Var.G6[0].get(hw1Var.Hb);
            if (ca7Var != null) {
                i5 = hw1Var.M6.indexOf(ca7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = hw1Var.D0.K + i5;
                if (hw1Var.Kb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = am.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) hw1Var.R9)) - M;
                int W6 = hw1Var.W6(ca7Var, false);
                is1 is1Var = hw1Var.C0;
                if (W6 <= measuredHeight) {
                    is1Var.h1(i6, 0, true);
                } else {
                    is1Var.h1(i6, Math.max(am.M(50.0f) + hw1Var.h7(ca7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (hw1Var.Hb != 0 && (fs1Var = hw1Var.A0) != null && (qu1Var = hw1Var.D0) != null && !qu1Var.O && !fs1Var.W1) {
            int childCount = fs1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = hw1Var.A0.getChildAt(i7);
                    if ((view instanceof td2) && (messageObject = ((td2) view).getMessageObject()) != null && messageObject.f1() == hw1Var.Hb && ca7.B0(messageObject.k) == hw1Var.l6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = hw1Var.Ib;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    hw1Var.Za();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (hw1Var.A0.getPaddingTop() > 0 && !hw1Var.Gb) {
                    hw1Var.Ib = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    hw1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.h3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                hw1Var.H7(false);
            }
            this.h3 = i10;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.G3 != measuredHeight2) {
            this.F3 = true;
            hs1 hs1Var = hw1Var.B0;
            if (hs1Var != null) {
                hs1Var.g();
            }
            hw1Var.q9.a();
            this.F3 = false;
            this.G3 = measuredHeight2;
        }
        hw1Var.j6 = false;
        wu1 wu1Var = hw1Var.w9;
        if (wu1Var != null && wu1Var.w()) {
            hw1Var.w9.v();
        }
        hw1Var.P7();
        hw1Var.h8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ye2 ye2Var;
        hw1 hw1Var = this.H3;
        on0 on0Var = hw1Var.Dd;
        wu1 wu1Var = hw1Var.w9;
        wu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            am.r(wu1Var.f0);
            wu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            hw1Var.Va = true;
        }
        if (hw1Var.qa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, hw1Var.qa / am.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (ye2Var = hw1Var.sa) != null && !ye2Var.S) {
                if (ye2Var.L != 1.0f) {
                    float f = hw1Var.qa;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, am.M(8.0f) + f);
                    hw1Var.ta = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final fs1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            fs1 fs1Var = this.b;
                            switch (b) {
                                case 0:
                                    hw1 hw1Var2 = fs1Var.H3;
                                    hw1Var2.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hw1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    hw1 hw1Var3 = fs1Var.H3;
                                    hw1Var3.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hw1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    hw1 hw1Var4 = fs1Var.H3;
                                    hw1Var4.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hw1Var4.A0.invalidate();
                                    return;
                                default:
                                    hw1 hw1Var5 = fs1Var.H3;
                                    hw1Var5.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hw1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    r63 r63Var = r63.f;
                    ofFloat.setInterpolator(r63Var);
                    ofFloat.start();
                    final ye2 ye2Var2 = hw1Var.sa;
                    jp1 jp1Var = new jp1(this, (byte) 6);
                    AnimatorSet animatorSet = ye2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        ye2Var2.K.cancel();
                    }
                    ye2Var2.Z = jp1Var;
                    ye2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ye2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ye2 ye2Var3 = ye2Var2;
                            ye2Var3.getClass();
                            switch (b) {
                                case 0:
                                    ye2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ye2Var3.U.invalidate();
                                    fs1 fs1Var = ye2Var3.b0;
                                    if (fs1Var != null) {
                                        fs1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    ye2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    fs1 fs1Var2 = ye2Var3.b0;
                                    if (fs1Var2 != null) {
                                        fs1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ye2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ye2 ye2Var3 = ye2Var2;
                            ye2Var3.getClass();
                            switch (b) {
                                case 0:
                                    ye2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ye2Var3.U.invalidate();
                                    fs1 fs1Var = ye2Var3.b0;
                                    if (fs1Var != null) {
                                        fs1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    ye2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    fs1 fs1Var2 = ye2Var3.b0;
                                    if (fs1Var2 != null) {
                                        fs1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ye2Var2.K.addListener(new l91(ye2Var2, (byte) 24));
                    ye2Var2.K.playTogether(ofFloat2, ofFloat3);
                    ye2Var2.K.setDuration(120L);
                    ye2Var2.K.setInterpolator(r63Var);
                    ye2Var2.K.start();
                } else {
                    hw1Var.H4();
                }
            } else {
                ye2 ye2Var3 = hw1Var.sa;
                if (ye2Var3 != null && ye2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ye2 ye2Var4 = hw1Var.sa;
                    if (currentTimeMillis - ye2Var4.V < 500 && ye2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        hw1Var.ta = animatorSet2;
                        if (hw1Var.sa != null) {
                            on0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(hw1Var.qa, am.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final fs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                fs1 fs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        hw1 hw1Var2 = fs1Var.H3;
                                        hw1Var2.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        hw1 hw1Var3 = fs1Var.H3;
                                        hw1Var3.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        hw1 hw1Var4 = fs1Var.H3;
                                        hw1Var4.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        hw1 hw1Var5 = fs1Var.H3;
                                        hw1Var5.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(r63.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(am.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final fs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                fs1 fs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        hw1 hw1Var2 = fs1Var.H3;
                                        hw1Var2.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        hw1 hw1Var3 = fs1Var.H3;
                                        hw1Var3.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        hw1 hw1Var4 = fs1Var.H3;
                                        hw1Var4.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        hw1 hw1Var5 = fs1Var.H3;
                                        hw1Var5.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(xc2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(hw1Var.qa, 0.0f);
                hw1Var.ta = ofFloat6;
                if (hw1Var.sa != null) {
                    on0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final fs1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        fs1 fs1Var = this.b;
                        switch (b) {
                            case 0:
                                hw1 hw1Var2 = fs1Var.H3;
                                hw1Var2.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var2.A0.invalidate();
                                return;
                            case 1:
                                hw1 hw1Var3 = fs1Var.H3;
                                hw1Var3.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var3.A0.invalidate();
                                return;
                            case 2:
                                hw1 hw1Var4 = fs1Var.H3;
                                hw1Var4.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var4.A0.invalidate();
                                return;
                            default:
                                hw1 hw1Var5 = fs1Var.H3;
                                hw1Var5.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(xc2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) hw1Var).actionBar;
            if (!aVar.C() && !hw1Var.c8()) {
                J1(motionEvent);
                if (hw1Var.E9 || hw1Var.A9 || onTouchEvent) {
                    return true;
                }
            } else {
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final void r1(View view, float f, float f2, boolean z) {
        x97 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            ca7 messageObject = td2Var.getMessageObject();
            if (!messageObject.J3() && !messageObject.V2() && (currentMessagesGroup = td2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof td2)) {
                        td2 td2Var2 = (td2) childAt;
                        if (td2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            td2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.H3.i9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        au9 h4;
        v9d v9dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.H3.x9;
        if (view != null) {
            if ((view instanceof td2) && (h4 = ((td2) view).h4()) != null && (v9dVar = h4.g0) != null && h4.h0 && v9dVar.w && !v9dVar.E) {
                if (v9dVar.x) {
                    if (!v9dVar.y && (v9dVar.L & 3) != 1) {
                        return;
                    }
                } else {
                    return;
                }
            }
            J1(null);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.F3) {
            return;
        }
        qw1 qw1Var = this.H3.Sc;
        if (qw1Var.b != 0) {
            int childCount = qw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                qw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(if9 if9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(if9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            hw1 hw1Var = this.H3;
            hw1Var.O7();
            hw1Var.Q7();
        }
    }
}
