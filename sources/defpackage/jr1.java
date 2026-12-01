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
public final class jr1 extends gu1 {
    public final wm4 A3;
    public final tua B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final ov1 G3;
    public int g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public int m3;
    public int n3;
    public int o3;
    public long p3;
    public float q3;
    public float r3;
    public boolean s3;
    public final float t3;
    public final Paint u3;
    public final Paint v3;
    public final wm4 w3;
    public final tua x3;
    public final wm4 y3;
    public final tua z3;

    public jr1(ov1 ov1Var, Context context, mv1 mv1Var) {
        super(ov1Var, context, mv1Var);
        this.G3 = ov1Var;
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList(10);
        this.t3 = 2000.0f;
        Paint paint = new Paint(1);
        this.u3 = paint;
        Paint paint2 = new Paint(1);
        this.v3 = paint2;
        wm4 wm4Var = new wm4(0.0f);
        this.w3 = wm4Var;
        tua tuaVar = new tua(wm4Var);
        tuaVar.h = 0.0f;
        tuaVar.g = 2000.0f;
        tuaVar.m = pp1.j(0.0f, 1500.0f, 1.0f);
        tuaVar.b(new zt3(this) {
            public final jr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(tua tuaVar2, float f, float f2) {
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
        this.x3 = tuaVar;
        wm4 wm4Var2 = new wm4(0.0f);
        this.y3 = wm4Var2;
        tua tuaVar2 = new tua(wm4Var2);
        tuaVar2.h = 0.0f;
        tuaVar2.m = pp1.j(0.0f, 400.0f, 0.5f);
        tuaVar2.b(new zt3(this) {
            public final jr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(tua tuaVar22, float f, float f2) {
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
        this.z3 = tuaVar2;
        wm4 wm4Var3 = new wm4(0.0f);
        this.A3 = wm4Var3;
        tua tuaVar3 = new tua(wm4Var3);
        tuaVar3.h = 0.0f;
        tuaVar3.m = pp1.j(0.0f, 200.0f, 1.0f);
        tuaVar3.b(new zt3(this) {
            public final jr1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(tua tuaVar22, float f, float f2) {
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
        this.B3 = tuaVar3;
        this.D3 = new Path();
        this.F3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(gl.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(gl.M(2.0f));
    }

    public final void F1(android.graphics.Canvas r31, android.graphics.RectF r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.F1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void G1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.G1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void H1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        ov1 ov1Var = this.G3;
        if (z && (velocityTracker = ov1Var.D9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = ov1Var.D9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = ov1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            ov1Var.D9 = null;
        }
        ov1Var.A9 = false;
        ov1Var.C0.R = true;
        q5c q5cVar = ov1Var.n0;
        if (q5cVar != null) {
            q5cVar.settle(f);
        }
    }

    public final void I1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        v77 S6;
        a87 a87Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        ov1 ov1Var = this.G3;
        if (motionEvent != null) {
            ov1Var.R4 = true;
        }
        if (ov1Var.j8() && ov1Var.x9 == null) {
            if (motionEvent == null) {
                if (ov1Var.A9) {
                    H1(false);
                }
                ov1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) ov1Var).inPreviewMode;
                    if (!z2 && !ov1Var.z7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ov1Var.z9 = z3;
                    if (!z3) {
                        ov1Var.A9 = false;
                    } else {
                        ov1Var.A9 = false;
                        ov1Var.B9 = motionEvent.getX();
                        ov1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = ov1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        ov1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (ov1Var.z9 || ov1Var.A9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = ov1Var.D9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - ov1Var.B9;
                        float abs = Math.abs(motionEvent.getY() - ov1Var.C9);
                        if (ov1Var.z9 && !ov1Var.A9 && getScrollState() == 0 && x <= (-gl.a1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && ov1Var.B6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            ov1Var.C0.R = false;
                            ov1Var.z9 = false;
                            ov1Var.A9 = true;
                            ov1Var.B9 = motionEvent.getX();
                            q5c q5cVar = ov1Var.n0;
                            ValueAnimator valueAnimator = q5cVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                q5cVar.K = null;
                            }
                            gl.u1(ov1Var.m1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (ov1Var.A9) {
                            ov1Var.n0.setProgress((-(motionEvent.getX() - ov1Var.B9)) / ov1Var.n0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (ov1Var.A9) {
                            VelocityTracker velocityTracker3 = ov1Var.D9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            H1(z4);
                        }
                        ov1Var.z9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !ov1Var.E9 && !ov1Var.y9 && ov1Var.x9 == null) {
            z = ((e) ov1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof yc2)) {
                    if (pressedChildView instanceof rl1) {
                        rl1 rl1Var = (rl1) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (rl1Var.T()) {
                            guc gucVar = rl1Var.J0;
                            float f3 = (x2 - rl1Var.L0) - (rl1Var.k0 / 2.0f);
                            float paddingTop = (y - rl1Var.M0) - rl1Var.getPaddingTop();
                            fuc fucVar = gucVar.m;
                            if (fucVar != null && fucVar.n && gucVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (ov1Var.x9 != null) {
                    ov1Var.zc(0.0f);
                }
                ov1Var.x9 = pressedChildView;
                a87 o7 = ov1Var.o7();
                boolean N4 = ov1Var.N4(o7);
                int i = ov1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && ov1Var.s4 == ov1Var.getUserConfig().e())) && (((arrayList = ov1Var.p4) == null || !arrayList.contains(o7)) && ((ov1Var.Y6(o7) != 1 || (a87.B0(o7.k) != ov1Var.d7 && !o7.l5())) && ((ov1Var.h != null || o7.e1() >= 0) && (((chat2 = ov1Var.e) == null || !ae2.c0(chat2) || N4) && !ov1Var.z7() && (!a87.c3(o7.k) || !o7.N3())))))) {
                    this.o3 = motionEvent.getPointerId(0);
                    ov1Var.y9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
                ov1Var.zc(0.0f);
                ov1Var.x9 = null;
                return;
            }
        }
        if (ov1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(gl.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && ov1Var.y9 && !ov1Var.E9 && max <= (-gl.a1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                ov1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                ov1Var.C0.R = false;
                ov1Var.y9 = false;
                ov1Var.E9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (ov1Var.E9) {
                if (Math.abs(max) >= gl.M(50.0f)) {
                    if (!this.s3) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.s3 = true;
                    }
                } else {
                    this.s3 = false;
                }
                float f4 = max;
                ov1Var.zc(f4);
                a87 o72 = ov1Var.o7();
                if (o72 != null && (o72.g4() || a87.K4(o72.k))) {
                    ov1Var.td(false, false);
                }
                View view = ov1Var.x9;
                if (view instanceof yc2) {
                    J1((yc2) view, f4);
                }
                invalidate();
            }
        } else if (ov1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) == this.o3) {
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = ov1Var.x9;
                if (view2 instanceof yc2) {
                    f2 = ((yc2) view2).U1(false);
                } else if (view2 instanceof rl1) {
                    f2 = ((rl1) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= gl.M(50.0f)) {
                    a87 o73 = ov1Var.o7();
                    boolean N42 = ov1Var.N4(o73);
                    es1 es1Var = ov1Var.d1;
                    if ((es1Var != null && es1Var.getVisibility() == 0 && ((!ov1Var.X0 || !N42) && !o73.X1)) || ((chat = ov1Var.e) != null && ((ae2.r0(chat) && !ov1Var.i8()) || ((ae2.T(ov1Var.e) && !ae2.w(5, ov1Var.e) && !ov1Var.e.megagroup) || !ae2.n(ov1Var.e))))) {
                        if (o73.c1() != 0 && (S6 = ov1Var.S6(o73.c1())) != null && (a87Var = S6.h) != null) {
                            o73 = a87Var;
                        }
                        ov1Var.F5 = o73;
                        Bundle j = of4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        ov1Var.Va(j, o73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        yk3 yk3Var = new yk3(j);
                        yk3Var.E2 = ov1Var;
                        ov1Var.presentFragment(yk3Var);
                    } else {
                        ov1Var.bc(ov1Var.o7());
                    }
                }
            }
            View view3 = ov1Var.x9;
            if (view3 instanceof yc2) {
                f = ((yc2) view3).getSlidingOffsetX();
            } else if (view3 instanceof rl1) {
                f = ((rl1) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.r3 = f;
            if (f == 0.0f) {
                ov1Var.x9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            ov1Var.y9 = false;
            ov1Var.E9 = false;
            ov1Var.C0.R = true;
        }
    }

    @Override
    public final boolean J0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void J1(yc2 yc2Var, float f) {
        v77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != yc2Var && (childAt instanceof yc2)) {
                yc2 yc2Var2 = (yc2) childAt;
                if (yc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    yc2Var2.setSlidingOffset(f);
                    yc2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.G3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ov1 ov1Var = this.G3;
        ov1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (ov1Var.ma != 0.0f) {
            int save = canvas.save();
            if (ov1Var.ta != 0.0f) {
                f = (ov1Var.A0.getMeasuredHeight() - ov1Var.ma) * ov1Var.ta;
            } else {
                f = 0.0f;
            }
            float f2 = (-ov1Var.ma) - f;
            ov1Var.Ya = f2;
            canvas.translate(0.0f, f2);
            F1(canvas, null);
            super.dispatchDraw(canvas);
            G1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            F1(canvas, null);
            super.dispatchDraw(canvas);
            G1(canvas, null);
        }
        canvas.restore();
    }

    @Override
    public final void draw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.G3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        z59 z59Var;
        a aVar;
        ov1 ov1Var = this.G3;
        du1 du1Var = ov1Var.w9;
        du1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(du1Var.f0);
            du1Var.z = false;
        }
        if (!this.W1 && ((z59Var = ov1Var.wa) == null || !z59Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) ov1Var).actionBar;
            if (!aVar.C() && !ov1Var.a8()) {
                I1(motionEvent);
                if (onInterceptTouchEvent || ov1Var.A9) {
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
        xt1 xt1Var;
        View view;
        a87 messageObject;
        int i5;
        float f;
        ov1 ov1Var = this.G3;
        if (ov1Var.xb && ov1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            ov1Var.ca = true;
            ov1Var.Pc();
        }
        if (ov1Var.xb && ov1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && ov1Var.D0 != null) {
            ov1Var.xb = false;
            ov1Var.C0.G = false;
            a87 a87Var = (a87) ov1Var.G6[0].get(ov1Var.yb);
            if (a87Var != null) {
                i5 = ov1Var.M6.indexOf(a87Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                mr1 mr1Var = ov1Var.C0;
                int i6 = ov1Var.D0.K + i5;
                int M = gl.M(50.0f) + ov1Var.f7(a87Var);
                if (ov1Var.Bb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                mr1Var.h1(i6, Math.max(M, gl.M(f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (ov1Var.yb != 0 && (jr1Var = ov1Var.A0) != null && (xt1Var = ov1Var.D0) != null && !xt1Var.O && !jr1Var.W1) {
            int childCount = jr1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = ov1Var.A0.getChildAt(i7);
                    if ((view instanceof yc2) && (messageObject = ((yc2) view).getMessageObject()) != null && messageObject.e1() == ov1Var.yb && a87.B0(messageObject.k) == ov1Var.l6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = ov1Var.zb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    ov1Var.Xa();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (ov1Var.A0.getPaddingTop() > 0 && !ov1Var.xb) {
                    ov1Var.zb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    ov1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.g3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                ov1Var.F7(false);
            }
            this.g3 = i10;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            lr1 lr1Var = ov1Var.B0;
            if (lr1Var != null) {
                lr1Var.g();
            }
            ov1Var.q9.f();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        ov1Var.j6 = false;
        du1 du1Var = ov1Var.w9;
        if (du1Var != null && du1Var.w()) {
            ov1Var.w9.v();
        }
        ov1Var.N7();
        ov1Var.f8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        de2 de2Var;
        ov1 ov1Var = this.G3;
        qm0 qm0Var = ov1Var.ud;
        du1 du1Var = ov1Var.w9;
        du1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(du1Var.f0);
            du1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            ov1Var.Ra = true;
        }
        if (ov1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, ov1Var.ma / gl.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (de2Var = ov1Var.oa) != null && !de2Var.S) {
                if (de2Var.L != 1.0f) {
                    float f = ov1Var.ma;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, gl.M(8.0f) + f);
                    ov1Var.pa = ofFloat;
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
                                    ov1 ov1Var2 = jr1Var.G3;
                                    ov1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ov1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    ov1 ov1Var3 = jr1Var.G3;
                                    ov1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ov1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    ov1 ov1Var4 = jr1Var.G3;
                                    ov1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ov1Var4.A0.invalidate();
                                    return;
                                default:
                                    ov1 ov1Var5 = jr1Var.G3;
                                    ov1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ov1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    q53 q53Var = q53.f;
                    ofFloat.setInterpolator(q53Var);
                    ofFloat.start();
                    final de2 de2Var2 = ov1Var.oa;
                    no1 no1Var = new no1(this, (byte) 6);
                    AnimatorSet animatorSet = de2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        de2Var2.K.cancel();
                    }
                    de2Var2.Z = no1Var;
                    de2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(de2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            de2 de2Var3 = de2Var2;
                            de2Var3.getClass();
                            switch (b) {
                                case 0:
                                    de2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    de2Var3.U.invalidate();
                                    jr1 jr1Var = de2Var3.b0;
                                    if (jr1Var != null) {
                                        jr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    de2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    jr1 jr1Var2 = de2Var3.b0;
                                    if (jr1Var2 != null) {
                                        jr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(de2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            de2 de2Var3 = de2Var2;
                            de2Var3.getClass();
                            switch (b) {
                                case 0:
                                    de2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    de2Var3.U.invalidate();
                                    jr1 jr1Var = de2Var3.b0;
                                    if (jr1Var != null) {
                                        jr1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    de2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    jr1 jr1Var2 = de2Var3.b0;
                                    if (jr1Var2 != null) {
                                        jr1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    de2Var2.K.addListener(new n81(de2Var2, (byte) 24));
                    de2Var2.K.playTogether(ofFloat2, ofFloat3);
                    de2Var2.K.setDuration(120L);
                    de2Var2.K.setInterpolator(q53Var);
                    de2Var2.K.start();
                } else {
                    ov1Var.F4();
                }
            } else {
                de2 de2Var3 = ov1Var.oa;
                if (de2Var3 != null && de2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    de2 de2Var4 = ov1Var.oa;
                    if (currentTimeMillis - de2Var4.V < 500 && de2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ov1Var.pa = animatorSet2;
                        if (ov1Var.oa != null) {
                            qm0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(ov1Var.ma, gl.M(111.0f));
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
                                        ov1 ov1Var2 = jr1Var.G3;
                                        ov1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        ov1 ov1Var3 = jr1Var.G3;
                                        ov1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        ov1 ov1Var4 = jr1Var.G3;
                                        ov1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var4.A0.invalidate();
                                        return;
                                    default:
                                        ov1 ov1Var5 = jr1Var.G3;
                                        ov1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(q53.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(gl.M(111.0f), 0.0f);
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
                                        ov1 ov1Var2 = jr1Var.G3;
                                        ov1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        ov1 ov1Var3 = jr1Var.G3;
                                        ov1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        ov1 ov1Var4 = jr1Var.G3;
                                        ov1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var4.A0.invalidate();
                                        return;
                                    default:
                                        ov1 ov1Var5 = jr1Var.G3;
                                        ov1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(cc2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(ov1Var.ma, 0.0f);
                ov1Var.pa = ofFloat6;
                if (ov1Var.oa != null) {
                    qm0Var.a(false, true);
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
                                ov1 ov1Var2 = jr1Var.G3;
                                ov1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var2.A0.invalidate();
                                return;
                            case 1:
                                ov1 ov1Var3 = jr1Var.G3;
                                ov1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var3.A0.invalidate();
                                return;
                            case 2:
                                ov1 ov1Var4 = jr1Var.G3;
                                ov1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var4.A0.invalidate();
                                return;
                            default:
                                ov1 ov1Var5 = jr1Var.G3;
                                ov1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(cc2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) ov1Var).actionBar;
            if (!aVar.C() && !ov1Var.a8()) {
                I1(motionEvent);
                if (ov1Var.E9 || ov1Var.A9 || onTouchEvent) {
                    return true;
                }
            } else {
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final void q1(View view, float f, float f2, boolean z) {
        v77 currentMessagesGroup;
        super.q1(view, f, f2, z);
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            a87 messageObject = yc2Var.getMessageObject();
            if (!messageObject.I3() && !messageObject.U2() && (currentMessagesGroup = yc2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof yc2)) {
                        yc2 yc2Var2 = (yc2) childAt;
                        if (yc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            yc2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.G3.i9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        gr9 f4;
        o6d o6dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.x9;
        if (view != null) {
            if ((view instanceof yc2) && (f4 = ((yc2) view).f4()) != null && (o6dVar = f4.g0) != null && f4.h0 && o6dVar.w && !o6dVar.E) {
                if (o6dVar.x) {
                    if (!o6dVar.y && (o6dVar.L & 3) != 1) {
                        return;
                    }
                } else {
                    return;
                }
            }
            I1(null);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        xv1 xv1Var = this.G3.Jc;
        if (xv1Var.b != 0) {
            int childCount = xv1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                xv1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(gc9 gc9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(gc9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            ov1 ov1Var = this.G3;
            ov1Var.M7();
            ov1Var.O7();
        }
    }
}
