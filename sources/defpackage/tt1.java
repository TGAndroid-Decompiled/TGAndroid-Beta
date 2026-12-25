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
public final class tt1 extends nw1 {
    public final h8b A3;
    public final rt4 B3;
    public final h8b C3;
    public final rt4 D3;
    public final h8b E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final wx1 J3;
    public final oqa j3;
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
    public final rt4 z3;

    public tt1(wx1 wx1Var, Context context, ux1 ux1Var) {
        super(wx1Var, context, ux1Var);
        this.J3 = wx1Var;
        this.j3 = new oqa(wx1Var.Ma);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        Paint paint = new Paint(1);
        this.y3 = paint;
        rt4 rt4Var = new rt4(0.0f);
        this.z3 = rt4Var;
        h8b h8bVar = new h8b(rt4Var);
        h8bVar.h = 0.0f;
        h8bVar.g = 2000.0f;
        h8bVar.m = bs1.k(0.0f, 1500.0f, 1.0f);
        h8bVar.b(new kz3(this) {
            public final tt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(h8b h8bVar2, float f, float f2) {
                byte b = r2;
                tt1 tt1Var = this.b;
                switch (b) {
                    case 0:
                        tt1Var.invalidate();
                        return;
                    case 1:
                        tt1Var.invalidate();
                        return;
                    default:
                        tt1Var.invalidate();
                        return;
                }
            }
        });
        this.A3 = h8bVar;
        rt4 rt4Var2 = new rt4(0.0f);
        this.B3 = rt4Var2;
        h8b h8bVar2 = new h8b(rt4Var2);
        h8bVar2.h = 0.0f;
        h8bVar2.m = bs1.k(0.0f, 400.0f, 0.5f);
        h8bVar2.b(new kz3(this) {
            public final tt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(h8b h8bVar22, float f, float f2) {
                byte b = r2;
                tt1 tt1Var = this.b;
                switch (b) {
                    case 0:
                        tt1Var.invalidate();
                        return;
                    case 1:
                        tt1Var.invalidate();
                        return;
                    default:
                        tt1Var.invalidate();
                        return;
                }
            }
        });
        this.C3 = h8bVar2;
        rt4 rt4Var3 = new rt4(0.0f);
        this.D3 = rt4Var3;
        h8b h8bVar3 = new h8b(rt4Var3);
        h8bVar3.h = 0.0f;
        h8bVar3.m = bs1.k(0.0f, 200.0f, 1.0f);
        h8bVar3.b(new kz3(this) {
            public final tt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(h8b h8bVar22, float f, float f2) {
                byte b = r2;
                tt1 tt1Var = this.b;
                switch (b) {
                    case 0:
                        tt1Var.invalidate();
                        return;
                    case 1:
                        tt1Var.invalidate();
                        return;
                    default:
                        tt1Var.invalidate();
                        return;
                }
            }
        });
        this.E3 = h8bVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cn.M(2.0f));
    }

    public final void I1(android.graphics.Canvas r32, android.graphics.RectF r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt1.I1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void J1(android.graphics.Canvas r22, android.graphics.RectF r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt1.J1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void K1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        wx1 wx1Var = this.J3;
        if (z && (velocityTracker = wx1Var.J9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = wx1Var.J9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = wx1Var.J9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            wx1Var.J9 = null;
        }
        wx1Var.G9 = false;
        wx1Var.G0.R = true;
        zjc zjcVar = wx1Var.r0;
        if (zjcVar != null) {
            zjcVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        lh7 a7;
        qh7 qh7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        wx1 wx1Var = this.J3;
        if (motionEvent != null) {
            wx1Var.V4 = true;
        }
        if (wx1Var.s8() && wx1Var.D9 == null) {
            if (motionEvent == null) {
                if (wx1Var.G9) {
                    K1(false);
                }
                wx1Var.F9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) wx1Var).inPreviewMode;
                    if (!z2 && !wx1Var.G7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    wx1Var.F9 = z3;
                    if (!z3) {
                        wx1Var.G9 = false;
                    } else {
                        wx1Var.G9 = false;
                        wx1Var.H9 = motionEvent.getX();
                        wx1Var.I9 = motionEvent.getY();
                        VelocityTracker velocityTracker = wx1Var.J9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        wx1Var.J9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (wx1Var.F9 || wx1Var.G9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = wx1Var.J9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - wx1Var.H9;
                        float abs = Math.abs(motionEvent.getY() - wx1Var.I9);
                        if (wx1Var.F9 && !wx1Var.G9 && getScrollState() == 0 && x <= (-cn.d1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && wx1Var.J6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            wx1Var.G0.R = false;
                            wx1Var.F9 = false;
                            wx1Var.G9 = true;
                            wx1Var.H9 = motionEvent.getX();
                            zjc zjcVar = wx1Var.r0;
                            ValueAnimator valueAnimator = zjcVar.N;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                zjcVar.N = null;
                            }
                            cn.x1(wx1Var.q1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (wx1Var.G9) {
                            wx1Var.r0.setProgress((-(motionEvent.getX() - wx1Var.H9)) / wx1Var.r0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (wx1Var.G9) {
                            VelocityTracker velocityTracker3 = wx1Var.J9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            K1(z4);
                        }
                        wx1Var.F9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !wx1Var.K9 && !wx1Var.E9 && wx1Var.D9 == null) {
            z = ((e) wx1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof dg2)) {
                    if (pressedChildView instanceof qk2) {
                        qk2 qk2Var = (qk2) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (qk2Var.k0()) {
                            cbd cbdVar = qk2Var.H0;
                            float f3 = (x2 - qk2Var.C0) - (qk2Var.M / 2.0f);
                            float paddingTop = (y - qk2Var.D0) - qk2Var.getPaddingTop();
                            bbd bbdVar = cbdVar.m;
                            if (bbdVar != null && bbdVar.n && cbdVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (wx1Var.D9 != null) {
                    wx1Var.Nc(0.0f);
                }
                wx1Var.D9 = pressedChildView;
                qh7 a = lje.a(pressedChildView);
                boolean U4 = wx1Var.U4(a);
                int i = wx1Var.k4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && wx1Var.w4 == wx1Var.getUserConfig().e())) && (((arrayList = wx1Var.t4) == null || !arrayList.contains(a)) && ((wx1Var.g7(a) != 1 || (qh7.E0(a.k) != wx1Var.h7 && !a.A5())) && ((wx1Var.h != null || a.i1() >= 0) && (((chat2 = wx1Var.e) == null || !fh2.c0(chat2) || U4) && !wx1Var.G7() && (!qh7.o3(a.k) || !a.Z3())))))) {
                    this.s3 = motionEvent.getPointerId(0);
                    wx1Var.E9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
                wx1Var.Nc(0.0f);
                wx1Var.D9 = null;
                return;
            }
        }
        if (wx1Var.D9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(cn.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && wx1Var.E9 && !wx1Var.K9 && max <= (-cn.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                wx1Var.D9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                wx1Var.G0.R = false;
                wx1Var.E9 = false;
                wx1Var.K9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (wx1Var.K9) {
                if (Math.abs(max) >= cn.M(50.0f)) {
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
                wx1Var.Nc(f4);
                qh7 a2 = lje.a(wx1Var.D9);
                if (a2 != null && (a2.s4() || qh7.X4(a2.k))) {
                    wx1Var.Kd(false, false);
                }
                View view = wx1Var.D9;
                if (view instanceof dg2) {
                    M1((dg2) view, f4);
                }
                invalidate();
            }
        } else if (wx1Var.D9 != null) {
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
                View view2 = wx1Var.D9;
                if (view2 instanceof dg2) {
                    f2 = ((dg2) view2).X1(false);
                } else if (view2 instanceof qk2) {
                    f2 = ((qk2) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= cn.M(50.0f)) {
                    qh7 a3 = lje.a(wx1Var.D9);
                    boolean U42 = wx1Var.U4(a3);
                    nu1 nu1Var = wx1Var.h1;
                    if ((nu1Var != null && nu1Var.getVisibility() == 0 && ((!wx1Var.b1 || !U42) && !a3.Y1)) || ((chat = wx1Var.e) != null && ((fh2.r0(chat) && !wx1Var.r8()) || ((fh2.T(wx1Var.e) && !fh2.w(5, wx1Var.e) && !wx1Var.e.megagroup) || !fh2.n(wx1Var.e))))) {
                        if (a3.g1() != 0 && (a7 = wx1Var.a7(a3.g1())) != null && (qh7Var = a7.h) != null) {
                            a3 = qh7Var;
                        }
                        wx1Var.J5 = a3;
                        Bundle k = pl4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        wx1Var.eb(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        eq3 eq3Var = new eq3(k);
                        eq3Var.H2 = wx1Var;
                        wx1Var.presentFragment(eq3Var);
                    } else {
                        wx1Var.pc(lje.a(wx1Var.D9));
                    }
                }
            }
            View view3 = wx1Var.D9;
            if (view3 instanceof dg2) {
                f = ((dg2) view3).getSlidingOffsetX();
            } else if (view3 instanceof qk2) {
                f = ((qk2) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.v3 = f;
            if (f == 0.0f) {
                wx1Var.D9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            wx1Var.E9 = false;
            wx1Var.K9 = false;
            wx1Var.G0.R = true;
        }
    }

    @Override
    public final boolean M0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void M1(dg2 dg2Var, float f) {
        lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != dg2Var && (childAt instanceof dg2)) {
                dg2 dg2Var2 = (dg2) childAt;
                if (dg2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    dg2Var2.setSlidingOffset(f);
                    dg2Var2.invalidate();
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
        wx1 wx1Var = this.J3;
        wx1Var.Q8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (wx1Var.va != 0.0f) {
            int save = canvas.save();
            if (wx1Var.Ca != 0.0f) {
                f = (wx1Var.E0.getMeasuredHeight() - wx1Var.va) * wx1Var.Ca;
            } else {
                f = 0.0f;
            }
            float f2 = (-wx1Var.va) - f;
            wx1Var.hb = f2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt1.onDraw(android.graphics.Canvas):void");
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
        di9 di9Var;
        a aVar;
        wx1 wx1Var = this.J3;
        kw1 kw1Var = wx1Var.C9;
        kw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(kw1Var.f0);
            kw1Var.z = false;
        }
        if (!this.Z1 && ((di9Var = wx1Var.Fa) == null || !di9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) wx1Var).actionBar;
            if (!aVar.E() && !wx1Var.j8()) {
                L1(motionEvent);
                if (onInterceptTouchEvent || wx1Var.G9) {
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
        tt1 tt1Var;
        ew1 ew1Var;
        View view;
        qh7 messageObject;
        int i5;
        float f;
        wx1 wx1Var = this.J3;
        if (wx1Var.Lb && wx1Var.Kb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            wx1Var.la = true;
            wx1Var.ed();
        }
        if (wx1Var.Lb && wx1Var.Kb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && wx1Var.H0 != null) {
            wx1Var.Lb = false;
            wx1Var.G0.G = false;
            qh7 qh7Var = (qh7) wx1Var.K6[0].get(wx1Var.Mb);
            if (qh7Var != null) {
                i5 = wx1Var.Q6.indexOf(qh7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = wx1Var.H0.N + i5;
                if (wx1Var.Pb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = cn.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) wx1Var.X9)) - M;
                int c7 = wx1Var.c7(qh7Var, false);
                wt1 wt1Var = wx1Var.G0;
                if (c7 <= measuredHeight) {
                    wt1Var.h1(i6, 0, true);
                } else {
                    wt1Var.h1(i6, Math.max(cn.M(50.0f) + wx1Var.n7(qh7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (wx1Var.Mb != 0 && (tt1Var = wx1Var.E0) != null && (ew1Var = wx1Var.H0) != null && !ew1Var.R && !tt1Var.Z1) {
            int childCount = tt1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = wx1Var.E0.getChildAt(i7);
                    if ((view instanceof dg2) && (messageObject = ((dg2) view).getMessageObject()) != null && messageObject.i1() == wx1Var.Mb && qh7.E0(messageObject.k) == wx1Var.p6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = wx1Var.Nb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    wx1Var.gb();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (wx1Var.E0.getPaddingTop() > 0 && !wx1Var.Lb) {
                    wx1Var.Nb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    wx1Var.E0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.k3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                wx1Var.M7(false);
            }
            this.k3 = i10;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            vt1 vt1Var = wx1Var.F0;
            if (vt1Var != null) {
                vt1Var.g();
            }
            wx1Var.w9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        wx1Var.n6 = false;
        kw1 kw1Var = wx1Var.C9;
        if (kw1Var != null && kw1Var.w()) {
            wx1Var.C9.v();
        }
        wx1Var.U7();
        wx1Var.o8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        lh2 lh2Var;
        wx1 wx1Var = this.J3;
        ep0 ep0Var = wx1Var.Kd;
        kw1 kw1Var = wx1Var.C9;
        kw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(kw1Var.f0);
            kw1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            wx1Var.ab = true;
        }
        if (wx1Var.va != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, wx1Var.va / cn.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (lh2Var = wx1Var.xa) != null && !lh2Var.V) {
                if (lh2Var.O != 1.0f) {
                    float f = wx1Var.va;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, cn.M(8.0f) + f);
                    wx1Var.ya = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final tt1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            tt1 tt1Var = this.b;
                            switch (b) {
                                case 0:
                                    wx1 wx1Var2 = tt1Var.J3;
                                    wx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wx1Var2.E0.invalidate();
                                    return;
                                case 1:
                                    wx1 wx1Var3 = tt1Var.J3;
                                    wx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wx1Var3.E0.invalidate();
                                    return;
                                case 2:
                                    wx1 wx1Var4 = tt1Var.J3;
                                    wx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wx1Var4.E0.invalidate();
                                    return;
                                default:
                                    wx1 wx1Var5 = tt1Var.J3;
                                    wx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    wx1Var5.E0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    k93 k93Var = k93.f;
                    ofFloat.setInterpolator(k93Var);
                    ofFloat.start();
                    final lh2 lh2Var2 = wx1Var.xa;
                    xq1 xq1Var = new xq1(this, (byte) 7);
                    AnimatorSet animatorSet = lh2Var2.N;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        lh2Var2.N.cancel();
                    }
                    lh2Var2.c0 = xq1Var;
                    lh2Var2.N = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(lh2Var2.O, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            lh2 lh2Var3 = lh2Var2;
                            lh2Var3.getClass();
                            switch (b) {
                                case 0:
                                    lh2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    lh2Var3.X.invalidate();
                                    tt1 tt1Var = lh2Var3.e0;
                                    if (tt1Var != null) {
                                        tt1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    lh2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    tt1 tt1Var2 = lh2Var3.e0;
                                    if (tt1Var2 != null) {
                                        tt1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(lh2Var2.P, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            lh2 lh2Var3 = lh2Var2;
                            lh2Var3.getClass();
                            switch (b) {
                                case 0:
                                    lh2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    lh2Var3.X.invalidate();
                                    tt1 tt1Var = lh2Var3.e0;
                                    if (tt1Var != null) {
                                        tt1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    lh2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    tt1 tt1Var2 = lh2Var3.e0;
                                    if (tt1Var2 != null) {
                                        tt1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    lh2Var2.N.addListener(new p01(lh2Var2, (byte) 27));
                    lh2Var2.N.playTogether(ofFloat2, ofFloat3);
                    lh2Var2.N.setDuration(120L);
                    lh2Var2.N.setInterpolator(k93Var);
                    lh2Var2.N.start();
                } else {
                    wx1Var.M4();
                }
            } else {
                lh2 lh2Var3 = wx1Var.xa;
                if (lh2Var3 != null && lh2Var3.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    lh2 lh2Var4 = wx1Var.xa;
                    if (currentTimeMillis - lh2Var4.Y < 500 && lh2Var4.Q) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        wx1Var.ya = animatorSet2;
                        if (wx1Var.xa != null) {
                            ep0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(wx1Var.va, cn.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final tt1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                tt1 tt1Var = this.b;
                                switch (b) {
                                    case 0:
                                        wx1 wx1Var2 = tt1Var.J3;
                                        wx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        wx1 wx1Var3 = tt1Var.J3;
                                        wx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        wx1 wx1Var4 = tt1Var.J3;
                                        wx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var4.E0.invalidate();
                                        return;
                                    default:
                                        wx1 wx1Var5 = tt1Var.J3;
                                        wx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(k93.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(cn.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final tt1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                tt1 tt1Var = this.b;
                                switch (b) {
                                    case 0:
                                        wx1 wx1Var2 = tt1Var.J3;
                                        wx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        wx1 wx1Var3 = tt1Var.J3;
                                        wx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        wx1 wx1Var4 = tt1Var.J3;
                                        wx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var4.E0.invalidate();
                                        return;
                                    default:
                                        wx1 wx1Var5 = tt1Var.J3;
                                        wx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(ff2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(wx1Var.va, 0.0f);
                wx1Var.ya = ofFloat6;
                if (wx1Var.xa != null) {
                    ep0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final tt1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        tt1 tt1Var = this.b;
                        switch (b) {
                            case 0:
                                wx1 wx1Var2 = tt1Var.J3;
                                wx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var2.E0.invalidate();
                                return;
                            case 1:
                                wx1 wx1Var3 = tt1Var.J3;
                                wx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var3.E0.invalidate();
                                return;
                            case 2:
                                wx1 wx1Var4 = tt1Var.J3;
                                wx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var4.E0.invalidate();
                                return;
                            default:
                                wx1 wx1Var5 = tt1Var.J3;
                                wx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var5.E0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(ff2.V);
                ofFloat6.start();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) wx1Var).actionBar;
            if (!aVar.E() && !wx1Var.j8()) {
                L1(motionEvent);
                if (wx1Var.K9 || wx1Var.G9 || onTouchEvent) {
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
        if (this.J3.o9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        y2a x4;
        rnd rndVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.D9;
        if (view != null) {
            if ((view instanceof dg2) && (x4 = ((dg2) view).x4()) != null && (rndVar = x4.j0) != null && x4.k0 && rndVar.w && !rndVar.E) {
                if (rndVar.x) {
                    if (!rndVar.y && (rndVar.L & 3) != 1) {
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
        gy1 gy1Var = this.J3.Zc;
        if (gy1Var.b != 0) {
            int childCount = gy1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                gy1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void s1(View view, float f, float f2, boolean z) {
        lh7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            qh7 messageObject = dg2Var.getMessageObject();
            if (!messageObject.U3() && !messageObject.g3() && (currentMessagesGroup = dg2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof dg2)) {
                        dg2 dg2Var2 = (dg2) childAt;
                        if (dg2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            dg2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void setItemAnimator(eo9 eo9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(eo9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            wx1 wx1Var = this.J3;
            wx1Var.T7();
            wx1Var.V7();
        }
    }
}
