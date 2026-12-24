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
public final class vt1 extends pw1 {
    public final g9b A3;
    public final tt4 B3;
    public final g9b C3;
    public final tt4 D3;
    public final g9b E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final yx1 J3;
    public final ora j3;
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
    public final tt4 z3;

    public vt1(yx1 yx1Var, Context context, wx1 wx1Var) {
        super(yx1Var, context, wx1Var);
        this.J3 = yx1Var;
        this.j3 = new ora(yx1Var.Ma);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        Paint paint = new Paint(1);
        this.y3 = paint;
        tt4 tt4Var = new tt4(0.0f);
        this.z3 = tt4Var;
        g9b g9bVar = new g9b(tt4Var);
        g9bVar.h = 0.0f;
        g9bVar.g = 2000.0f;
        g9bVar.m = ds1.k(0.0f, 1500.0f, 1.0f);
        g9bVar.b(new mz3(this) {
            public final vt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(g9b g9bVar2, float f, float f2) {
                byte b = r2;
                vt1 vt1Var = this.b;
                switch (b) {
                    case 0:
                        vt1Var.invalidate();
                        return;
                    case 1:
                        vt1Var.invalidate();
                        return;
                    default:
                        vt1Var.invalidate();
                        return;
                }
            }
        });
        this.A3 = g9bVar;
        tt4 tt4Var2 = new tt4(0.0f);
        this.B3 = tt4Var2;
        g9b g9bVar2 = new g9b(tt4Var2);
        g9bVar2.h = 0.0f;
        g9bVar2.m = ds1.k(0.0f, 400.0f, 0.5f);
        g9bVar2.b(new mz3(this) {
            public final vt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(g9b g9bVar22, float f, float f2) {
                byte b = r2;
                vt1 vt1Var = this.b;
                switch (b) {
                    case 0:
                        vt1Var.invalidate();
                        return;
                    case 1:
                        vt1Var.invalidate();
                        return;
                    default:
                        vt1Var.invalidate();
                        return;
                }
            }
        });
        this.C3 = g9bVar2;
        tt4 tt4Var3 = new tt4(0.0f);
        this.D3 = tt4Var3;
        g9b g9bVar3 = new g9b(tt4Var3);
        g9bVar3.h = 0.0f;
        g9bVar3.m = ds1.k(0.0f, 200.0f, 1.0f);
        g9bVar3.b(new mz3(this) {
            public final vt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(g9b g9bVar22, float f, float f2) {
                byte b = r2;
                vt1 vt1Var = this.b;
                switch (b) {
                    case 0:
                        vt1Var.invalidate();
                        return;
                    case 1:
                        vt1Var.invalidate();
                        return;
                    default:
                        vt1Var.invalidate();
                        return;
                }
            }
        });
        this.E3 = g9bVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cn.M(2.0f));
    }

    public final void H1(android.graphics.Canvas r32, android.graphics.RectF r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt1.H1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void I1(android.graphics.Canvas r21, android.graphics.RectF r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt1.I1(android.graphics.Canvas, android.graphics.RectF):void");
    }

    public final void J1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        yx1 yx1Var = this.J3;
        if (z && (velocityTracker = yx1Var.J9) != null) {
            velocityTracker.computeCurrentVelocity(1000);
            f = yx1Var.J9.getXVelocity();
        } else {
            f = 0.0f;
        }
        VelocityTracker velocityTracker2 = yx1Var.J9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            yx1Var.J9 = null;
        }
        yx1Var.G9 = false;
        yx1Var.G0.R = true;
        jlc jlcVar = yx1Var.r0;
        if (jlcVar != null) {
            jlcVar.settle(f);
        }
    }

    public final void K1(MotionEvent motionEvent) {
        float f;
        float f2;
        TLRPC.Chat chat;
        ai7 a7;
        fi7 fi7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        yx1 yx1Var = this.J3;
        if (motionEvent != null) {
            yx1Var.V4 = true;
        }
        if (yx1Var.r8() && yx1Var.D9 == null) {
            if (motionEvent == null) {
                if (yx1Var.G9) {
                    J1(false);
                }
                yx1Var.F9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) yx1Var).inPreviewMode;
                    if (!z2 && !yx1Var.G7() && motionEvent.getX() >= getMeasuredWidth() * 0.55f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    yx1Var.F9 = z3;
                    if (!z3) {
                        yx1Var.G9 = false;
                    } else {
                        yx1Var.G9 = false;
                        yx1Var.H9 = motionEvent.getX();
                        yx1Var.I9 = motionEvent.getY();
                        VelocityTracker velocityTracker = yx1Var.J9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        yx1Var.J9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                } else if (yx1Var.F9 || yx1Var.G9) {
                    if (actionMasked == 2) {
                        VelocityTracker velocityTracker2 = yx1Var.J9;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - yx1Var.H9;
                        float abs = Math.abs(motionEvent.getY() - yx1Var.I9);
                        if (yx1Var.F9 && !yx1Var.G9 && getScrollState() == 0 && x <= (-cn.d1(true, 0.4f)) && Math.abs(x) / 3.0f > abs && yx1Var.J6() != null) {
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            super.onInterceptTouchEvent(obtain2);
                            obtain2.recycle();
                            yx1Var.G0.R = false;
                            yx1Var.F9 = false;
                            yx1Var.G9 = true;
                            yx1Var.H9 = motionEvent.getX();
                            jlc jlcVar = yx1Var.r0;
                            ValueAnimator valueAnimator = jlcVar.N;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                jlcVar.N = null;
                            }
                            cn.x1(yx1Var.q1);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            }
                            return;
                        } else if (yx1Var.G9) {
                            yx1Var.r0.setProgress((-(motionEvent.getX() - yx1Var.H9)) / yx1Var.r0.getContentWidth());
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        if (yx1Var.G9) {
                            VelocityTracker velocityTracker3 = yx1Var.J9;
                            if (velocityTracker3 != null) {
                                velocityTracker3.addMovement(motionEvent);
                            }
                            if (actionMasked != 1) {
                                z4 = false;
                            }
                            J1(z4);
                        }
                        yx1Var.F9 = false;
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !yx1Var.K9 && !yx1Var.E9 && yx1Var.D9 == null) {
            z = ((e) yx1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof eg2)) {
                    if (pressedChildView instanceof sk2) {
                        sk2 sk2Var = (sk2) pressedChildView;
                        float x2 = motionEvent.getX() - pressedChildView.getX();
                        float y = motionEvent.getY() - pressedChildView.getY();
                        if (sk2Var.k0()) {
                            mcd mcdVar = sk2Var.H0;
                            float f3 = (x2 - sk2Var.C0) - (sk2Var.M / 2.0f);
                            float paddingTop = (y - sk2Var.D0) - sk2Var.getPaddingTop();
                            lcd lcdVar = mcdVar.m;
                            if (lcdVar != null && lcdVar.n && mcdVar.w.contains((int) f3, (int) paddingTop)) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (yx1Var.D9 != null) {
                    yx1Var.Mc(0.0f);
                }
                yx1Var.D9 = pressedChildView;
                fi7 a = rke.a(pressedChildView);
                boolean U4 = yx1Var.U4(a);
                int i = yx1Var.k4;
                if ((i == 0 || i == 5 || i == 8 || (i == 3 && yx1Var.w4 == yx1Var.getUserConfig().e())) && (((arrayList = yx1Var.t4) == null || !arrayList.contains(a)) && ((yx1Var.g7(a) != 1 || (fi7.E0(a.k) != yx1Var.h7 && !a.A5())) && ((yx1Var.h != null || a.i1() >= 0) && (((chat2 = yx1Var.e) == null || !hh2.c0(chat2) || U4) && !yx1Var.G7() && (!fi7.o3(a.k) || !a.Z3())))))) {
                    this.s3 = motionEvent.getPointerId(0);
                    yx1Var.E9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
                yx1Var.Mc(0.0f);
                yx1Var.D9 = null;
                return;
            }
        }
        if (yx1Var.D9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(cn.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && yx1Var.E9 && !yx1Var.K9 && max <= (-cn.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                yx1Var.D9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                yx1Var.G0.R = false;
                yx1Var.E9 = false;
                yx1Var.K9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (yx1Var.K9) {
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
                yx1Var.Mc(f4);
                fi7 a2 = rke.a(yx1Var.D9);
                if (a2 != null && (a2.s4() || fi7.X4(a2.k))) {
                    yx1Var.Jd(false, false);
                }
                View view = yx1Var.D9;
                if (view instanceof eg2) {
                    L1((eg2) view, f4);
                }
                invalidate();
            }
        } else if (yx1Var.D9 != null) {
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
                View view2 = yx1Var.D9;
                if (view2 instanceof eg2) {
                    f2 = ((eg2) view2).X1(false);
                } else if (view2 instanceof sk2) {
                    f2 = ((sk2) view2).getWalletSlidingOffset();
                } else {
                    f2 = 0.0f;
                }
                if (Math.abs(f2) >= cn.M(50.0f)) {
                    fi7 a3 = rke.a(yx1Var.D9);
                    boolean U42 = yx1Var.U4(a3);
                    pu1 pu1Var = yx1Var.h1;
                    if ((pu1Var != null && pu1Var.getVisibility() == 0 && ((!yx1Var.b1 || !U42) && !a3.Y1)) || ((chat = yx1Var.e) != null && ((hh2.r0(chat) && !yx1Var.q8()) || ((hh2.T(yx1Var.e) && !hh2.w(5, yx1Var.e) && !yx1Var.e.megagroup) || !hh2.n(yx1Var.e))))) {
                        if (a3.g1() != 0 && (a7 = yx1Var.a7(a3.g1())) != null && (fi7Var = a7.h) != null) {
                            a3 = fi7Var;
                        }
                        yx1Var.J5 = a3;
                        Bundle k = rl4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        yx1Var.db(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        gq3 gq3Var = new gq3(k);
                        gq3Var.H2 = yx1Var;
                        yx1Var.presentFragment(gq3Var);
                    } else {
                        yx1Var.oc(rke.a(yx1Var.D9));
                    }
                }
            }
            View view3 = yx1Var.D9;
            if (view3 instanceof eg2) {
                f = ((eg2) view3).getSlidingOffsetX();
            } else if (view3 instanceof sk2) {
                f = ((sk2) view3).getWalletSlidingOffset();
            } else {
                f = 0.0f;
            }
            this.v3 = f;
            if (f == 0.0f) {
                yx1Var.D9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            yx1Var.E9 = false;
            yx1Var.K9 = false;
            yx1Var.G0.R = true;
        }
    }

    public final void L1(eg2 eg2Var, float f) {
        ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != eg2Var && (childAt instanceof eg2)) {
                eg2 eg2Var2 = (eg2) childAt;
                if (eg2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    eg2Var2.setSlidingOffset(f);
                    eg2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override
    public final boolean M0(View view) {
        if (view.getVisibility() != 4 && view.getVisibility() != 8) {
            return true;
        }
        return false;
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
        yx1 yx1Var = this.J3;
        yx1Var.Q8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (yx1Var.va != 0.0f) {
            int save = canvas.save();
            if (yx1Var.Ca != 0.0f) {
                f = (yx1Var.E0.getMeasuredHeight() - yx1Var.va) * yx1Var.Ca;
            } else {
                f = 0.0f;
            }
            float f2 = (-yx1Var.va) - f;
            yx1Var.hb = f2;
            canvas.translate(0.0f, f2);
            H1(canvas, null);
            super.dispatchDraw(canvas);
            I1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            H1(canvas, null);
            super.dispatchDraw(canvas);
            I1(canvas, null);
        }
        canvas.restore();
    }

    @Override
    public final void draw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt1.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r22, android.view.View r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onDraw(android.graphics.Canvas r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt1.onDraw(android.graphics.Canvas):void");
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
        dj9 dj9Var;
        a aVar;
        yx1 yx1Var = this.J3;
        mw1 mw1Var = yx1Var.C9;
        mw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(mw1Var.f0);
            mw1Var.z = false;
        }
        if (!this.Z1 && ((dj9Var = yx1Var.Fa) == null || !dj9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) yx1Var).actionBar;
            if (!aVar.D() && !yx1Var.i8()) {
                K1(motionEvent);
                if (onInterceptTouchEvent || yx1Var.G9) {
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
        vt1 vt1Var;
        gw1 gw1Var;
        View view;
        fi7 messageObject;
        int i5;
        float f;
        yx1 yx1Var = this.J3;
        if (yx1Var.Lb && yx1Var.Kb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            yx1Var.la = true;
            yx1Var.dd();
        }
        if (yx1Var.Lb && yx1Var.Kb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && yx1Var.H0 != null) {
            yx1Var.Lb = false;
            yx1Var.G0.G = false;
            fi7 fi7Var = (fi7) yx1Var.K6[0].get(yx1Var.Mb);
            if (fi7Var != null) {
                i5 = yx1Var.Q6.indexOf(fi7Var);
            } else {
                i5 = -1;
            }
            if (i5 >= 0) {
                int i6 = yx1Var.H0.N + i5;
                if (yx1Var.Pb) {
                    f = 47.0f;
                } else {
                    f = 102.0f;
                }
                int M = cn.M(f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) yx1Var.X9)) - M;
                int c7 = yx1Var.c7(fi7Var, false);
                yt1 yt1Var = yx1Var.G0;
                if (c7 <= measuredHeight) {
                    yt1Var.h1(i6, 0, true);
                } else {
                    yt1Var.h1(i6, Math.max(cn.M(50.0f) + yx1Var.n7(fi7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (yx1Var.Mb != 0 && (vt1Var = yx1Var.E0) != null && (gw1Var = yx1Var.H0) != null && !gw1Var.R && !vt1Var.Z1) {
            int childCount = vt1Var.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    view = yx1Var.E0.getChildAt(i7);
                    if ((view instanceof eg2) && (messageObject = ((eg2) view).getMessageObject()) != null && messageObject.i1() == yx1Var.Mb && fi7.E0(messageObject.k) == yx1Var.p6) {
                        break;
                    }
                    i7++;
                } else {
                    view = null;
                    break;
                }
            }
            int i8 = yx1Var.Nb;
            if (view == null) {
                if (i8 != Integer.MIN_VALUE) {
                    yx1Var.fb();
                }
            } else if (i8 == Integer.MIN_VALUE) {
                if (yx1Var.E0.getPaddingTop() > 0 && !yx1Var.Lb) {
                    yx1Var.Nb = view.getTop();
                }
            } else {
                int top = view.getTop() - i8;
                if (top != 0) {
                    yx1Var.E0.scrollBy(0, top);
                }
            }
        }
        int i9 = this.k3;
        int i10 = i3 - i;
        if (i9 != i10) {
            if (i9 != 0) {
                yx1Var.M7(false);
            }
            this.k3 = i10;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            xt1 xt1Var = yx1Var.F0;
            if (xt1Var != null) {
                xt1Var.g();
            }
            yx1Var.w9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        yx1Var.n6 = false;
        mw1 mw1Var = yx1Var.C9;
        if (mw1Var != null && mw1Var.w()) {
            yx1Var.C9.v();
        }
        yx1Var.U7();
        yx1Var.n8();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        nh2 nh2Var;
        yx1 yx1Var = this.J3;
        fp0 fp0Var = yx1Var.Kd;
        mw1 mw1Var = yx1Var.C9;
        mw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(mw1Var.f0);
            mw1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            yx1Var.ab = true;
        }
        if (yx1Var.va != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, yx1Var.va / cn.M(110.0f));
            if (motionEvent.getAction() == 1 && min == 1.0f && (nh2Var = yx1Var.xa) != null && !nh2Var.V) {
                if (nh2Var.O != 1.0f) {
                    float f = yx1Var.va;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, cn.M(8.0f) + f);
                    yx1Var.ya = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final vt1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            vt1 vt1Var = this.b;
                            switch (b) {
                                case 0:
                                    yx1 yx1Var2 = vt1Var.J3;
                                    yx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yx1Var2.E0.invalidate();
                                    return;
                                case 1:
                                    yx1 yx1Var3 = vt1Var.J3;
                                    yx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yx1Var3.E0.invalidate();
                                    return;
                                case 2:
                                    yx1 yx1Var4 = vt1Var.J3;
                                    yx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yx1Var4.E0.invalidate();
                                    return;
                                default:
                                    yx1 yx1Var5 = vt1Var.J3;
                                    yx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    yx1Var5.E0.invalidate();
                                    return;
                            }
                        }
                    });
                    ofFloat.setDuration(200L);
                    m93 m93Var = m93.f;
                    ofFloat.setInterpolator(m93Var);
                    ofFloat.start();
                    final nh2 nh2Var2 = yx1Var.xa;
                    zq1 zq1Var = new zq1(this, (byte) 7);
                    AnimatorSet animatorSet = nh2Var2.N;
                    if (animatorSet != null) {
                        animatorSet.removeAllListeners();
                        nh2Var2.N.cancel();
                    }
                    nh2Var2.c0 = zq1Var;
                    nh2Var2.N = new AnimatorSet();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(nh2Var2.O, 1.0f);
                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            nh2 nh2Var3 = nh2Var2;
                            nh2Var3.getClass();
                            switch (b) {
                                case 0:
                                    nh2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    nh2Var3.X.invalidate();
                                    vt1 vt1Var = nh2Var3.e0;
                                    if (vt1Var != null) {
                                        vt1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    nh2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    vt1 vt1Var2 = nh2Var3.e0;
                                    if (vt1Var2 != null) {
                                        vt1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(nh2Var2.P, 0.0f);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            nh2 nh2Var3 = nh2Var2;
                            nh2Var3.getClass();
                            switch (b) {
                                case 0:
                                    nh2Var3.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    nh2Var3.X.invalidate();
                                    vt1 vt1Var = nh2Var3.e0;
                                    if (vt1Var != null) {
                                        vt1Var.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    nh2Var3.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    vt1 vt1Var2 = nh2Var3.e0;
                                    if (vt1Var2 != null) {
                                        vt1Var2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    nh2Var2.N.addListener(new q01(nh2Var2, (byte) 27));
                    nh2Var2.N.playTogether(ofFloat2, ofFloat3);
                    nh2Var2.N.setDuration(120L);
                    nh2Var2.N.setInterpolator(m93Var);
                    nh2Var2.N.start();
                } else {
                    yx1Var.M4();
                }
            } else {
                nh2 nh2Var3 = yx1Var.xa;
                if (nh2Var3 != null && nh2Var3.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    nh2 nh2Var4 = yx1Var.xa;
                    if (currentTimeMillis - nh2Var4.Y < 500 && nh2Var4.Q) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        yx1Var.ya = animatorSet2;
                        if (yx1Var.xa != null) {
                            fp0Var.a(false, true);
                        }
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(yx1Var.va, cn.M(111.0f));
                        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final vt1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                vt1 vt1Var = this.b;
                                switch (b) {
                                    case 0:
                                        yx1 yx1Var2 = vt1Var.J3;
                                        yx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        yx1 yx1Var3 = vt1Var.J3;
                                        yx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        yx1 yx1Var4 = vt1Var.J3;
                                        yx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var4.E0.invalidate();
                                        return;
                                    default:
                                        yx1 yx1Var5 = vt1Var.J3;
                                        yx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat4.setDuration(400L);
                        ofFloat4.setInterpolator(m93.f);
                        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(cn.M(111.0f), 0.0f);
                        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final vt1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                vt1 vt1Var = this.b;
                                switch (b) {
                                    case 0:
                                        yx1 yx1Var2 = vt1Var.J3;
                                        yx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var2.E0.invalidate();
                                        return;
                                    case 1:
                                        yx1 yx1Var3 = vt1Var.J3;
                                        yx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var3.E0.invalidate();
                                        return;
                                    case 2:
                                        yx1 yx1Var4 = vt1Var.J3;
                                        yx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var4.E0.invalidate();
                                        return;
                                    default:
                                        yx1 yx1Var5 = vt1Var.J3;
                                        yx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var5.E0.invalidate();
                                        return;
                                }
                            }
                        });
                        ofFloat5.setStartDelay(600L);
                        ofFloat5.setDuration(250L);
                        ofFloat5.setInterpolator(gf2.V);
                        animatorSet2.playSequentially(ofFloat4, ofFloat5);
                        animatorSet2.start();
                    }
                }
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(yx1Var.va, 0.0f);
                yx1Var.ya = ofFloat6;
                if (yx1Var.xa != null) {
                    fp0Var.a(false, true);
                }
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final vt1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        vt1 vt1Var = this.b;
                        switch (b) {
                            case 0:
                                yx1 yx1Var2 = vt1Var.J3;
                                yx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var2.E0.invalidate();
                                return;
                            case 1:
                                yx1 yx1Var3 = vt1Var.J3;
                                yx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var3.E0.invalidate();
                                return;
                            case 2:
                                yx1 yx1Var4 = vt1Var.J3;
                                yx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var4.E0.invalidate();
                                return;
                            default:
                                yx1 yx1Var5 = vt1Var.J3;
                                yx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var5.E0.invalidate();
                                return;
                        }
                    }
                });
                ofFloat6.setDuration(250L);
                ofFloat6.setInterpolator(gf2.V);
                ofFloat6.start();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) yx1Var).actionBar;
            if (!aVar.D() && !yx1Var.i8()) {
                K1(motionEvent);
                if (yx1Var.K9 || yx1Var.G9 || onTouchEvent) {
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
        z3a x4;
        bpd bpdVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.D9;
        if (view != null) {
            if ((view instanceof eg2) && (x4 = ((eg2) view).x4()) != null && (bpdVar = x4.j0) != null && x4.k0 && bpdVar.w && !bpdVar.E) {
                if (bpdVar.x) {
                    if (!bpdVar.y && (bpdVar.L & 3) != 1) {
                        return;
                    }
                } else {
                    return;
                }
            }
            K1(null);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.H3) {
            return;
        }
        iy1 iy1Var = this.J3.Zc;
        if (iy1Var.b != 0) {
            int childCount = iy1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                iy1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override
    public final void s1(View view, float f, float f2, boolean z) {
        ai7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            fi7 messageObject = eg2Var.getMessageObject();
            if (!messageObject.U3() && !messageObject.g3() && (currentMessagesGroup = eg2Var.getCurrentMessagesGroup()) != null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt != view && (childAt instanceof eg2)) {
                        eg2 eg2Var2 = (eg2) childAt;
                        if (eg2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                            eg2Var2.setPressed(z);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void setItemAnimator(ep9 ep9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(ep9Var);
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            yx1 yx1Var = this.J3;
            yx1Var.T7();
            yx1Var.V7();
        }
    }
}
