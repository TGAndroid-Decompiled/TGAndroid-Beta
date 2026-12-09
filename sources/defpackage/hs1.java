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
public final class hs1 extends cv1 {
    public final fya A3;
    public final fo4 B3;
    public final fya C3;
    public boolean D3;
    private Path E3;
    public boolean F3;
    public int G3;
    public final kw1 H3;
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
    public final fo4 x3;
    public final fya y3;
    public final fo4 z3;

    public hs1(kw1 kw1Var, Context context, iw1 iw1Var) {
        super(kw1Var, context, iw1Var);
        this.H3 = kw1Var;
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
        fo4 fo4Var = new fo4(0.0f);
        this.x3 = fo4Var;
        fya fyaVar = new fya(fo4Var);
        fyaVar.h = 0.0f;
        fyaVar.g = 2000.0f;
        fyaVar.m = nq1.l(0.0f, 1500.0f, 1.0f);
        fyaVar.b(new cv3(this) {
            public final hs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(fya fyaVar2, float f, float f2) {
                byte b = r2;
                hs1 hs1Var = this.b;
                switch (b) {
                    case 0:
                        hs1Var.invalidate();
                        return;
                    case 1:
                        hs1Var.invalidate();
                        return;
                    default:
                        hs1Var.invalidate();
                        return;
                }
            }
        });
        this.y3 = fyaVar;
        fo4 fo4Var2 = new fo4(0.0f);
        this.z3 = fo4Var2;
        fya fyaVar2 = new fya(fo4Var2);
        fyaVar2.h = 0.0f;
        fyaVar2.m = nq1.l(0.0f, 400.0f, 0.5f);
        fyaVar2.b(new cv3(this) {
            public final hs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(fya fyaVar22, float f, float f2) {
                byte b = r2;
                hs1 hs1Var = this.b;
                switch (b) {
                    case 0:
                        hs1Var.invalidate();
                        return;
                    case 1:
                        hs1Var.invalidate();
                        return;
                    default:
                        hs1Var.invalidate();
                        return;
                }
            }
        });
        this.A3 = fyaVar2;
        fo4 fo4Var3 = new fo4(0.0f);
        this.B3 = fo4Var3;
        fya fyaVar3 = new fya(fo4Var3);
        fyaVar3.h = 0.0f;
        fyaVar3.m = nq1.l(0.0f, 200.0f, 1.0f);
        fyaVar3.b(new cv3(this) {
            public final hs1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(fya fyaVar22, float f, float f2) {
                byte b = r2;
                hs1 hs1Var = this.b;
                switch (b) {
                    case 0:
                        hs1Var.invalidate();
                        return;
                    case 1:
                        hs1Var.invalidate();
                        return;
                    default:
                        hs1Var.invalidate();
                        return;
                }
            }
        });
        this.C3 = fyaVar3;
        this.E3 = new Path();
        this.G3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(bm.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(bm.M(2.0f));
    }

    public final void G1(android.graphics.Canvas r31, android.graphics.RectF r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs1.G1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void H1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs1.H1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        kw1 kw1Var = this.H3;
        if (z && (velocityTracker = kw1Var.D9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = kw1Var.D9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = kw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            kw1Var.D9 = null;
        }
        kw1Var.A9 = false;
        kw1Var.C0.R = true;
        z8c z8cVar = kw1Var.n0;
        if (z8cVar != null) {
            z8cVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        ka7 T6;
        pa7 pa7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        kw1 kw1Var = this.H3;
        if (motionEvent != null) {
            kw1Var.R4 = true;
        }
        if (kw1Var.k8() && kw1Var.x9 == null) {
            if (motionEvent == null) {
                if (kw1Var.A9) {
                    I1(false);
                }
                kw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) kw1Var).inPreviewMode;
                    if (!z2 && !kw1Var.A7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    kw1Var.z9 = z3;
                    if (!z3) {
                        kw1Var.A9 = false;
                    } else {
                        kw1Var.A9 = false;
                        kw1Var.B9 = motionEvent.getX();
                        kw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = kw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        kw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (kw1Var.z9 || kw1Var.A9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = kw1Var.D9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - kw1Var.B9;
                        float abs = Math.abs(motionEvent.getY() - kw1Var.C9);
                        if (kw1Var.z9 && !kw1Var.A9 && getScrollState() == 0 && x <= (-bm.c1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && kw1Var.C6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            kw1Var.C0.R = false;
                            kw1Var.z9 = false;
                            kw1Var.A9 = true;
                            kw1Var.B9 = motionEvent.getX();
                            z8c z8cVar = kw1Var.n0;
                            ValueAnimator valueAnimator = z8cVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                z8cVar.K = null;
                            }
                            bm.w1(kw1Var.m1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (kw1Var.A9) {
                            kw1Var.n0.setProgress((-(motionEvent.getX() - kw1Var.B9)) / kw1Var.n0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (kw1Var.A9) {
                            VelocityTracker velocityTracker3 = kw1Var.D9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            I1(z4);
                        }
                        kw1Var.z9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !kw1Var.E9 && !kw1Var.y9 && kw1Var.x9 == null) {
            z = ((e) kw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof vd2)) {
                    if (pressedChildView instanceof pm1) {
                        pm1 pm1Var = (pm1) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (pm1Var.S()) {
                            txc txcVar = pm1Var.I0;
                            float f3 = (x2 - pm1Var.K0) - (pm1Var.j0 / 2.0f);
                            float paddingTop = (y - pm1Var.L0) - pm1Var.getPaddingTop();
                            sxc sxcVar = txcVar.m;
                            if (sxcVar != null && sxcVar.n && txcVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (kw1Var.x9 != null) {
                    kw1Var.Cc(0.0f);
                }
                kw1Var.x9 = pressedChildView;
                pa7 p7 = kw1Var.p7();
                boolean O4 = kw1Var.O4(p7);
                int i = kw1Var.g4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && kw1Var.s4 == kw1Var.getUserConfig().e())) && (((arrayList = kw1Var.p4) == null || !arrayList.contains(p7)) && ((kw1Var.Z6(p7) != 1 || (pa7.B0(p7.k) != kw1Var.d7 && !p7.n5())) && ((kw1Var.h != null || p7.f1() >= 0) && (((chat2 = kw1Var.e) == null || !we2.c0(chat2) || O4) && !kw1Var.A7() && (!pa7.d3(p7.k) || !p7.O3())))))) {
                    this.p3 = motionEvent.getPointerId(0);
                    kw1Var.y9 = true;
                    this.n3 = (int) motionEvent.getX();
                    this.o3 = (int) motionEvent.getY();
                    return;
                }
                kw1Var.Cc(0.0f);
                kw1Var.x9 = null;
                return;
            }
        }
        if (kw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.p3) {
            int max = Math.max(bm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.n3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.o3);
            if (getScrollState() == 0 && kw1Var.y9 && !kw1Var.E9 && max <= (-bm.c1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                kw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                kw1Var.C0.R = false;
                kw1Var.y9 = false;
                kw1Var.E9 = true;
                this.n3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (kw1Var.E9) {
                if (Math.abs(max) >= bm.M(50.0f)) {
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
                kw1Var.Cc(f4);
                pa7 p72 = kw1Var.p7();
                if (p72 != null && (p72.h4() || pa7.L4(p72.k))) {
                    kw1Var.xd(false, false);
                }
                View view = kw1Var.x9;
                if (view instanceof vd2) {
                    K1((vd2) view, f4);
                }
                invalidate();
            }
        } else if (kw1Var.x9 != null) {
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
                View view2 = kw1Var.x9;
                if (view2 instanceof vd2) {
                    f2 = ((vd2) view2).T1(false);
                } else if (view2 instanceof pm1) {
                    f2 = ((pm1) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= bm.M(50.0f)) {
                    pa7 p73 = kw1Var.p7();
                    boolean O42 = kw1Var.O4(p73);
                    ct1 ct1Var = kw1Var.d1;
                    if ((ct1Var != null && ct1Var.getVisibility() == 0 && ((!kw1Var.X0 || !O42) && !p73.X1)) || ((chat = kw1Var.e) != null && ((we2.r0(chat) && !kw1Var.j8()) || ((we2.T(kw1Var.e) && !we2.w(5, kw1Var.e) && !kw1Var.e.megagroup) || !we2.n(kw1Var.e))))) {
                        if (p73.d1() != 0 && (T6 = kw1Var.T6(p73.d1())) != null && (pa7Var = T6.h) != null) {
                            p73 = pa7Var;
                        }
                        kw1Var.F5 = p73;
                        Bundle j = bh4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        kw1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        bm3 bm3Var = new bm3(j);
                        bm3Var.E2 = kw1Var;
                        kw1Var.presentFragment(bm3Var);
                    } else {
                        kw1Var.ec(kw1Var.p7());
                    }
                }
            }
            View view3 = kw1Var.x9;
            if (view3 instanceof vd2) {
                f = ((vd2) view3).getSlidingOffsetX();
            } else if (view3 instanceof pm1) {
                f = ((pm1) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.s3 = f;
            if (f == 0.0f) {
                kw1Var.x9 = null;
            }
            this.q3 = System.currentTimeMillis();
            this.r3 = 0.0f;
            invalidate();
            kw1Var.y9 = false;
            kw1Var.E9 = false;
            kw1Var.C0.R = true;
        }
    }

    @Override
    public final boolean K0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void K1(vd2 vd2Var, float f) {
        ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != vd2Var && (childAt instanceof vd2)) {
                vd2 vd2Var2 = (vd2) childAt;
                if (vd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    vd2Var2.setSlidingOffset(f);
                    vd2Var2.invalidate();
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
        kw1 kw1Var = this.H3;
        kw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (kw1Var.ma != 0.0f) {
            int save = canvas.save();
            if (kw1Var.ta != 0.0f) {
                f = (kw1Var.A0.getMeasuredHeight() - kw1Var.ma) * kw1Var.ta;
            } else {
                f = 0.0f;
            }
            float f2 = (-kw1Var.ma) - f;
            kw1Var.Ya = f2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs1.onDraw(android.graphics.Canvas):void");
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
        q99 q99Var;
        a aVar;
        kw1 kw1Var = this.H3;
        zu1 zu1Var = kw1Var.w9;
        zu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(zu1Var.f0);
            zu1Var.z = false;
        }
        if (!this.W1 && ((q99Var = kw1Var.wa) == null || !q99Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) kw1Var).actionBar;
            if (!aVar.C() && !kw1Var.b8()) {
                J1(motionEvent);
                if (onInterceptTouchEvent || kw1Var.A9) {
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
        hs1 hs1Var;
        tu1 tu1Var;
        View view;
        pa7 messageObject;
        int i5;
        float f;
        kw1 kw1Var = this.H3;
        if (kw1Var.Cb && kw1Var.Bb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            kw1Var.ca = true;
            kw1Var.Sc();
        }
        if (kw1Var.Cb && kw1Var.Bb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && kw1Var.D0 != null) {
            kw1Var.Cb = false;
            kw1Var.C0.G = false;
            pa7 pa7Var = (pa7) kw1Var.G6[0].get(kw1Var.Db);
            if (pa7Var != null) {
                i5 = kw1Var.M6.indexOf(pa7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = kw1Var.D0.K + i5;
                if (kw1Var.Gb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = bm.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) kw1Var.R9)) - M;
                int V6 = kw1Var.V6(pa7Var, false);
                ks1 ks1Var = kw1Var.C0;
                if (V6 <= measuredHeight) {
                    ks1Var.h1(i6, 0, true);
                } else {
                    ks1Var.h1(i6, Math.max(bm.M(50.0f) + kw1Var.g7(pa7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (kw1Var.Db != 0 && (hs1Var = kw1Var.A0) != null && (tu1Var = kw1Var.D0) != null && !tu1Var.O && !hs1Var.W1) {
            int childCount = hs1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = kw1Var.A0.getChildAt(i7);
                    if ((view instanceof vd2) && (messageObject = ((vd2) view).getMessageObject()) != null && messageObject.f1() == kw1Var.Db && pa7.B0(messageObject.k) == kw1Var.l6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = kw1Var.Eb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    kw1Var.Ya();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (kw1Var.A0.getPaddingTop() > 0 && !kw1Var.Cb) {
                    kw1Var.Eb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    kw1Var.A0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.h3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                kw1Var.G7(false);
            }
            this.h3 = i10;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.G3 != measuredHeight2) {
            this.F3 = true;
            js1 js1Var = kw1Var.B0;
            if (js1Var != null) {
                js1Var.g();
            }
            kw1Var.q9.d();
            this.F3 = false;
            this.G3 = measuredHeight2;
        }
        kw1Var.j6 = false;
        zu1 zu1Var = kw1Var.w9;
        if (zu1Var != null && zu1Var.w()) {
            kw1Var.w9.v();
        }
        kw1Var.O7();
        kw1Var.g8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ze2 ze2Var;
        kw1 kw1Var = this.H3;
        nn0 nn0Var = kw1Var.zd;
        zu1 zu1Var = kw1Var.w9;
        zu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(zu1Var.f0);
            zu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            kw1Var.Ra = true;
        }
        if (kw1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, kw1Var.ma / bm.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (ze2Var = kw1Var.oa) != null && !ze2Var.S) {
                if (ze2Var.L != 1.0f) {
                    float f = kw1Var.ma;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, bm.M(8.0f) + f);
                    kw1Var.pa = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final hs1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            hs1 hs1Var = this.b;
                            switch (b) {
                                case 0:
                                    kw1 kw1Var2 = hs1Var.H3;
                                    kw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kw1Var2.A0.invalidate();
                                    return;
                                case 1:
                                    kw1 kw1Var3 = hs1Var.H3;
                                    kw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kw1Var3.A0.invalidate();
                                    return;
                                case 2:
                                    kw1 kw1Var4 = hs1Var.H3;
                                    kw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kw1Var4.A0.invalidate();
                                    return;
                                default:
                                    kw1 kw1Var5 = hs1Var.H3;
                                    kw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kw1Var5.A0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    t63 t63Var = t63.f;
                    ofFloat.setInterpolator(t63Var);
                    ofFloat.start();
                    final ze2 ze2Var2 = kw1Var.oa;
                    wj1 wj1Var = new wj1(this, (byte) 8);
                    AnimatorSet animatorSet = ze2Var2.K;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        ze2Var2.K.cancel();
                    }
                    ze2Var2.Z = wj1Var;
                    ze2Var2.K = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ze2Var2.L, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ze2 ze2Var3 = ze2Var2;
                            ze2Var3.getClass();
                            switch (b) {
                                case 0:
                                    ze2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ze2Var3.U.invalidate();
                                    hs1 hs1Var = ze2Var3.b0;
                                    if (hs1Var != null) {
                                        hs1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    ze2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hs1 hs1Var2 = ze2Var3.b0;
                                    if (hs1Var2 != null) {
                                        hs1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ze2Var2.M, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            ze2 ze2Var3 = ze2Var2;
                            ze2Var3.getClass();
                            switch (b) {
                                case 0:
                                    ze2Var3.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ze2Var3.U.invalidate();
                                    hs1 hs1Var = ze2Var3.b0;
                                    if (hs1Var != null) {
                                        hs1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    ze2Var3.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    hs1 hs1Var2 = ze2Var3.b0;
                                    if (hs1Var2 != null) {
                                        hs1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ze2Var2.K.addListener(new l91(ze2Var2, (byte) 24));
                    ze2Var2.K.playTogether(ofFloat2, ofFloat3);
                    ze2Var2.K.setDuration(120L);
                    ze2Var2.K.setInterpolator(t63Var);
                    ze2Var2.K.start();
                } else {
                    kw1Var.G4();
                }
            } else {
                ze2 ze2Var3 = kw1Var.oa;
                if (ze2Var3 != null && ze2Var3.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ze2 ze2Var4 = kw1Var.oa;
                    if (currentTimeMillis - ze2Var4.V < 500 && ze2Var4.N) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        kw1Var.pa = animatorSet2;
                        if (kw1Var.oa != null) {
                            nn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(kw1Var.ma, bm.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final hs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                hs1 hs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        kw1 kw1Var2 = hs1Var.H3;
                                        kw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        kw1 kw1Var3 = hs1Var.H3;
                                        kw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        kw1 kw1Var4 = hs1Var.H3;
                                        kw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        kw1 kw1Var5 = hs1Var.H3;
                                        kw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(t63.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(bm.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final hs1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                hs1 hs1Var = this.b;
                                switch (b) {
                                    case 0:
                                        kw1 kw1Var2 = hs1Var.H3;
                                        kw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var2.A0.invalidate();
                                        return;
                                    case 1:
                                        kw1 kw1Var3 = hs1Var.H3;
                                        kw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var3.A0.invalidate();
                                        return;
                                    case 2:
                                        kw1 kw1Var4 = hs1Var.H3;
                                        kw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var4.A0.invalidate();
                                        return;
                                    default:
                                        kw1 kw1Var5 = hs1Var.H3;
                                        kw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var5.A0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(zc2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(kw1Var.ma, 0.0f);
                kw1Var.pa = ofFloat6;
                if (kw1Var.oa != null) {
                    nn0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final hs1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        hs1 hs1Var = this.b;
                        switch (b) {
                            case 0:
                                kw1 kw1Var2 = hs1Var.H3;
                                kw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var2.A0.invalidate();
                                return;
                            case 1:
                                kw1 kw1Var3 = hs1Var.H3;
                                kw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var3.A0.invalidate();
                                return;
                            case 2:
                                kw1 kw1Var4 = hs1Var.H3;
                                kw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var4.A0.invalidate();
                                return;
                            default:
                                kw1 kw1Var5 = hs1Var.H3;
                                kw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var5.A0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(zc2.V);
                ofFloat6.start();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) kw1Var).actionBar;
            if (!aVar.C() && !kw1Var.b8()) {
                J1(motionEvent);
                if (kw1Var.E9 || kw1Var.A9 || onTouchEvent) {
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
        ka7 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            pa7 messageObject = vd2Var.getMessageObject();
            if (!messageObject.J3() && !messageObject.V2() && (currentMessagesGroup = vd2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof vd2)) {
                        vd2 vd2Var2 = (vd2) childAt;
                        if (vd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            vd2Var2.setPressed(z);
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
        iu9 d4;
        dad dadVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.H3.x9;
        if (view != null) {
            if ((view instanceof vd2) && (d4 = ((vd2) view).d4()) != null && (dadVar = d4.g0) != null && d4.h0 && dadVar.w && !dadVar.E) {
                if (dadVar.x) {
                    if (!dadVar.y && (dadVar.L & 3) != 1) {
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
        tw1 tw1Var = this.H3.Oc;
        if (tw1Var.b != 0) {
            int childCount = tw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                tw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void setItemAnimator(rf9 rf9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(rf9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            kw1 kw1Var = this.H3;
            kw1Var.N7();
            kw1Var.P7();
        }
    }
}
