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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class es1 extends uu1 {
    public final sza A3;
    public final pp4 B3;
    public final sza C3;
    public final pp4 D3;
    public final sza E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final yv1 J3;
    public final xia j3;
    public int k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public int q3;
    public int r3;
    public int s3;
    public long t3;
    public float u3;
    public float v3;
    public boolean w3;
    public final float x3;
    public final Paint y3;
    public final pp4 z3;

    public es1(yv1 yv1Var, Context context, wv1 wv1Var) {
        super(yv1Var, context, wv1Var);
        this.J3 = yv1Var;
        this.j3 = new xia(yv1Var.Na);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        Paint paint = new Paint(1);
        this.y3 = paint;
        pp4 pp4Var = new pp4(0.0f);
        this.z3 = pp4Var;
        sza szaVar = new sza(pp4Var);
        szaVar.h = 0.0f;
        szaVar.g = 2000.0f;
        szaVar.m = oq1.k(0.0f, 1500.0f, 1.0f);
        szaVar.b(new gw3(this) {
            public final es1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(sza szaVar2, float f, float f2) {
                byte b = r2;
                es1 es1Var = this.b;
                switch (b) {
                    case 0:
                        es1Var.invalidate();
                        return;
                    case 1:
                        es1Var.invalidate();
                        return;
                    default:
                        es1Var.invalidate();
                        return;
                }
            }
        });
        this.A3 = szaVar;
        pp4 pp4Var2 = new pp4(0.0f);
        this.B3 = pp4Var2;
        sza szaVar2 = new sza(pp4Var2);
        szaVar2.h = 0.0f;
        szaVar2.m = oq1.k(0.0f, 400.0f, 0.5f);
        szaVar2.b(new gw3(this) {
            public final es1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(sza szaVar22, float f, float f2) {
                byte b = r2;
                es1 es1Var = this.b;
                switch (b) {
                    case 0:
                        es1Var.invalidate();
                        return;
                    case 1:
                        es1Var.invalidate();
                        return;
                    default:
                        es1Var.invalidate();
                        return;
                }
            }
        });
        this.C3 = szaVar2;
        pp4 pp4Var3 = new pp4(0.0f);
        this.D3 = pp4Var3;
        sza szaVar3 = new sza(pp4Var3);
        szaVar3.h = 0.0f;
        szaVar3.m = oq1.k(0.0f, 200.0f, 1.0f);
        szaVar3.b(new gw3(this) {
            public final es1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(sza szaVar22, float f, float f2) {
                byte b = r2;
                es1 es1Var = this.b;
                switch (b) {
                    case 0:
                        es1Var.invalidate();
                        return;
                    case 1:
                        es1Var.invalidate();
                        return;
                    default:
                        es1Var.invalidate();
                        return;
                }
            }
        });
        this.E3 = szaVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(nm.M(2.0f));
    }

    public final void I1(android.graphics.Canvas r32, android.graphics.RectF r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.I1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void J1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.J1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void K1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        yv1 yv1Var = this.J3;
        if (z && (velocityTracker = yv1Var.K9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = yv1Var.K9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = yv1Var.K9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            yv1Var.K9 = null;
        }
        yv1Var.H9 = false;
        yv1Var.G0.R = true;
        rye ryeVar = yv1Var.r0;
        if (ryeVar != null) {
            ryeVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        float f;
        float f2;
        bxb bxbVar;
        xb7 d7;
        dc7 dc7Var;
        boolean z;
        ArrayList arrayList;
        bxb bxbVar2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        yv1 yv1Var = this.J3;
        if (motionEvent != null) {
            yv1Var.W4 = true;
        }
        if (yv1Var.v8() && yv1Var.E9 == null) {
            if (motionEvent == null) {
                if (yv1Var.H9) {
                    K1(false);
                }
                yv1Var.G9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) yv1Var).inPreviewMode;
                    if (!z2 && !yv1Var.J7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    yv1Var.G9 = z3;
                    if (!z3) {
                        yv1Var.H9 = false;
                    } else {
                        yv1Var.H9 = false;
                        yv1Var.I9 = motionEvent.getX();
                        yv1Var.J9 = motionEvent.getY();
                        VelocityTracker velocityTracker = yv1Var.K9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        yv1Var.K9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (yv1Var.G9 || yv1Var.H9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = yv1Var.K9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - yv1Var.I9;
                        float abs = Math.abs(motionEvent.getY() - yv1Var.J9);
                        if (yv1Var.G9 && !yv1Var.H9 && getScrollState() == 0 && x <= (-nm.d1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && yv1Var.K6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            yv1Var.G0.R = false;
                            yv1Var.G9 = false;
                            yv1Var.H9 = true;
                            yv1Var.I9 = motionEvent.getX();
                            rye ryeVar = yv1Var.r0;
                            ValueAnimator valueAnimator = ryeVar.N;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                ryeVar.N = null;
                            }
                            nm.x1(yv1Var.q1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (yv1Var.H9) {
                            yv1Var.r0.setProgress((-(motionEvent.getX() - yv1Var.I9)) / yv1Var.r0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (yv1Var.H9) {
                            VelocityTracker velocityTracker3 = yv1Var.K9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            K1(z4);
                        }
                        yv1Var.G9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !yv1Var.L9 && !yv1Var.F9 && yv1Var.E9 == null) {
            z = ((e) yv1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof pd2)) {
                    if (pressedChildView instanceof xh2) {
                        xh2 xh2Var = (xh2) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (xh2Var.m0()) {
                            aqf aqfVar = xh2Var.H0;
                            float f3 = (x2 - xh2Var.C0) - (xh2Var.M / 2.0f);
                            float paddingTop = (y - xh2Var.D0) - xh2Var.getPaddingTop();
                            zpf zpfVar = aqfVar.m;
                            if (zpfVar != null && zpfVar.n && aqfVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (yv1Var.E9 != null) {
                    yv1Var.Sc(0.0f);
                }
                yv1Var.E9 = pressedChildView;
                dc7 a = vzg.a(pressedChildView);
                boolean V4 = yv1Var.V4(a);
                int i = yv1Var.k4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && yv1Var.w4 == yv1Var.getUserConfig().e())) && (((arrayList = yv1Var.t4) == null || !arrayList.contains(a)) && ((yv1Var.j7(a) != 1 || (dc7.E0(a.k) != yv1Var.i7 && !a.C5())) && ((yv1Var.h != null || a.j1() >= 0) && (((bxbVar2 = yv1Var.e) == null || !qe2.c0(bxbVar2) || V4) && !yv1Var.J7() && (!dc7.q3(a.k) || !a.b4())))))) {
                    this.s3 = motionEvent.getPointerId(0);
                    yv1Var.F9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
                yv1Var.Sc(0.0f);
                yv1Var.E9 = null;
                return;
            }
        }
        if (yv1Var.E9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(nm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && yv1Var.F9 && !yv1Var.L9 && max <= (-nm.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                yv1Var.E9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                yv1Var.G0.R = false;
                yv1Var.F9 = false;
                yv1Var.L9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (yv1Var.L9) {
                if (Math.abs(max) >= nm.M(50.0f)) {
                    if (!this.w3) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.w3 = true;
                    }
                } else {
                    this.w3 = false;
                }
                float f4 = max;
                yv1Var.Sc(f4);
                dc7 a2 = vzg.a(yv1Var.E9);
                if (a2 != null && (a2.u4() || dc7.Z4(a2.k))) {
                    yv1Var.Qd(false, false);
                }
                View view = yv1Var.E9;
                if (view instanceof pd2) {
                    M1((pd2) view, f4);
                }
                invalidate();
            }
        } else if (yv1Var.E9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) == this.s3) {
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = yv1Var.E9;
                if (view2 instanceof pd2) {
                    f2 = ((pd2) view2).a2(false);
                } else if (view2 instanceof xh2) {
                    f2 = ((xh2) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= nm.M(50.0f)) {
                    dc7 a3 = vzg.a(yv1Var.E9);
                    boolean V42 = yv1Var.V4(a3);
                    xs1 xs1Var = yv1Var.h1;
                    if ((xs1Var != null && xs1Var.getVisibility() == 0 && ((!yv1Var.b1 || !V42) && !a3.Y1)) || ((bxbVar = yv1Var.e) != null && ((qe2.r0(bxbVar) && !yv1Var.u8()) || ((qe2.T(yv1Var.e) && !qe2.w(5, yv1Var.e) && !yv1Var.e.megagroup) || !qe2.n(yv1Var.e))))) {
                        if (a3.h1() != 0 && (d7 = yv1Var.d7(a3.h1())) != null && (dc7Var = d7.h) != null) {
                            a3 = dc7Var;
                        }
                        yv1Var.K5 = a3;
                        Bundle k = sh4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        yv1Var.hb(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        an3 an3Var = new an3(k);
                        an3Var.H2 = yv1Var;
                        yv1Var.presentFragment(an3Var);
                    } else {
                        yv1Var.uc(vzg.a(yv1Var.E9));
                    }
                }
            }
            View view3 = yv1Var.E9;
            if (view3 instanceof pd2) {
                f = ((pd2) view3).getSlidingOffsetX();
            } else if (view3 instanceof xh2) {
                f = ((xh2) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.v3 = f;
            if (f == 0.0f) {
                yv1Var.E9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            yv1Var.F9 = false;
            yv1Var.L9 = false;
            yv1Var.G0.R = true;
        }
    }

    @Override
    public final boolean M0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void M1(pd2 pd2Var, float f) {
        xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != pd2Var && (childAt instanceof pd2)) {
                pd2 pd2Var2 = (pd2) childAt;
                if (pd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    pd2Var2.setSlidingOffset(f);
                    pd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.J3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        yv1 yv1Var = this.J3;
        yv1Var.R8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (yv1Var.wa != 0.0f) {
            int save = canvas.save();
            if (yv1Var.Da != 0.0f) {
                f = (yv1Var.E0.getMeasuredHeight() - yv1Var.wa) * yv1Var.Da;
            } else {
                f = 0.0f;
            }
            float f2 = (-yv1Var.wa) - f;
            yv1Var.ib = f2;
            canvas.translate(0.0f, f2);
            I1(canvas, null);
            super.dispatchDraw(canvas);
            J1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            I1(canvas, null);
            super.dispatchDraw(canvas);
            J1(canvas, null);
        }
        canvas.restore();
    }

    @Override
    public final void draw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.J3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        qb9 qb9Var;
        a aVar;
        yv1 yv1Var = this.J3;
        ru1 ru1Var = yv1Var.D9;
        ru1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nm.r(ru1Var.f0);
            ru1Var.z = false;
        }
        if (!this.Z1 && ((qb9Var = yv1Var.Ga) == null || !qb9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) yv1Var).actionBar;
            if (!aVar.D() && !yv1Var.m8()) {
                L1(motionEvent);
                if (onInterceptTouchEvent || yv1Var.H9) {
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
        es1 es1Var;
        lu1 lu1Var;
        int i5;
        float f;
        yv1 yv1Var = this.J3;
        if (yv1Var.Mb && yv1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            yv1Var.ma = true;
            yv1Var.jd();
        }
        if (yv1Var.Mb && yv1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && yv1Var.H0 != null) {
            yv1Var.Mb = false;
            yv1Var.G0.G = false;
            dc7 dc7Var = (dc7) yv1Var.L6[0].get(yv1Var.Nb);
            if (dc7Var != null) {
                i5 = yv1Var.R6.indexOf(dc7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = yv1Var.H0.N + i5;
                if (yv1Var.Qb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = nm.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) yv1Var.Y9)) - M;
                int f7 = yv1Var.f7(dc7Var, false);
                hs1 hs1Var = yv1Var.G0;
                if (f7 <= measuredHeight) {
                    hs1Var.h1(i6, 0, true);
                } else {
                    hs1Var.h1(i6, Math.max(nm.M(50.0f) + yv1Var.q7(dc7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (yv1Var.Nb != 0 && (es1Var = yv1Var.E0) != null && (lu1Var = yv1Var.H0) != null && !lu1Var.R && !es1Var.Z1) {
            pd2 V6 = yv1Var.V6();
            int i7 = yv1Var.Ob;
            if (V6 == null) {
                if (i7 != Integer.MIN_VALUE) {
                    yv1Var.jb();
                }
            } else if (i7 == Integer.MIN_VALUE) {
                if (yv1Var.E0.getPaddingTop() > 0 && !yv1Var.Mb) {
                    yv1Var.Ob = V6.getTop();
                }
            } else {
                int top = V6.getTop() - i7;
                if (top != 0) {
                    yv1Var.E0.scrollBy(0, top);
                }
            }
        }
        int i8 = this.k3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                yv1Var.P7(false);
            }
            this.k3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            gs1 gs1Var = yv1Var.F0;
            if (gs1Var != null) {
                gs1Var.g();
            }
            yv1Var.x9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        yv1Var.o6 = false;
        ru1 ru1Var = yv1Var.D9;
        if (ru1Var != null && ru1Var.w()) {
            yv1Var.D9.v();
        }
        yv1Var.X7();
        yv1Var.r8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        we2 we2Var;
        yv1 yv1Var = this.J3;
        fo0 fo0Var = yv1Var.Ld;
        ru1 ru1Var = yv1Var.D9;
        ru1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nm.r(ru1Var.f0);
            ru1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            yv1Var.bb = true;
        }
        if (yv1Var.wa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, yv1Var.wa / nm.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (we2Var = yv1Var.ya) != null && !we2Var.V) {
                if (we2Var.O != 1.0f) {
                    float f = yv1Var.wa;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, nm.M(8.0f) + f);
                    yv1Var.za = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final es1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            es1 es1Var = this.b;
                            switch (b) {
                                case 0:
                                    yv1 yv1Var2 = es1Var.J3;
                                    yv1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yv1Var2.E0.invalidate();
                                    return;
                                case 1:
                                    yv1 yv1Var3 = es1Var.J3;
                                    yv1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yv1Var3.E0.invalidate();
                                    return;
                                case 2:
                                    yv1 yv1Var4 = es1Var.J3;
                                    yv1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yv1Var4.E0.invalidate();
                                    return;
                                default:
                                    yv1 yv1Var5 = es1Var.J3;
                                    yv1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yv1Var5.E0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    i63 i63Var = i63.f;
                    ofFloat.setInterpolator(i63Var);
                    ofFloat.start();
                    final we2 we2Var2 = yv1Var.ya;
                    jp1 jp1Var = new jp1(this, (byte) 7);
                    AnimatorSet animatorSet = we2Var2.N;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        we2Var2.N.cancel();
                    }
                    we2Var2.c0 = jp1Var;
                    we2Var2.N = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(we2Var2.O, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            we2 we2Var3 = we2Var2;
                            we2Var3.getClass();
                            switch (b) {
                                case 0:
                                    we2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    we2Var3.X.invalidate();
                                    es1 es1Var = we2Var3.e0;
                                    if (es1Var != null) {
                                        es1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    we2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    es1 es1Var2 = we2Var3.e0;
                                    if (es1Var2 != null) {
                                        es1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(we2Var2.P, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            we2 we2Var3 = we2Var2;
                            we2Var3.getClass();
                            switch (b) {
                                case 0:
                                    we2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    we2Var3.X.invalidate();
                                    es1 es1Var = we2Var3.e0;
                                    if (es1Var != null) {
                                        es1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    we2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    es1 es1Var2 = we2Var3.e0;
                                    if (es1Var2 != null) {
                                        es1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    we2Var2.N.addListener(new sz0(we2Var2, (byte) 26));
                    we2Var2.N.playTogether(ofFloat2, ofFloat3);
                    we2Var2.N.setDuration(120L);
                    we2Var2.N.setInterpolator(i63Var);
                    we2Var2.N.start();
                } else {
                    yv1Var.M4();
                }
            } else {
                we2 we2Var3 = yv1Var.ya;
                if (we2Var3 != null && we2Var3.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    we2 we2Var4 = yv1Var.ya;
                    if (currentTimeMillis - we2Var4.Y < 500 && we2Var4.Q) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        yv1Var.za = animatorSet2;
                        if (yv1Var.ya != null) {
                            fo0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(yv1Var.wa, nm.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final es1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                es1 es1Var = this.b;
                                switch (b) {
                                    case 0:
                                        yv1 yv1Var2 = es1Var.J3;
                                        yv1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        yv1 yv1Var3 = es1Var.J3;
                                        yv1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        yv1 yv1Var4 = es1Var.J3;
                                        yv1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var4.E0.invalidate();
                                        return;
                                    default:
                                        yv1 yv1Var5 = es1Var.J3;
                                        yv1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(i63.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(nm.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final es1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                es1 es1Var = this.b;
                                switch (b) {
                                    case 0:
                                        yv1 yv1Var2 = es1Var.J3;
                                        yv1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        yv1 yv1Var3 = es1Var.J3;
                                        yv1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        yv1 yv1Var4 = es1Var.J3;
                                        yv1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var4.E0.invalidate();
                                        return;
                                    default:
                                        yv1 yv1Var5 = es1Var.J3;
                                        yv1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(rc2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(yv1Var.wa, 0.0f);
                yv1Var.za = ofFloat6;
                if (yv1Var.ya != null) {
                    fo0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final es1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        es1 es1Var = this.b;
                        switch (b) {
                            case 0:
                                yv1 yv1Var2 = es1Var.J3;
                                yv1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var2.E0.invalidate();
                                return;
                            case 1:
                                yv1 yv1Var3 = es1Var.J3;
                                yv1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var3.E0.invalidate();
                                return;
                            case 2:
                                yv1 yv1Var4 = es1Var.J3;
                                yv1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var4.E0.invalidate();
                                return;
                            default:
                                yv1 yv1Var5 = es1Var.J3;
                                yv1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var5.E0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(rc2.V);
                ofFloat6.start();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) yv1Var).actionBar;
            if (!aVar.D() && !yv1Var.m8()) {
                L1(motionEvent);
                if (yv1Var.L9 || yv1Var.H9 || onTouchEvent) {
                    return true;
                }
            } else {
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.J3.p9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ew9 C4;
        k2g k2gVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.E9;
        if (view != null) {
            if ((view instanceof pd2) && (C4 = ((pd2) view).C4()) != null && (k2gVar = C4.j0) != null && C4.k0 && k2gVar.w && !k2gVar.E) {
                if (k2gVar.x) {
                    if (!k2gVar.y && (k2gVar.L & 3) != 1) {
                        return;
                    }
                } else {
                    return;
                }
            }
            L1(null);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.H3) {
            return;
        }
        hw1 hw1Var = this.J3.ad;
        if (hw1Var.b != 0) {
            int childCount = hw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                hw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void s1(View view, float f, float f2, boolean z) {
        xb7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            dc7 messageObject = pd2Var.getMessageObject();
            if (!messageObject.W3() && !messageObject.i3() && (currentMessagesGroup = pd2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof pd2)) {
                        pd2 pd2Var2 = (pd2) childAt;
                        if (pd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            pd2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void setItemAnimator(lh9 lh9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(lh9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            yv1 yv1Var = this.J3;
            yv1Var.W7();
            yv1Var.Y7();
        }
    }
}
