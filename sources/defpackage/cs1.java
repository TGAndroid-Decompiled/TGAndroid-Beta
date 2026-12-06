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
public final class cs1 extends yu1 {
    public final jxa A3;
    public final ao4 B3;
    public final jxa C3;
    public boolean D3;
    private Path E3;
    public boolean F3;
    public int G3;
    public final gw1 H3;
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
    public final ao4 x3;
    public final jxa y3;
    public final ao4 z3;

    public cs1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(gw1Var, context, ew1Var);
        this.H3 = gw1Var;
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
        ao4 ao4Var = new ao4(0.0f);
        this.x3 = ao4Var;
        jxa jxaVar = new jxa(ao4Var);
        jxaVar.h = 0.0f;
        jxaVar.g = 2000.0f;
        jxaVar.m = iq1.l(0.0f, 1500.0f, 1.0f);
        jxaVar.b(new yu3(this) {
            public final cs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(jxa jxaVar2, float f, float f2) {
                byte b = r2;
                cs1 cs1Var = this.b;
                switch (b) {
                    case 0:
                        cs1Var.invalidate();
                        return;
                    case 1:
                        cs1Var.invalidate();
                        return;
                    default:
                        cs1Var.invalidate();
                        return;
                }
            }
        });
        this.y3 = jxaVar;
        ao4 ao4Var2 = new ao4(0.0f);
        this.z3 = ao4Var2;
        jxa jxaVar2 = new jxa(ao4Var2);
        jxaVar2.h = 0.0f;
        jxaVar2.m = iq1.l(0.0f, 400.0f, 0.5f);
        jxaVar2.b(new yu3(this) {
            public final cs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(jxa jxaVar22, float f, float f2) {
                byte b = r2;
                cs1 cs1Var = this.b;
                switch (b) {
                    case 0:
                        cs1Var.invalidate();
                        return;
                    case 1:
                        cs1Var.invalidate();
                        return;
                    default:
                        cs1Var.invalidate();
                        return;
                }
            }
        });
        this.A3 = jxaVar2;
        ao4 ao4Var3 = new ao4(0.0f);
        this.B3 = ao4Var3;
        jxa jxaVar3 = new jxa(ao4Var3);
        jxaVar3.h = 0.0f;
        jxaVar3.m = iq1.l(0.0f, 200.0f, 1.0f);
        jxaVar3.b(new yu3(this) {
            public final cs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(jxa jxaVar22, float f, float f2) {
                byte b = r2;
                cs1 cs1Var = this.b;
                switch (b) {
                    case 0:
                        cs1Var.invalidate();
                        return;
                    case 1:
                        cs1Var.invalidate();
                        return;
                    default:
                        cs1Var.invalidate();
                        return;
                }
            }
        });
        this.C3 = jxaVar3;
        this.E3 = new Path();
        this.G3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(ul.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(ul.M(2.0f));
    }

    public final void G1(android.graphics.Canvas r31, android.graphics.RectF r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs1.G1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void H1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs1.H1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        gw1 gw1Var = this.H3;
        if (z && (velocityTracker = gw1Var.D9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = gw1Var.D9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = gw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            gw1Var.D9 = null;
        }
        gw1Var.A9 = false;
        gw1Var.C0.R = true;
        f8c f8cVar = gw1Var.n0;
        if (f8cVar != null) {
            f8cVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        f97 T6;
        k97 k97Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        gw1 gw1Var = this.H3;
        if (motionEvent != null) {
            gw1Var.R4 = true;
        }
        if (gw1Var.k8() && gw1Var.x9 == null) {
            if (motionEvent == null) {
                if (gw1Var.A9) {
                    I1(false);
                }
                gw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) gw1Var).inPreviewMode;
                    if (!z2 && !gw1Var.A7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gw1Var.z9 = z3;
                    if (!z3) {
                        gw1Var.A9 = false;
                    } else {
                        gw1Var.A9 = false;
                        gw1Var.B9 = motionEvent.getX();
                        gw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = gw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        gw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (gw1Var.z9 || gw1Var.A9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = gw1Var.D9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - gw1Var.B9;
                        float abs = Math.abs(motionEvent.getY() - gw1Var.C9);
                        if (gw1Var.z9 && !gw1Var.A9 && getScrollState() == 0 && x <= (-ul.b1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && gw1Var.C6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            gw1Var.C0.R = false;
                            gw1Var.z9 = false;
                            gw1Var.A9 = true;
                            gw1Var.B9 = motionEvent.getX();
                            f8c f8cVar = gw1Var.n0;
                            ValueAnimator valueAnimator = f8cVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                f8cVar.K = null;
                            }
                            ul.v1(gw1Var.m1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (gw1Var.A9) {
                            gw1Var.n0.setProgress((-(motionEvent.getX() - gw1Var.B9)) / gw1Var.n0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (gw1Var.A9) {
                            VelocityTracker velocityTracker3 = gw1Var.D9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            I1(z4);
                        }
                        gw1Var.z9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !gw1Var.E9 && !gw1Var.y9 && gw1Var.x9 == null) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof qd2)) {
                    if (pressedChildView instanceof km1) {
                        km1 km1Var = (km1) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (km1Var.U()) {
                            axc axcVar = km1Var.I0;
                            float f3 = (x2 - km1Var.K0) - (km1Var.j0 / 2.0f);
                            float paddingTop = (y - km1Var.L0) - km1Var.getPaddingTop();
                            zwc zwcVar = axcVar.m;
                            if (zwcVar != null && zwcVar.n && axcVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (gw1Var.x9 != null) {
                    gw1Var.Cc(0.0f);
                }
                gw1Var.x9 = pressedChildView;
                k97 p7 = gw1Var.p7();
                boolean O4 = gw1Var.O4(p7);
                int i = gw1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && gw1Var.s4 == gw1Var.getUserConfig().e())) && (((arrayList = gw1Var.p4) == null || !arrayList.contains(p7)) && ((gw1Var.Z6(p7) != 1 || (k97.B0(p7.k) != gw1Var.d7 && !p7.n5())) && ((gw1Var.h != null || p7.f1() >= 0) && (((chat2 = gw1Var.e) == null || !se2.c0(chat2) || O4) && !gw1Var.A7() && (!k97.d3(p7.k) || !p7.O3())))))) {
                    this.p3 = motionEvent.getPointerId(0);
                    gw1Var.y9 = true;
                    this.n3 = (int) motionEvent.getX();
                    this.o3 = (int) motionEvent.getY();
                    return;
                }
                gw1Var.Cc(0.0f);
                gw1Var.x9 = null;
                return;
            }
        }
        if (gw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.p3) {
            int max = Math.max(ul.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.n3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.o3);
            if (getScrollState() == 0 && gw1Var.y9 && !gw1Var.E9 && max <= (-ul.b1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                gw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                gw1Var.C0.R = false;
                gw1Var.y9 = false;
                gw1Var.E9 = true;
                this.n3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (gw1Var.E9) {
                if (Math.abs(max) >= ul.M(50.0f)) {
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
                gw1Var.Cc(f4);
                k97 p72 = gw1Var.p7();
                if (p72 != null && (p72.h4() || k97.L4(p72.k))) {
                    gw1Var.xd(false, false);
                }
                View view = gw1Var.x9;
                if (view instanceof qd2) {
                    K1((qd2) view, f4);
                }
                invalidate();
            }
        } else if (gw1Var.x9 != null) {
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
                View view2 = gw1Var.x9;
                if (view2 instanceof qd2) {
                    f2 = ((qd2) view2).T1(false);
                } else if (view2 instanceof km1) {
                    f2 = ((km1) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= ul.M(50.0f)) {
                    k97 p73 = gw1Var.p7();
                    boolean O42 = gw1Var.O4(p73);
                    xs1 xs1Var = gw1Var.d1;
                    if ((xs1Var != null && xs1Var.getVisibility() == 0 && ((!gw1Var.X0 || !O42) && !p73.X1)) || ((chat = gw1Var.e) != null && ((se2.r0(chat) && !gw1Var.j8()) || ((se2.T(gw1Var.e) && !se2.w(5, gw1Var.e) && !gw1Var.e.megagroup) || !se2.n(gw1Var.e))))) {
                        if (p73.d1() != 0 && (T6 = gw1Var.T6(p73.d1())) != null && (k97Var = T6.h) != null) {
                            p73 = k97Var;
                        }
                        gw1Var.F5 = p73;
                        Bundle j = xg4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        gw1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        xl3 xl3Var = new xl3(j);
                        xl3Var.E2 = gw1Var;
                        gw1Var.presentFragment(xl3Var);
                    } else {
                        gw1Var.ec(gw1Var.p7());
                    }
                }
            }
            View view3 = gw1Var.x9;
            if (view3 instanceof qd2) {
                f = ((qd2) view3).getSlidingOffsetX();
            } else if (view3 instanceof km1) {
                f = ((km1) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.s3 = f;
            if (f == 0.0f) {
                gw1Var.x9 = null;
            }
            this.q3 = System.currentTimeMillis();
            this.r3 = 0.0f;
            invalidate();
            gw1Var.y9 = false;
            gw1Var.E9 = false;
            gw1Var.C0.R = true;
        }
    }

    @Override
    public final boolean K0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void K1(qd2 qd2Var, float f) {
        f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != qd2Var && (childAt instanceof qd2)) {
                qd2 qd2Var2 = (qd2) childAt;
                if (qd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    qd2Var2.setSlidingOffset(f);
                    qd2Var2.invalidate();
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
        gw1 gw1Var = this.H3;
        gw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (gw1Var.ma != 0.0f) {
            int save = canvas.save();
            if (gw1Var.ta != 0.0f) {
                f = (gw1Var.A0.getMeasuredHeight() - gw1Var.ma) * gw1Var.ta;
            } else {
                f = 0.0f;
            }
            float f2 = (-gw1Var.ma) - f;
            gw1Var.Ya = f2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs1.onDraw(android.graphics.Canvas):void");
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
        l89 l89Var;
        a aVar;
        gw1 gw1Var = this.H3;
        vu1 vu1Var = gw1Var.w9;
        vu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ul.r(vu1Var.f0);
            vu1Var.z = false;
        }
        if (!this.W1 && ((l89Var = gw1Var.wa) == null || !l89Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.b8()) {
                J1(motionEvent);
                if (onInterceptTouchEvent || gw1Var.A9) {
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
        cs1 cs1Var;
        pu1 pu1Var;
        View view;
        k97 messageObject;
        int i5;
        float f;
        gw1 gw1Var = this.H3;
        if (gw1Var.Cb && gw1Var.Bb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            gw1Var.ca = true;
            gw1Var.Sc();
        }
        if (gw1Var.Cb && gw1Var.Bb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && gw1Var.D0 != null) {
            gw1Var.Cb = false;
            gw1Var.C0.G = false;
            k97 k97Var = (k97) gw1Var.G6[0].get(gw1Var.Db);
            if (k97Var != null) {
                i5 = gw1Var.M6.indexOf(k97Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = gw1Var.D0.K + i5;
                if (gw1Var.Gb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = ul.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) gw1Var.R9)) - M;
                int V6 = gw1Var.V6(k97Var, false);
                fs1 fs1Var = gw1Var.C0;
                if (V6 <= measuredHeight) {
                    fs1Var.h1(i6, 0, true);
                } else {
                    fs1Var.h1(i6, Math.max(ul.M(50.0f) + gw1Var.g7(k97Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (gw1Var.Db != 0 && (cs1Var = gw1Var.A0) != null && (pu1Var = gw1Var.D0) != null && !pu1Var.O && !cs1Var.W1) {
            int childCount = cs1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = gw1Var.A0.getChildAt(i7);
                    if ((view instanceof qd2) && (messageObject = ((qd2) view).getMessageObject()) != null && messageObject.f1() == gw1Var.Db && k97.B0(messageObject.k) == gw1Var.l6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = gw1Var.Eb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    gw1Var.Ya();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (gw1Var.A0.getPaddingTop() > 0 && !gw1Var.Cb) {
                    gw1Var.Eb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    gw1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.h3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                gw1Var.G7(false);
            }
            this.h3 = i10;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.G3 != measuredHeight2) {
            this.F3 = true;
            es1 es1Var = gw1Var.B0;
            if (es1Var != null) {
                es1Var.g();
            }
            gw1Var.q9.f();
            this.F3 = false;
            this.G3 = measuredHeight2;
        }
        gw1Var.j6 = false;
        vu1 vu1Var = gw1Var.w9;
        if (vu1Var != null && vu1Var.w()) {
            gw1Var.w9.v();
        }
        gw1Var.O7();
        gw1Var.g8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ve2 ve2Var;
        gw1 gw1Var = this.H3;
        in0 in0Var = gw1Var.zd;
        vu1 vu1Var = gw1Var.w9;
        vu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ul.r(vu1Var.f0);
            vu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            gw1Var.Ra = true;
        }
        if (gw1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, gw1Var.ma / ul.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (ve2Var = gw1Var.oa) != null && !ve2Var.S) {
                if (ve2Var.L != 1.0f) {
                    float f = gw1Var.ma;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, ul.M(8.0f) + f);
                    gw1Var.pa = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final cs1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            cs1 cs1Var = this.b;
                            switch (b) {
                                case 0:
                                    gw1 gw1Var2 = cs1Var.H3;
                                    gw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gw1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    gw1 gw1Var3 = cs1Var.H3;
                                    gw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gw1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    gw1 gw1Var4 = cs1Var.H3;
                                    gw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gw1Var4.A0.invalidate();
                                    return;
                                default:
                                    gw1 gw1Var5 = cs1Var.H3;
                                    gw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gw1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    n63 n63Var = n63.f;
                    ofFloat.setInterpolator(n63Var);
                    ofFloat.start();
                    final ve2 ve2Var2 = gw1Var.oa;
                    hp1 hp1Var = new hp1(this, (byte) 6);
                    AnimatorSet animatorSet = ve2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        ve2Var2.K.cancel();
                    }
                    ve2Var2.Z = hp1Var;
                    ve2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ve2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ve2 ve2Var3 = ve2Var2;
                            ve2Var3.getClass();
                            switch (b) {
                                case 0:
                                    ve2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ve2Var3.U.invalidate();
                                    cs1 cs1Var = ve2Var3.b0;
                                    if (cs1Var != null) {
                                        cs1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    ve2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cs1 cs1Var2 = ve2Var3.b0;
                                    if (cs1Var2 != null) {
                                        cs1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ve2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ve2 ve2Var3 = ve2Var2;
                            ve2Var3.getClass();
                            switch (b) {
                                case 0:
                                    ve2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ve2Var3.U.invalidate();
                                    cs1 cs1Var = ve2Var3.b0;
                                    if (cs1Var != null) {
                                        cs1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    ve2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cs1 cs1Var2 = ve2Var3.b0;
                                    if (cs1Var2 != null) {
                                        cs1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ve2Var2.K.addListener(new f91(ve2Var2, (byte) 24));
                    ve2Var2.K.playTogether(ofFloat2, ofFloat3);
                    ve2Var2.K.setDuration(120L);
                    ve2Var2.K.setInterpolator(n63Var);
                    ve2Var2.K.start();
                } else {
                    gw1Var.G4();
                }
            } else {
                ve2 ve2Var3 = gw1Var.oa;
                if (ve2Var3 != null && ve2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ve2 ve2Var4 = gw1Var.oa;
                    if (currentTimeMillis - ve2Var4.V < 500 && ve2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        gw1Var.pa = animatorSet2;
                        if (gw1Var.oa != null) {
                            in0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(gw1Var.ma, ul.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final cs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                cs1 cs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        gw1 gw1Var2 = cs1Var.H3;
                                        gw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        gw1 gw1Var3 = cs1Var.H3;
                                        gw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        gw1 gw1Var4 = cs1Var.H3;
                                        gw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        gw1 gw1Var5 = cs1Var.H3;
                                        gw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(n63.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(ul.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final cs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                cs1 cs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        gw1 gw1Var2 = cs1Var.H3;
                                        gw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        gw1 gw1Var3 = cs1Var.H3;
                                        gw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        gw1 gw1Var4 = cs1Var.H3;
                                        gw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        gw1 gw1Var5 = cs1Var.H3;
                                        gw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(uc2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(gw1Var.ma, 0.0f);
                gw1Var.pa = ofFloat6;
                if (gw1Var.oa != null) {
                    in0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final cs1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        cs1 cs1Var = this.b;
                        switch (b) {
                            case 0:
                                gw1 gw1Var2 = cs1Var.H3;
                                gw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var2.A0.invalidate();
                                return;
                            case 1:
                                gw1 gw1Var3 = cs1Var.H3;
                                gw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var3.A0.invalidate();
                                return;
                            case 2:
                                gw1 gw1Var4 = cs1Var.H3;
                                gw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var4.A0.invalidate();
                                return;
                            default:
                                gw1 gw1Var5 = cs1Var.H3;
                                gw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(uc2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.b8()) {
                J1(motionEvent);
                if (gw1Var.E9 || gw1Var.A9 || onTouchEvent) {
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
        f97 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            k97 messageObject = qd2Var.getMessageObject();
            if (!messageObject.J3() && !messageObject.V2() && (currentMessagesGroup = qd2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof qd2)) {
                        qd2 qd2Var2 = (qd2) childAt;
                        if (qd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            qd2Var2.setPressed(z);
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
        nt9 d4;
        k9d k9dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.H3.x9;
        if (view != null) {
            if ((view instanceof qd2) && (d4 = ((qd2) view).d4()) != null && (k9dVar = d4.g0) != null && d4.h0 && k9dVar.w && !k9dVar.E) {
                if (k9dVar.x) {
                    if (!k9dVar.y && (k9dVar.L & 3) != 1) {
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
        pw1 pw1Var = this.H3.Oc;
        if (pw1Var.b != 0) {
            int childCount = pw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                pw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(ne9 ne9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(ne9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            gw1 gw1Var = this.H3;
            gw1Var.N7();
            gw1Var.P7();
        }
    }
}
