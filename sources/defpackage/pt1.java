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
public final class pt1 extends iw1 {
    public final z8b A3;
    public final mt4 B3;
    public final z8b C3;
    public final mt4 D3;
    public final z8b E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final rx1 J3;
    public final gra j3;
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
    public final mt4 z3;

    public pt1(rx1 rx1Var, Context context, px1 px1Var) {
        super(rx1Var, context, px1Var);
        this.J3 = rx1Var;
        this.j3 = new gra(rx1Var.Na);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        Paint paint = new Paint(1);
        this.y3 = paint;
        mt4 mt4Var = new mt4(0.0f);
        this.z3 = mt4Var;
        z8b z8bVar = new z8b(mt4Var);
        z8bVar.h = 0.0f;
        z8bVar.g = 2000.0f;
        z8bVar.m = xr1.k(0.0f, 1500.0f, 1.0f);
        z8bVar.b(new gz3(this) {
            public final pt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(z8b z8bVar2, float f, float f2) {
                byte b = r2;
                pt1 pt1Var = this.b;
                switch (b) {
                    case 0:
                        pt1Var.invalidate();
                        return;
                    case 1:
                        pt1Var.invalidate();
                        return;
                    default:
                        pt1Var.invalidate();
                        return;
                }
            }
        });
        this.A3 = z8bVar;
        mt4 mt4Var2 = new mt4(0.0f);
        this.B3 = mt4Var2;
        z8b z8bVar2 = new z8b(mt4Var2);
        z8bVar2.h = 0.0f;
        z8bVar2.m = xr1.k(0.0f, 400.0f, 0.5f);
        z8bVar2.b(new gz3(this) {
            public final pt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(z8b z8bVar22, float f, float f2) {
                byte b = r2;
                pt1 pt1Var = this.b;
                switch (b) {
                    case 0:
                        pt1Var.invalidate();
                        return;
                    case 1:
                        pt1Var.invalidate();
                        return;
                    default:
                        pt1Var.invalidate();
                        return;
                }
            }
        });
        this.C3 = z8bVar2;
        mt4 mt4Var3 = new mt4(0.0f);
        this.D3 = mt4Var3;
        z8b z8bVar3 = new z8b(mt4Var3);
        z8bVar3.h = 0.0f;
        z8bVar3.m = xr1.k(0.0f, 200.0f, 1.0f);
        z8bVar3.b(new gz3(this) {
            public final pt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(z8b z8bVar22, float f, float f2) {
                byte b = r2;
                pt1 pt1Var = this.b;
                switch (b) {
                    case 0:
                        pt1Var.invalidate();
                        return;
                    case 1:
                        pt1Var.invalidate();
                        return;
                    default:
                        pt1Var.invalidate();
                        return;
                }
            }
        });
        this.E3 = z8bVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(an.M(2.0f));
    }

    public final void I1(android.graphics.Canvas r32, android.graphics.RectF r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt1.I1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void J1(android.graphics.Canvas r22, android.graphics.RectF r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt1.J1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void K1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        rx1 rx1Var = this.J3;
        if (z && (velocityTracker = rx1Var.K9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = rx1Var.K9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = rx1Var.K9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            rx1Var.K9 = null;
        }
        rx1Var.H9 = false;
        rx1Var.G0.R = true;
        n4e n4eVar = rx1Var.r0;
        if (n4eVar != null) {
            n4eVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        qh7 d7;
        vh7 vh7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        rx1 rx1Var = this.J3;
        if (motionEvent != null) {
            rx1Var.W4 = true;
        }
        if (rx1Var.v8() && rx1Var.E9 == null) {
            if (motionEvent == null) {
                if (rx1Var.H9) {
                    K1(false);
                }
                rx1Var.G9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) rx1Var).inPreviewMode;
                    if (!z2 && !rx1Var.J7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    rx1Var.G9 = z3;
                    if (!z3) {
                        rx1Var.H9 = false;
                    } else {
                        rx1Var.H9 = false;
                        rx1Var.I9 = motionEvent.getX();
                        rx1Var.J9 = motionEvent.getY();
                        VelocityTracker velocityTracker = rx1Var.K9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        rx1Var.K9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (rx1Var.G9 || rx1Var.H9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = rx1Var.K9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - rx1Var.I9;
                        float abs = Math.abs(motionEvent.getY() - rx1Var.J9);
                        if (rx1Var.G9 && !rx1Var.H9 && getScrollState() == 0 && x <= (-an.d1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && rx1Var.K6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            rx1Var.G0.R = false;
                            rx1Var.G9 = false;
                            rx1Var.H9 = true;
                            rx1Var.I9 = motionEvent.getX();
                            n4e n4eVar = rx1Var.r0;
                            ValueAnimator valueAnimator = n4eVar.N;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                n4eVar.N = null;
                            }
                            an.x1(rx1Var.q1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (rx1Var.H9) {
                            rx1Var.r0.setProgress((-(motionEvent.getX() - rx1Var.I9)) / rx1Var.r0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (rx1Var.H9) {
                            VelocityTracker velocityTracker3 = rx1Var.K9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            K1(z4);
                        }
                        rx1Var.G9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !rx1Var.L9 && !rx1Var.F9 && rx1Var.E9 == null) {
            z = ((e) rx1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof wf2)) {
                    if (pressedChildView instanceof jk2) {
                        jk2 jk2Var = (jk2) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (jk2Var.l0()) {
                            tve tveVar = jk2Var.H0;
                            float f3 = (x2 - jk2Var.C0) - (jk2Var.M / 2.0f);
                            float paddingTop = (y - jk2Var.D0) - jk2Var.getPaddingTop();
                            sve sveVar = tveVar.m;
                            if (sveVar != null && sveVar.n && tveVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (rx1Var.E9 != null) {
                    rx1Var.Qc(0.0f);
                }
                rx1Var.E9 = pressedChildView;
                vh7 a = a4g.a(pressedChildView);
                boolean V4 = rx1Var.V4(a);
                int i = rx1Var.k4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && rx1Var.w4 == rx1Var.getUserConfig().e())) && (((arrayList = rx1Var.t4) == null || !arrayList.contains(a)) && ((rx1Var.j7(a) != 1 || (vh7.E0(a.k) != rx1Var.i7 && !a.A5())) && ((rx1Var.h != null || a.i1() >= 0) && (((chat2 = rx1Var.e) == null || !yg2.c0(chat2) || V4) && !rx1Var.J7() && (!vh7.o3(a.k) || !a.Z3())))))) {
                    this.s3 = motionEvent.getPointerId(0);
                    rx1Var.F9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
                rx1Var.Qc(0.0f);
                rx1Var.E9 = null;
                return;
            }
        }
        if (rx1Var.E9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(an.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && rx1Var.F9 && !rx1Var.L9 && max <= (-an.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                rx1Var.E9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                rx1Var.G0.R = false;
                rx1Var.F9 = false;
                rx1Var.L9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (rx1Var.L9) {
                if (Math.abs(max) >= an.M(50.0f)) {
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
                rx1Var.Qc(f4);
                vh7 a2 = a4g.a(rx1Var.E9);
                if (a2 != null && (a2.s4() || vh7.X4(a2.k))) {
                    rx1Var.Od(false, false);
                }
                View view = rx1Var.E9;
                if (view instanceof wf2) {
                    M1((wf2) view, f4);
                }
                invalidate();
            }
        } else if (rx1Var.E9 != null) {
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
                View view2 = rx1Var.E9;
                if (view2 instanceof wf2) {
                    f2 = ((wf2) view2).Y1(false);
                } else if (view2 instanceof jk2) {
                    f2 = ((jk2) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= an.M(50.0f)) {
                    vh7 a3 = a4g.a(rx1Var.E9);
                    boolean V42 = rx1Var.V4(a3);
                    iu1 iu1Var = rx1Var.h1;
                    if ((iu1Var != null && iu1Var.getVisibility() == 0 && ((!rx1Var.b1 || !V42) && !a3.Y1)) || ((chat = rx1Var.e) != null && ((yg2.r0(chat) && !rx1Var.u8()) || ((yg2.T(rx1Var.e) && !yg2.w(5, rx1Var.e) && !rx1Var.e.megagroup) || !yg2.n(rx1Var.e))))) {
                        if (a3.g1() != 0 && (d7 = rx1Var.d7(a3.g1())) != null && (vh7Var = d7.h) != null) {
                            a3 = vh7Var;
                        }
                        rx1Var.K5 = a3;
                        Bundle k = kl4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        rx1Var.hb(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        zp3 zp3Var = new zp3(k);
                        zp3Var.H2 = rx1Var;
                        rx1Var.presentFragment(zp3Var);
                    } else {
                        rx1Var.sc(a4g.a(rx1Var.E9));
                    }
                }
            }
            View view3 = rx1Var.E9;
            if (view3 instanceof wf2) {
                f = ((wf2) view3).getSlidingOffsetX();
            } else if (view3 instanceof jk2) {
                f = ((jk2) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.v3 = f;
            if (f == 0.0f) {
                rx1Var.E9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            rx1Var.F9 = false;
            rx1Var.L9 = false;
            rx1Var.G0.R = true;
        }
    }

    @Override
    public final boolean M0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void M1(wf2 wf2Var, float f) {
        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != wf2Var && (childAt instanceof wf2)) {
                wf2 wf2Var2 = (wf2) childAt;
                if (wf2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    wf2Var2.setSlidingOffset(f);
                    wf2Var2.invalidate();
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
        rx1 rx1Var = this.J3;
        rx1Var.R8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (rx1Var.wa != 0.0f) {
            int save = canvas.save();
            if (rx1Var.Da != 0.0f) {
                f = (rx1Var.E0.getMeasuredHeight() - rx1Var.wa) * rx1Var.Da;
            } else {
                f = 0.0f;
            }
            float f2 = (-rx1Var.wa) - f;
            rx1Var.ib = f2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt1.onDraw(android.graphics.Canvas):void");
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
        yi9 yi9Var;
        a aVar;
        rx1 rx1Var = this.J3;
        fw1 fw1Var = rx1Var.D9;
        fw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            an.r(fw1Var.f0);
            fw1Var.z = false;
        }
        if (!this.Z1 && ((yi9Var = rx1Var.Ga) == null || !yi9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) rx1Var).actionBar;
            if (!aVar.D() && !rx1Var.m8()) {
                L1(motionEvent);
                if (onInterceptTouchEvent || rx1Var.H9) {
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
        pt1 pt1Var;
        zv1 zv1Var;
        int i5;
        float f;
        rx1 rx1Var = this.J3;
        if (rx1Var.Mb && rx1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            rx1Var.ma = true;
            rx1Var.hd();
        }
        if (rx1Var.Mb && rx1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && rx1Var.H0 != null) {
            rx1Var.Mb = false;
            rx1Var.G0.G = false;
            vh7 vh7Var = (vh7) rx1Var.L6[0].get(rx1Var.Nb);
            if (vh7Var != null) {
                i5 = rx1Var.R6.indexOf(vh7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = rx1Var.H0.N + i5;
                if (rx1Var.Qb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = an.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) rx1Var.Y9)) - M;
                int f7 = rx1Var.f7(vh7Var, false);
                st1 st1Var = rx1Var.G0;
                if (f7 <= measuredHeight) {
                    st1Var.h1(i6, 0, true);
                } else {
                    st1Var.h1(i6, Math.max(an.M(50.0f) + rx1Var.q7(vh7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (rx1Var.Nb != 0 && (pt1Var = rx1Var.E0) != null && (zv1Var = rx1Var.H0) != null && !zv1Var.R && !pt1Var.Z1) {
            wf2 V6 = rx1Var.V6();
            int i7 = rx1Var.Ob;
            if (V6 == null) {
                if (i7 != Integer.MIN_VALUE) {
                    rx1Var.jb();
                }
            } else if (i7 == Integer.MIN_VALUE) {
                if (rx1Var.E0.getPaddingTop() > 0 && !rx1Var.Mb) {
                    rx1Var.Ob = V6.getTop();
                }
            } else {
                int top = V6.getTop() - i7;
                if (top != 0) {
                    rx1Var.E0.scrollBy(0, top);
                }
            }
        }
        int i8 = this.k3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                rx1Var.P7(false);
            }
            this.k3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            rt1 rt1Var = rx1Var.F0;
            if (rt1Var != null) {
                rt1Var.g();
            }
            rx1Var.x9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        rx1Var.o6 = false;
        fw1 fw1Var = rx1Var.D9;
        if (fw1Var != null && fw1Var.w()) {
            rx1Var.D9.v();
        }
        rx1Var.X7();
        rx1Var.r8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        eh2 eh2Var;
        rx1 rx1Var = this.J3;
        bp0 bp0Var = rx1Var.Ld;
        fw1 fw1Var = rx1Var.D9;
        fw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            an.r(fw1Var.f0);
            fw1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            rx1Var.bb = true;
        }
        if (rx1Var.wa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, rx1Var.wa / an.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (eh2Var = rx1Var.ya) != null && !eh2Var.V) {
                if (eh2Var.O != 1.0f) {
                    float f = rx1Var.wa;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, an.M(8.0f) + f);
                    rx1Var.za = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final pt1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            pt1 pt1Var = this.b;
                            switch (b) {
                                case 0:
                                    rx1 rx1Var2 = pt1Var.J3;
                                    rx1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    rx1Var2.E0.invalidate();
                                    return;
                                case 1:
                                    rx1 rx1Var3 = pt1Var.J3;
                                    rx1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    rx1Var3.E0.invalidate();
                                    return;
                                case 2:
                                    rx1 rx1Var4 = pt1Var.J3;
                                    rx1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    rx1Var4.E0.invalidate();
                                    return;
                                default:
                                    rx1 rx1Var5 = pt1Var.J3;
                                    rx1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    rx1Var5.E0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    d93 d93Var = d93.f;
                    ofFloat.setInterpolator(d93Var);
                    ofFloat.start();
                    final eh2 eh2Var2 = rx1Var.ya;
                    tq1 tq1Var = new tq1(this, (byte) 7);
                    AnimatorSet animatorSet = eh2Var2.N;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        eh2Var2.N.cancel();
                    }
                    eh2Var2.c0 = tq1Var;
                    eh2Var2.N = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(eh2Var2.O, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            eh2 eh2Var3 = eh2Var2;
                            eh2Var3.getClass();
                            switch (b) {
                                case 0:
                                    eh2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    eh2Var3.X.invalidate();
                                    pt1 pt1Var = eh2Var3.e0;
                                    if (pt1Var != null) {
                                        pt1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    eh2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    pt1 pt1Var2 = eh2Var3.e0;
                                    if (pt1Var2 != null) {
                                        pt1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(eh2Var2.P, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            eh2 eh2Var3 = eh2Var2;
                            eh2Var3.getClass();
                            switch (b) {
                                case 0:
                                    eh2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    eh2Var3.X.invalidate();
                                    pt1 pt1Var = eh2Var3.e0;
                                    if (pt1Var != null) {
                                        pt1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    eh2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    pt1 pt1Var2 = eh2Var3.e0;
                                    if (pt1Var2 != null) {
                                        pt1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    eh2Var2.N.addListener(new k01(eh2Var2, (byte) 27));
                    eh2Var2.N.playTogether(ofFloat2, ofFloat3);
                    eh2Var2.N.setDuration(120L);
                    eh2Var2.N.setInterpolator(d93Var);
                    eh2Var2.N.start();
                } else {
                    rx1Var.M4();
                }
            } else {
                eh2 eh2Var3 = rx1Var.ya;
                if (eh2Var3 != null && eh2Var3.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    eh2 eh2Var4 = rx1Var.ya;
                    if (currentTimeMillis - eh2Var4.Y < 500 && eh2Var4.Q) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        rx1Var.za = animatorSet2;
                        if (rx1Var.ya != null) {
                            bp0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(rx1Var.wa, an.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final pt1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                pt1 pt1Var = this.b;
                                switch (b) {
                                    case 0:
                                        rx1 rx1Var2 = pt1Var.J3;
                                        rx1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        rx1 rx1Var3 = pt1Var.J3;
                                        rx1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        rx1 rx1Var4 = pt1Var.J3;
                                        rx1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var4.E0.invalidate();
                                        return;
                                    default:
                                        rx1 rx1Var5 = pt1Var.J3;
                                        rx1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(d93.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(an.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final pt1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                pt1 pt1Var = this.b;
                                switch (b) {
                                    case 0:
                                        rx1 rx1Var2 = pt1Var.J3;
                                        rx1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        rx1 rx1Var3 = pt1Var.J3;
                                        rx1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        rx1 rx1Var4 = pt1Var.J3;
                                        rx1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var4.E0.invalidate();
                                        return;
                                    default:
                                        rx1 rx1Var5 = pt1Var.J3;
                                        rx1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(ye2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(rx1Var.wa, 0.0f);
                rx1Var.za = ofFloat6;
                if (rx1Var.ya != null) {
                    bp0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final pt1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        pt1 pt1Var = this.b;
                        switch (b) {
                            case 0:
                                rx1 rx1Var2 = pt1Var.J3;
                                rx1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var2.E0.invalidate();
                                return;
                            case 1:
                                rx1 rx1Var3 = pt1Var.J3;
                                rx1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var3.E0.invalidate();
                                return;
                            case 2:
                                rx1 rx1Var4 = pt1Var.J3;
                                rx1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var4.E0.invalidate();
                                return;
                            default:
                                rx1 rx1Var5 = pt1Var.J3;
                                rx1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var5.E0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(ye2.V);
                ofFloat6.start();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) rx1Var).actionBar;
            if (!aVar.D() && !rx1Var.m8()) {
                L1(motionEvent);
                if (rx1Var.L9 || rx1Var.H9 || onTouchEvent) {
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
        s3a y4;
        g8f g8fVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.E9;
        if (view != null) {
            if ((view instanceof wf2) && (y4 = ((wf2) view).y4()) != null && (g8fVar = y4.j0) != null && y4.k0 && g8fVar.w && !g8fVar.E) {
                if (g8fVar.x) {
                    if (!g8fVar.y && (g8fVar.L & 3) != 1) {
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
        by1 by1Var = this.J3.ad;
        if (by1Var.b != 0) {
            int childCount = by1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                by1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void s1(View view, float f, float f2, boolean z) {
        qh7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            vh7 messageObject = wf2Var.getMessageObject();
            if (!messageObject.U3() && !messageObject.g3() && (currentMessagesGroup = wf2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof wf2)) {
                        wf2 wf2Var2 = (wf2) childAt;
                        if (wf2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            wf2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void setItemAnimator(yo9 yo9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(yo9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            rx1 rx1Var = this.J3;
            rx1Var.W7();
            rx1Var.Y7();
        }
    }
}
