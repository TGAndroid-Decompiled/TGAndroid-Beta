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
public final class es1 extends yu1 {
    public final nza A3;
    public final vo4 B3;
    public final nza C3;
    public boolean D3;
    private Path E3;
    public boolean F3;
    public int G3;
    public final gw1 H3;
    public final yha h3;
    public int i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public int o3;
    public int p3;
    public int q3;
    public long r3;
    public float s3;
    public float t3;
    public boolean u3;
    public final float v3;
    public final Paint w3;
    public final vo4 x3;
    public final nza y3;
    public final vo4 z3;

    public es1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(gw1Var, context, ew1Var);
        this.H3 = gw1Var;
        this.h3 = new yha(gw1Var.Ga);
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList(10);
        this.v3 = 2000.0f;
        Paint paint = new Paint(1);
        this.w3 = paint;
        vo4 vo4Var = new vo4(0.0f);
        this.x3 = vo4Var;
        nza nzaVar = new nza(vo4Var);
        nzaVar.h = 0.0f;
        nzaVar.g = 2000.0f;
        nzaVar.m = ds1.n(0.0f, 1500.0f, 1.0f);
        nzaVar.b(new rv3(this) {
            public final es1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nza nzaVar2, float f, float f2) {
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
        this.y3 = nzaVar;
        vo4 vo4Var2 = new vo4(0.0f);
        this.z3 = vo4Var2;
        nza nzaVar2 = new nza(vo4Var2);
        nzaVar2.h = 0.0f;
        nzaVar2.m = ds1.n(0.0f, 400.0f, 0.5f);
        nzaVar2.b(new rv3(this) {
            public final es1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nza nzaVar22, float f, float f2) {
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
        this.A3 = nzaVar2;
        vo4 vo4Var3 = new vo4(0.0f);
        this.B3 = vo4Var3;
        nza nzaVar3 = new nza(vo4Var3);
        nzaVar3.h = 0.0f;
        nzaVar3.m = ds1.n(0.0f, 200.0f, 1.0f);
        nzaVar3.b(new rv3(this) {
            public final es1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nza nzaVar22, float f, float f2) {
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
        this.C3 = nzaVar3;
        this.E3 = new Path();
        this.G3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(bm.M(2.0f));
    }

    public final void G1(android.graphics.Canvas r32, android.graphics.RectF r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.G1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void H1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.H1(android.graphics.Canvas, android.graphics.RectF):void");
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
        uac uacVar = gw1Var.n0;
        if (uacVar != null) {
            uacVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        wa7 S6;
        bb7 bb7Var;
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
        if (gw1Var.h8() && gw1Var.x9 == null) {
            if (motionEvent == null) {
                if (gw1Var.A9) {
                    I1(false);
                }
                gw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) gw1Var).inPreviewMode;
                    if (!z2 && !gw1Var.x7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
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
                        if (gw1Var.z9 && !gw1Var.A9 && getScrollState() == 0 && x <= (-bm.c1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && gw1Var.B6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            gw1Var.C0.R = false;
                            gw1Var.z9 = false;
                            gw1Var.A9 = true;
                            gw1Var.B9 = motionEvent.getX();
                            uac uacVar = gw1Var.n0;
                            ValueAnimator valueAnimator = uacVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                uacVar.K = null;
                            }
                            bm.w1(gw1Var.m1);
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
                if (!(pressedChildView instanceof yd2)) {
                    if (pressedChildView instanceof li2) {
                        li2 li2Var = (li2) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (li2Var.l0()) {
                            ozc ozcVar = li2Var.E0;
                            float f3 = (x2 - li2Var.z0) - (li2Var.J / 2.0f);
                            float paddingTop = (y - li2Var.A0) - li2Var.getPaddingTop();
                            nzc nzcVar = ozcVar.m;
                            if (nzcVar != null && nzcVar.n && ozcVar.w.contains((int) f3, (int) paddingTop)) {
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
                    gw1Var.Ac(0.0f);
                }
                gw1Var.x9 = pressedChildView;
                bb7 a = d7e.a(pressedChildView);
                boolean N4 = gw1Var.N4(a);
                int i = gw1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && gw1Var.s4 == gw1Var.getUserConfig().e())) && (((arrayList = gw1Var.p4) == null || !arrayList.contains(a)) && ((gw1Var.Y6(a) != 1 || (bb7.B0(a.k) != gw1Var.d7 && !a.q5())) && ((gw1Var.h != null || a.f1() >= 0) && (((chat2 = gw1Var.e) == null || !bf2.c0(chat2) || N4) && !gw1Var.x7() && (!bb7.e3(a.k) || !a.P3())))))) {
                    this.q3 = motionEvent.getPointerId(0);
                    gw1Var.y9 = true;
                    this.o3 = (int) motionEvent.getX();
                    this.p3 = (int) motionEvent.getY();
                    return;
                }
                gw1Var.Ac(0.0f);
                gw1Var.x9 = null;
                return;
            }
        }
        if (gw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.q3) {
            int max = Math.max(bm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.o3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.p3);
            if (getScrollState() == 0 && gw1Var.y9 && !gw1Var.E9 && max <= (-bm.c1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                gw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                gw1Var.C0.R = false;
                gw1Var.y9 = false;
                gw1Var.E9 = true;
                this.o3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (gw1Var.E9) {
                if (Math.abs(max) >= bm.M(50.0f)) {
                    if (!this.u3) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        this.u3 = true;
                    }
                } else {
                    this.u3 = false;
                }
                float f4 = max;
                gw1Var.Ac(f4);
                bb7 a2 = d7e.a(gw1Var.x9);
                if (a2 != null && (a2.i4() || bb7.N4(a2.k))) {
                    gw1Var.wd(false, false);
                }
                View view = gw1Var.x9;
                if (view instanceof yd2) {
                    K1((yd2) view, f4);
                }
                invalidate();
            }
        } else if (gw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) == this.q3) {
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = gw1Var.x9;
                if (view2 instanceof yd2) {
                    f2 = ((yd2) view2).T1(false);
                } else if (view2 instanceof li2) {
                    f2 = ((li2) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= bm.M(50.0f)) {
                    bb7 a3 = d7e.a(gw1Var.x9);
                    boolean N42 = gw1Var.N4(a3);
                    at1 at1Var = gw1Var.d1;
                    if ((at1Var != null && at1Var.getVisibility() == 0 && ((!gw1Var.X0 || !N42) && !a3.X1)) || ((chat = gw1Var.e) != null && ((bf2.r0(chat) && !gw1Var.g8()) || ((bf2.T(gw1Var.e) && !bf2.w(5, gw1Var.e) && !gw1Var.e.megagroup) || !bf2.n(gw1Var.e))))) {
                        if (a3.d1() != 0 && (S6 = gw1Var.S6(a3.d1())) != null && (bb7Var = S6.h) != null) {
                            a3 = bb7Var;
                        }
                        gw1Var.F5 = a3;
                        Bundle j = jo4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        gw1Var.Ta(j, a3);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        om3 om3Var = new om3(j);
                        om3Var.E2 = gw1Var;
                        gw1Var.presentFragment(om3Var);
                    } else {
                        gw1Var.cc(d7e.a(gw1Var.x9));
                    }
                }
            }
            View view3 = gw1Var.x9;
            if (view3 instanceof yd2) {
                f = ((yd2) view3).getSlidingOffsetX();
            } else if (view3 instanceof li2) {
                f = ((li2) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.t3 = f;
            if (f == 0.0f) {
                gw1Var.x9 = null;
            }
            this.r3 = System.currentTimeMillis();
            this.s3 = 0.0f;
            invalidate();
            gw1Var.y9 = false;
            gw1Var.E9 = false;
            gw1Var.C0.R = true;
        }
    }

    public final void K1(yd2 yd2Var, float f) {
        wa7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != yd2Var && (childAt instanceof yd2)) {
                yd2 yd2Var2 = (yd2) childAt;
                if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    yd2Var2.setSlidingOffset(f);
                    yd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final boolean L0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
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
        if (gw1Var.pa != 0.0f) {
            int save = canvas.save();
            if (gw1Var.wa != 0.0f) {
                f = (gw1Var.A0.getMeasuredHeight() - gw1Var.pa) * gw1Var.wa;
            } else {
                f = 0.0f;
            }
            float f2 = (-gw1Var.pa) - f;
            gw1Var.bb = f2;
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
    public final void draw(android.graphics.Canvas r42) {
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
        ma9 ma9Var;
        a aVar;
        gw1 gw1Var = this.H3;
        vu1 vu1Var = gw1Var.w9;
        vu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(vu1Var.f0);
            vu1Var.z = false;
        }
        if (!this.W1 && ((ma9Var = gw1Var.za) == null || !ma9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.Y7()) {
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
        es1 es1Var;
        pu1 pu1Var;
        View view;
        bb7 messageObject;
        int i5;
        float f;
        gw1 gw1Var = this.H3;
        if (gw1Var.Fb && gw1Var.Eb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            gw1Var.fa = true;
            gw1Var.Qc();
        }
        if (gw1Var.Fb && gw1Var.Eb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && gw1Var.D0 != null) {
            gw1Var.Fb = false;
            gw1Var.C0.G = false;
            bb7 bb7Var = (bb7) gw1Var.G6[0].get(gw1Var.Gb);
            if (bb7Var != null) {
                i5 = gw1Var.M6.indexOf(bb7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = gw1Var.D0.K + i5;
                if (gw1Var.Jb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = bm.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) gw1Var.R9)) - M;
                int U6 = gw1Var.U6(bb7Var, false);
                hs1 hs1Var = gw1Var.C0;
                if (U6 <= measuredHeight) {
                    hs1Var.h1(i6, 0, true);
                } else {
                    hs1Var.h1(i6, Math.max(bm.M(50.0f) + gw1Var.f7(bb7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (gw1Var.Gb != 0 && (es1Var = gw1Var.A0) != null && (pu1Var = gw1Var.D0) != null && !pu1Var.O && !es1Var.W1) {
            int childCount = es1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = gw1Var.A0.getChildAt(i7);
                    if ((view instanceof yd2) && (messageObject = ((yd2) view).getMessageObject()) != null && messageObject.f1() == gw1Var.Gb && bb7.B0(messageObject.k) == gw1Var.l6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = gw1Var.Hb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    gw1Var.Va();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (gw1Var.A0.getPaddingTop() > 0 && !gw1Var.Fb) {
                    gw1Var.Hb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    gw1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.i3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                gw1Var.D7(false);
            }
            this.i3 = i10;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.G3 != measuredHeight2) {
            this.F3 = true;
            gs1 gs1Var = gw1Var.B0;
            if (gs1Var != null) {
                gs1Var.g();
            }
            gw1Var.q9.a();
            this.F3 = false;
            this.G3 = measuredHeight2;
        }
        gw1Var.j6 = false;
        vu1 vu1Var = gw1Var.w9;
        if (vu1Var != null && vu1Var.w()) {
            gw1Var.w9.v();
        }
        gw1Var.L7();
        gw1Var.d8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        hf2 hf2Var;
        gw1 gw1Var = this.H3;
        on0 on0Var = gw1Var.Cd;
        vu1 vu1Var = gw1Var.w9;
        vu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(vu1Var.f0);
            vu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            gw1Var.Ua = true;
        }
        if (gw1Var.pa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, gw1Var.pa / bm.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (hf2Var = gw1Var.ra) != null && !hf2Var.S) {
                if (hf2Var.L != 1.0f) {
                    float f = gw1Var.pa;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, bm.M(8.0f) + f);
                    gw1Var.sa = ofFloat;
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
                                    gw1 gw1Var2 = es1Var.H3;
                                    gw1Var2.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gw1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    gw1 gw1Var3 = es1Var.H3;
                                    gw1Var3.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gw1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    gw1 gw1Var4 = es1Var.H3;
                                    gw1Var4.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gw1Var4.A0.invalidate();
                                    return;
                                default:
                                    gw1 gw1Var5 = es1Var.H3;
                                    gw1Var5.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gw1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    f73 f73Var = f73.f;
                    ofFloat.setInterpolator(f73Var);
                    ofFloat.start();
                    final hf2 hf2Var2 = gw1Var.ra;
                    hp1 hp1Var = new hp1(this, (byte) 6);
                    AnimatorSet animatorSet = hf2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        hf2Var2.K.cancel();
                    }
                    hf2Var2.Z = hp1Var;
                    hf2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(hf2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hf2 hf2Var3 = hf2Var2;
                            hf2Var3.getClass();
                            switch (b) {
                                case 0:
                                    hf2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hf2Var3.U.invalidate();
                                    es1 es1Var = hf2Var3.b0;
                                    if (es1Var != null) {
                                        es1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    hf2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    es1 es1Var2 = hf2Var3.b0;
                                    if (es1Var2 != null) {
                                        es1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(hf2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hf2 hf2Var3 = hf2Var2;
                            hf2Var3.getClass();
                            switch (b) {
                                case 0:
                                    hf2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hf2Var3.U.invalidate();
                                    es1 es1Var = hf2Var3.b0;
                                    if (es1Var != null) {
                                        es1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    hf2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    es1 es1Var2 = hf2Var3.b0;
                                    if (es1Var2 != null) {
                                        es1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    hf2Var2.K.addListener(new o91(hf2Var2, (byte) 24));
                    hf2Var2.K.playTogether(ofFloat2, ofFloat3);
                    hf2Var2.K.setDuration(120L);
                    hf2Var2.K.setInterpolator(f73Var);
                    hf2Var2.K.start();
                } else {
                    gw1Var.F4();
                }
            } else {
                hf2 hf2Var3 = gw1Var.ra;
                if (hf2Var3 != null && hf2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hf2 hf2Var4 = gw1Var.ra;
                    if (currentTimeMillis - hf2Var4.V < 500 && hf2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        gw1Var.sa = animatorSet2;
                        if (gw1Var.ra != null) {
                            on0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(gw1Var.pa, bm.M(111.0f));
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
                                        gw1 gw1Var2 = es1Var.H3;
                                        gw1Var2.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        gw1 gw1Var3 = es1Var.H3;
                                        gw1Var3.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        gw1 gw1Var4 = es1Var.H3;
                                        gw1Var4.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        gw1 gw1Var5 = es1Var.H3;
                                        gw1Var5.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(f73.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(bm.M(111.0f), 0.0f);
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
                                        gw1 gw1Var2 = es1Var.H3;
                                        gw1Var2.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        gw1 gw1Var3 = es1Var.H3;
                                        gw1Var3.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        gw1 gw1Var4 = es1Var.H3;
                                        gw1Var4.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        gw1 gw1Var5 = es1Var.H3;
                                        gw1Var5.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(cd2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(gw1Var.pa, 0.0f);
                gw1Var.sa = ofFloat6;
                if (gw1Var.ra != null) {
                    on0Var.a(false, true);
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
                                gw1 gw1Var2 = es1Var.H3;
                                gw1Var2.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var2.A0.invalidate();
                                return;
                            case 1:
                                gw1 gw1Var3 = es1Var.H3;
                                gw1Var3.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var3.A0.invalidate();
                                return;
                            case 2:
                                gw1 gw1Var4 = es1Var.H3;
                                gw1Var4.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var4.A0.invalidate();
                                return;
                            default:
                                gw1 gw1Var5 = es1Var.H3;
                                gw1Var5.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(cd2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.Y7()) {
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
        wa7 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            bb7 messageObject = yd2Var.getMessageObject();
            if (!messageObject.K3() && !messageObject.W2() && (currentMessagesGroup = yd2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof yd2)) {
                        yd2 yd2Var2 = (yd2) childAt;
                        if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            yd2Var2.setPressed(z);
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
        kv9 k4;
        acd acdVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.H3.x9;
        if (view != null) {
            if ((view instanceof yd2) && (k4 = ((yd2) view).k4()) != null && (acdVar = k4.g0) != null && k4.h0 && acdVar.w && !acdVar.E) {
                if (acdVar.x) {
                    if (!acdVar.y && (acdVar.L & 3) != 1) {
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
        qw1 qw1Var = this.H3.Rc;
        if (qw1Var.b != 0) {
            int childCount = qw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                qw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(og9 og9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(og9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            gw1 gw1Var = this.H3;
            gw1Var.K7();
            gw1Var.M7();
        }
    }
}
