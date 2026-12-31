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
public final class jr1 extends wt1 {
    public final ata A3;
    public final dn4 B3;
    public final ata C3;
    public final dn4 D3;
    public final ata E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final wu1 J3;
    public final qca j3;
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
    public final dn4 z3;

    public jr1(wu1 wu1Var, Context context, uu1 uu1Var) {
        super(wu1Var, context, uu1Var);
        this.J3 = wu1Var;
        this.j3 = new qca(wu1Var.Na);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        Paint paint = new Paint(1);
        this.y3 = paint;
        dn4 dn4Var = new dn4(0.0f);
        this.z3 = dn4Var;
        ata ataVar = new ata(dn4Var);
        ataVar.h = 0.0f;
        ataVar.g = 2000.0f;
        ataVar.m = vp1.k(0.0f, 1500.0f, 1.0f);
        ataVar.b(new qu3(this) {
            public final jr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ata ataVar2, float f, float f2) {
                byte b = r2;
                jr1 jr1Var = this.b;
                switch (b) {
                    case 0:
                        jr1Var.invalidate();
                        return;
                    case 1:
                        jr1Var.invalidate();
                        return;
                    default:
                        jr1Var.invalidate();
                        return;
                }
            }
        });
        this.A3 = ataVar;
        dn4 dn4Var2 = new dn4(0.0f);
        this.B3 = dn4Var2;
        ata ataVar2 = new ata(dn4Var2);
        ataVar2.h = 0.0f;
        ataVar2.m = vp1.k(0.0f, 400.0f, 0.5f);
        ataVar2.b(new qu3(this) {
            public final jr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ata ataVar22, float f, float f2) {
                byte b = r2;
                jr1 jr1Var = this.b;
                switch (b) {
                    case 0:
                        jr1Var.invalidate();
                        return;
                    case 1:
                        jr1Var.invalidate();
                        return;
                    default:
                        jr1Var.invalidate();
                        return;
                }
            }
        });
        this.C3 = ataVar2;
        dn4 dn4Var3 = new dn4(0.0f);
        this.D3 = dn4Var3;
        ata ataVar3 = new ata(dn4Var3);
        ataVar3.h = 0.0f;
        ataVar3.m = vp1.k(0.0f, 200.0f, 1.0f);
        ataVar3.b(new qu3(this) {
            public final jr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ata ataVar22, float f, float f2) {
                byte b = r2;
                jr1 jr1Var = this.b;
                switch (b) {
                    case 0:
                        jr1Var.invalidate();
                        return;
                    case 1:
                        jr1Var.invalidate();
                        return;
                    default:
                        jr1Var.invalidate();
                        return;
                }
            }
        });
        this.E3 = ataVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    public final void I1(android.graphics.Canvas r32, android.graphics.RectF r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.I1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void J1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.J1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void K1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        wu1 wu1Var = this.J3;
        if (z && (velocityTracker = wu1Var.K9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = wu1Var.K9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = wu1Var.K9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            wu1Var.K9 = null;
        }
        wu1Var.H9 = false;
        wu1Var.G0.R = true;
        b7f b7fVar = wu1Var.r0;
        if (b7fVar != null) {
            b7fVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        float f;
        float f2;
        iqb iqbVar;
        u77 d7;
        z77 z77Var;
        boolean z;
        ArrayList arrayList;
        iqb iqbVar2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        wu1 wu1Var = this.J3;
        if (motionEvent != null) {
            wu1Var.W4 = true;
        }
        if (wu1Var.v8() && wu1Var.E9 == null) {
            if (motionEvent == null) {
                if (wu1Var.H9) {
                    K1(false);
                }
                wu1Var.G9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) wu1Var).inPreviewMode;
                    if (!z2 && !wu1Var.J7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    wu1Var.G9 = z3;
                    if (!z3) {
                        wu1Var.H9 = false;
                    } else {
                        wu1Var.H9 = false;
                        wu1Var.I9 = motionEvent.getX();
                        wu1Var.J9 = motionEvent.getY();
                        VelocityTracker velocityTracker = wu1Var.K9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        wu1Var.K9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (wu1Var.G9 || wu1Var.H9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = wu1Var.K9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - wu1Var.I9;
                        float abs = Math.abs(motionEvent.getY() - wu1Var.J9);
                        if (wu1Var.G9 && !wu1Var.H9 && getScrollState() == 0 && x <= (-pm.d1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && wu1Var.K6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            wu1Var.G0.R = false;
                            wu1Var.G9 = false;
                            wu1Var.H9 = true;
                            wu1Var.I9 = motionEvent.getX();
                            b7f b7fVar = wu1Var.r0;
                            ValueAnimator valueAnimator = b7fVar.N;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                b7fVar.N = null;
                            }
                            pm.x1(wu1Var.q1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (wu1Var.H9) {
                            wu1Var.r0.setProgress((-(motionEvent.getX() - wu1Var.I9)) / wu1Var.r0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (wu1Var.H9) {
                            VelocityTracker velocityTracker3 = wu1Var.K9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            K1(z4);
                        }
                        wu1Var.G9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !wu1Var.L9 && !wu1Var.F9 && wu1Var.E9 == null) {
            z = ((e) wu1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof hc2)) {
                    if (pressedChildView instanceof kg2) {
                        kg2 kg2Var = (kg2) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (kg2Var.k0()) {
                            dyf dyfVar = kg2Var.H0;
                            float f3 = (x2 - kg2Var.C0) - (kg2Var.M / 2.0f);
                            float paddingTop = (y - kg2Var.D0) - kg2Var.getPaddingTop();
                            cyf cyfVar = dyfVar.m;
                            if (cyfVar != null && cyfVar.n && dyfVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (wu1Var.E9 != null) {
                    wu1Var.Sc(0.0f);
                }
                wu1Var.E9 = pressedChildView;
                z77 a = mmh.a(pressedChildView);
                boolean V4 = wu1Var.V4(a);
                int i = wu1Var.k4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && wu1Var.w4 == wu1Var.getUserConfig().e())) && (((arrayList = wu1Var.t4) == null || !arrayList.contains(a)) && ((wu1Var.j7(a) != 1 || (z77.E0(a.k) != wu1Var.i7 && !a.C5())) && ((wu1Var.h != null || a.j1() >= 0) && (((iqbVar2 = wu1Var.e) == null || !gd2.c0(iqbVar2) || V4) && !wu1Var.J7() && (!z77.q3(a.k) || !a.b4())))))) {
                    this.s3 = motionEvent.getPointerId(0);
                    wu1Var.F9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
                wu1Var.Sc(0.0f);
                wu1Var.E9 = null;
                return;
            }
        }
        if (wu1Var.E9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(pm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && wu1Var.F9 && !wu1Var.L9 && max <= (-pm.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                wu1Var.E9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                wu1Var.G0.R = false;
                wu1Var.F9 = false;
                wu1Var.L9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (wu1Var.L9) {
                if (Math.abs(max) >= pm.M(50.0f)) {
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
                wu1Var.Sc(f4);
                z77 a2 = mmh.a(wu1Var.E9);
                if (a2 != null && (a2.u4() || z77.Z4(a2.k))) {
                    wu1Var.Qd(false, false);
                }
                View view = wu1Var.E9;
                if (view instanceof hc2) {
                    M1((hc2) view, f4);
                }
                invalidate();
            }
        } else if (wu1Var.E9 != null) {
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
                View view2 = wu1Var.E9;
                if (view2 instanceof hc2) {
                    f2 = ((hc2) view2).a2(false);
                } else if (view2 instanceof kg2) {
                    f2 = ((kg2) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= pm.M(50.0f)) {
                    z77 a3 = mmh.a(wu1Var.E9);
                    boolean V42 = wu1Var.V4(a3);
                    as1 as1Var = wu1Var.h1;
                    if ((as1Var != null && as1Var.getVisibility() == 0 && ((!wu1Var.b1 || !V42) && !a3.Y1)) || ((iqbVar = wu1Var.e) != null && ((gd2.r0(iqbVar) && !wu1Var.u8()) || ((gd2.T(wu1Var.e) && !gd2.w(5, wu1Var.e) && !wu1Var.e.megagroup) || !gd2.n(wu1Var.e))))) {
                        if (a3.h1() != 0 && (d7 = wu1Var.d7(a3.h1())) != null && (z77Var = d7.h) != null) {
                            a3 = z77Var;
                        }
                        wu1Var.K5 = a3;
                        Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
                        l.putBoolean("quote", true);
                        l.putBoolean("reply_to", true);
                        wu1Var.hb(l, a3);
                        l.putInt("messagesCount", 1);
                        l.putBoolean("canSelectTopics", true);
                        jl3 jl3Var = new jl3(l);
                        jl3Var.H2 = wu1Var;
                        wu1Var.presentFragment(jl3Var);
                    } else {
                        wu1Var.uc(mmh.a(wu1Var.E9));
                    }
                }
            }
            View view3 = wu1Var.E9;
            if (view3 instanceof hc2) {
                f = ((hc2) view3).getSlidingOffsetX();
            } else if (view3 instanceof kg2) {
                f = ((kg2) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.v3 = f;
            if (f == 0.0f) {
                wu1Var.E9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            wu1Var.F9 = false;
            wu1Var.L9 = false;
            wu1Var.G0.R = true;
        }
    }

    @Override
    public final boolean M0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void M1(hc2 hc2Var, float f) {
        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != hc2Var && (childAt instanceof hc2)) {
                hc2 hc2Var2 = (hc2) childAt;
                if (hc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    hc2Var2.setSlidingOffset(f);
                    hc2Var2.invalidate();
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
        wu1 wu1Var = this.J3;
        wu1Var.R8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (wu1Var.wa != 0.0f) {
            int save = canvas.save();
            if (wu1Var.Da != 0.0f) {
                f = (wu1Var.E0.getMeasuredHeight() - wu1Var.wa) * wu1Var.Da;
            } else {
                f = 0.0f;
            }
            float f2 = (-wu1Var.wa) - f;
            wu1Var.ib = f2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.onDraw(android.graphics.Canvas):void");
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
        e77 e77Var;
        a aVar;
        wu1 wu1Var = this.J3;
        tt1 tt1Var = wu1Var.D9;
        tt1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(tt1Var.f0);
            tt1Var.z = false;
        }
        if (!this.Z1 && ((e77Var = wu1Var.Ga) == null || !e77Var.b())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) wu1Var).actionBar;
            if (!aVar.D() && !wu1Var.m8()) {
                L1(motionEvent);
                if (onInterceptTouchEvent || wu1Var.H9) {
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
        jr1 jr1Var;
        nt1 nt1Var;
        int i5;
        float f;
        wu1 wu1Var = this.J3;
        if (wu1Var.Mb && wu1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            wu1Var.ma = true;
            wu1Var.jd();
        }
        if (wu1Var.Mb && wu1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && wu1Var.H0 != null) {
            wu1Var.Mb = false;
            wu1Var.G0.G = false;
            z77 z77Var = (z77) wu1Var.L6[0].get(wu1Var.Nb);
            if (z77Var != null) {
                i5 = wu1Var.R6.indexOf(z77Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = wu1Var.H0.N + i5;
                if (wu1Var.Qb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = pm.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) wu1Var.Y9)) - M;
                int f7 = wu1Var.f7(z77Var, false);
                mr1 mr1Var = wu1Var.G0;
                if (f7 <= measuredHeight) {
                    mr1Var.h1(i6, 0, true);
                } else {
                    mr1Var.h1(i6, Math.max(pm.M(50.0f) + wu1Var.q7(z77Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (wu1Var.Nb != 0 && (jr1Var = wu1Var.E0) != null && (nt1Var = wu1Var.H0) != null && !nt1Var.R && !jr1Var.Z1) {
            hc2 V6 = wu1Var.V6();
            int i7 = wu1Var.Ob;
            if (V6 == null) {
                if (i7 != Integer.MIN_VALUE) {
                    wu1Var.jb();
                }
            } else if (i7 == Integer.MIN_VALUE) {
                if (wu1Var.E0.getPaddingTop() > 0 && !wu1Var.Mb) {
                    wu1Var.Ob = V6.getTop();
                }
            } else {
                int top = V6.getTop() - i7;
                if (top != 0) {
                    wu1Var.E0.scrollBy(0, top);
                }
            }
        }
        int i8 = this.k3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                wu1Var.P7(false);
            }
            this.k3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            lr1 lr1Var = wu1Var.F0;
            if (lr1Var != null) {
                lr1Var.g();
            }
            wu1Var.x9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        wu1Var.o6 = false;
        tt1 tt1Var = wu1Var.D9;
        if (tt1Var != null && tt1Var.w()) {
            wu1Var.D9.v();
        }
        wu1Var.X7();
        wu1Var.r8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        md2 md2Var;
        wu1 wu1Var = this.J3;
        zn0 zn0Var = wu1Var.Ld;
        tt1 tt1Var = wu1Var.D9;
        tt1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(tt1Var.f0);
            tt1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            wu1Var.bb = true;
        }
        if (wu1Var.wa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, wu1Var.wa / pm.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (md2Var = wu1Var.ya) != null && !md2Var.V) {
                if (md2Var.O != 1.0f) {
                    float f = wu1Var.wa;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, pm.M(8.0f) + f);
                    wu1Var.za = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final jr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            jr1 jr1Var = this.b;
                            switch (b) {
                                case 0:
                                    wu1 wu1Var2 = jr1Var.J3;
                                    wu1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wu1Var2.E0.invalidate();
                                    return;
                                case 1:
                                    wu1 wu1Var3 = jr1Var.J3;
                                    wu1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wu1Var3.E0.invalidate();
                                    return;
                                case 2:
                                    wu1 wu1Var4 = jr1Var.J3;
                                    wu1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wu1Var4.E0.invalidate();
                                    return;
                                default:
                                    wu1 wu1Var5 = jr1Var.J3;
                                    wu1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wu1Var5.E0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    t43 t43Var = t43.f;
                    ofFloat.setInterpolator(t43Var);
                    ofFloat.start();
                    final md2 md2Var2 = wu1Var.ya;
                    ro1 ro1Var = new ro1(this, (byte) 7);
                    AnimatorSet animatorSet = md2Var2.N;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        md2Var2.N.cancel();
                    }
                    md2Var2.c0 = ro1Var;
                    md2Var2.N = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(md2Var2.O, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            md2 md2Var3 = md2Var2;
                            md2Var3.getClass();
                            switch (b) {
                                case 0:
                                    md2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    md2Var3.X.invalidate();
                                    jr1 jr1Var = md2Var3.e0;
                                    if (jr1Var != null) {
                                        jr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    md2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    jr1 jr1Var2 = md2Var3.e0;
                                    if (jr1Var2 != null) {
                                        jr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(md2Var2.P, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            md2 md2Var3 = md2Var2;
                            md2Var3.getClass();
                            switch (b) {
                                case 0:
                                    md2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    md2Var3.X.invalidate();
                                    jr1 jr1Var = md2Var3.e0;
                                    if (jr1Var != null) {
                                        jr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    md2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    jr1 jr1Var2 = md2Var3.e0;
                                    if (jr1Var2 != null) {
                                        jr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    md2Var2.N.addListener(new hz0(md2Var2, (byte) 26));
                    md2Var2.N.playTogether(ofFloat2, ofFloat3);
                    md2Var2.N.setDuration(120L);
                    md2Var2.N.setInterpolator(t43Var);
                    md2Var2.N.start();
                } else {
                    wu1Var.M4();
                }
            } else {
                md2 md2Var3 = wu1Var.ya;
                if (md2Var3 != null && md2Var3.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    md2 md2Var4 = wu1Var.ya;
                    if (currentTimeMillis - md2Var4.Y < 500 && md2Var4.Q) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        wu1Var.za = animatorSet2;
                        if (wu1Var.ya != null) {
                            zn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(wu1Var.wa, pm.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final jr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                jr1 jr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        wu1 wu1Var2 = jr1Var.J3;
                                        wu1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        wu1 wu1Var3 = jr1Var.J3;
                                        wu1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        wu1 wu1Var4 = jr1Var.J3;
                                        wu1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var4.E0.invalidate();
                                        return;
                                    default:
                                        wu1 wu1Var5 = jr1Var.J3;
                                        wu1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(t43.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(pm.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final jr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                jr1 jr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        wu1 wu1Var2 = jr1Var.J3;
                                        wu1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        wu1 wu1Var3 = jr1Var.J3;
                                        wu1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        wu1 wu1Var4 = jr1Var.J3;
                                        wu1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var4.E0.invalidate();
                                        return;
                                    default:
                                        wu1 wu1Var5 = jr1Var.J3;
                                        wu1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(jb2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(wu1Var.wa, 0.0f);
                wu1Var.za = ofFloat6;
                if (wu1Var.ya != null) {
                    zn0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final jr1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        jr1 jr1Var = this.b;
                        switch (b) {
                            case 0:
                                wu1 wu1Var2 = jr1Var.J3;
                                wu1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var2.E0.invalidate();
                                return;
                            case 1:
                                wu1 wu1Var3 = jr1Var.J3;
                                wu1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var3.E0.invalidate();
                                return;
                            case 2:
                                wu1 wu1Var4 = jr1Var.J3;
                                wu1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var4.E0.invalidate();
                                return;
                            default:
                                wu1 wu1Var5 = jr1Var.J3;
                                wu1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var5.E0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(jb2.V);
                ofFloat6.start();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) wu1Var).actionBar;
            if (!aVar.D() && !wu1Var.m8()) {
                L1(motionEvent);
                if (wu1Var.L9 || wu1Var.H9 || onTouchEvent) {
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
        fq9 C4;
        bag bagVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.E9;
        if (view != null) {
            if ((view instanceof hc2) && (C4 = ((hc2) view).C4()) != null && (bagVar = C4.j0) != null && C4.k0 && bagVar.w && !bagVar.E) {
                if (bagVar.x) {
                    if (!bagVar.y && (bagVar.L & 3) != 1) {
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
        fv1 fv1Var = this.J3.ad;
        if (fv1Var.b != 0) {
            int childCount = fv1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                fv1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void s1(View view, float f, float f2, boolean z) {
        u77 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            z77 messageObject = hc2Var.getMessageObject();
            if (!messageObject.W3() && !messageObject.i3() && (currentMessagesGroup = hc2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof hc2)) {
                        hc2 hc2Var2 = (hc2) childAt;
                        if (hc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            hc2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void setItemAnimator(ac9 ac9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(ac9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            wu1 wu1Var = this.J3;
            wu1Var.W7();
            wu1Var.Y7();
        }
    }
}
