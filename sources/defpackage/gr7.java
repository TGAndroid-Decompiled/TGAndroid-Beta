package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class gr7 extends fhc implements ec4, pb4 {
    public static final int F3 = 0;
    public float A3;
    public VelocityTracker B3;
    public boolean C3;
    public boolean D3;
    public final lr7 E3;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public float q3;
    public final bs7 r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public boolean v3;
    public boolean w3;
    public float x3;
    public float y3;
    public float z3;

    public gr7(lr7 lr7Var, Context context, int i, f fVar, kf kfVar, eh ehVar) {
        super(context, lr7.c0(lr7Var), lr7.d0(lr7Var), false, fVar, kfVar, ehVar, lr7.e0(lr7Var));
        this.E3 = lr7Var;
        this.q3 = -1.0f;
        this.r3 = new bs7(lr7Var, lr7.f0(lr7Var), new mq6(this, (byte) 18));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        fr7 fr7Var = new fr7(this, i);
        this.f3 = fr7Var;
        setLayoutManager(fr7Var);
    }

    public static float X1(int i, MotionEvent motionEvent) {
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < motionEvent.getPointerCount() && i2 < 2; i3++) {
            if (i3 != i) {
                f += motionEvent.getY(i3);
                i2++;
            }
        }
        if (i2 <= 0) {
            return 0.0f;
        }
        return f / i2;
    }

    public static float Y1(int i, MotionEvent motionEvent) {
        float f = 0.0f;
        float f2 = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < motionEvent.getPointerCount() && i2 < 2; i3++) {
            if (i3 != i) {
                if (i2 == 0) {
                    f = motionEvent.getX(i3);
                    f2 = motionEvent.getY(i3);
                    i2++;
                } else {
                    return (float) Math.hypot(motionEvent.getX(i3) - f, motionEvent.getY(i3) - f2);
                }
            }
        }
        return 0.0f;
    }

    @Override
    public final boolean L0(View view, float f, float f2) {
        if (view instanceof ic4) {
            ic4 ic4Var = (ic4) view;
            yb4 yb4Var = ic4Var.K;
            if (ic4Var.d0 > 0.0f && yb4Var.getVisibility() == 0 && f2 >= yb4Var.getTop() && f2 <= yb4Var.getBottom()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void R1() {
        int childCount;
        View view;
        float top;
        float f;
        lr7 lr7Var = this.E3;
        boolean U0 = lr7Var.U0();
        if ((!U0 && !this.t3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!U0) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.t3 = false;
            return;
        }
        dr7 dr7Var = lr7Var.Y[this.n3];
        if (dr7Var != null && dr7Var.c) {
            view = this.f3.m(dr7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (dr7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += lr7.R0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= lr7.R0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.t3 = true;
    }

    public final boolean S1(MotionEvent motionEvent) {
        float Y1;
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.w3 = false;
            this.v3 = false;
            this.u3 = false;
            return false;
        }
        int i = this.n3;
        lr7 lr7Var = this.E3;
        if (actionMasked == 5 && !this.u3 && motionEvent.getPointerCount() == 2 && !this.o3 && !lr7Var.T0(i)) {
            if (Y1(-1, motionEvent) >= pl.M(16.0f)) {
                this.u3 = true;
                G0();
                M0(true);
                getParent().requestDisallowInterceptTouchEvent(true);
                U1(motionEvent, -1, true);
                return true;
            }
        } else if (this.u3) {
            VelocityTracker velocityTracker = this.B3;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (actionMasked == 5) {
                if (motionEvent.getPointerCount() == 2 && !this.w3) {
                    U1(motionEvent, -1, true);
                    return true;
                } else if (this.w3) {
                    U1(motionEvent, -1, false);
                    return true;
                }
            } else if (actionMasked == 2 && motionEvent.getPointerCount() >= 2) {
                if (this.w3) {
                    if (Y1(-1, motionEvent) > 0.0f) {
                        float f = wub.f(this.y3, (float) (Math.log(Y1 / this.x3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float X1 = X1(-1, motionEvent) + this.z3;
                        dr7 dr7Var = lr7Var.Y[i];
                        if (dr7Var != null && dr7Var.h && dr7Var.i != X1) {
                            z = true;
                        }
                        if (z) {
                            dr7Var.i = X1;
                        }
                        ir7 ir7Var = lr7Var.V;
                        if (ir7Var.a != f) {
                            ir7Var.c(f);
                            return true;
                        } else if (z) {
                            lr7Var.m0(i);
                            return true;
                        }
                    }
                }
            } else if (actionMasked == 6) {
                if (motionEvent.getPointerCount() == 2) {
                    V1(motionEvent);
                    return true;
                } else if (this.w3) {
                    U1(motionEvent, motionEvent.getActionIndex(), false);
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                V1(motionEvent);
                this.u3 = false;
                VelocityTracker velocityTracker2 = this.B3;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.B3 = null;
                }
            }
            return true;
        }
        return false;
    }

    public final void T1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (ag6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z2 = ag6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            F(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.o3) {
                float M = pl.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = tg4.A(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.p3) {
                    this.p3 = z;
                    if (z) {
                        this.E3.N0();
                    }
                }
                throw null;
            }
        } else if ((actionMasked != 1 && actionMasked != 3) || !this.o3) {
        } else {
            this.o3 = false;
            throw null;
        }
    }

    public final void U1(android.view.MotionEvent r20, int r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr7.U1(android.view.MotionEvent, int, boolean):void");
    }

    public final void V1(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr7.V1(android.view.MotionEvent):void");
    }

    public final boolean W1(e97 e97Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        lr7 lr7Var = this.E3;
        pd4 pd4Var = lr7Var.b0;
        boolean z3 = clickableSpan instanceof yfc;
        if (z3) {
            user = lr7Var.getMessagesController().X1(Utilities.A(((yfc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof pr4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && l11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = nte.b(str, z);
        if (b != null && pd4Var.b != null && str.equals(lr7Var.c0) && SystemClock.uptimeMillis() - pd4Var.c < 1000) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str2 = "open_iv";
                b = null;
            } else {
                str2 = "open_link";
            }
            jd4 D0 = lr7Var.D0(this.n3, e97Var, str2, b);
            if (equals) {
                str3 = l11.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            lr7Var.p0(D0, false, str3);
            lr7Var.c0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            lr7Var.getMessagesController().J3(user, null, lr7Var, 0);
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lr7 lr7Var;
        is1 is1Var;
        int i = this.n3;
        if (i != 2 && (is1Var = (lr7Var = this.E3).x) != null && i == is1Var.getCurrentPosition()) {
            float G1 = lr7Var.G1(i);
            if (G1 != this.q3) {
                this.q3 = G1;
                lr7Var.Z1();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C3 = false;
        }
        if (!this.C3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.D3) {
            this.D3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.C3 = false;
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.s3;
        if (z || !(view instanceof ic4) || !((ic4) view).Q0) {
            if (!z && (view instanceof rb4) && ((rb4) view).P) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof ic4) {
            ic4 ic4Var = (ic4) view;
            if (ic4Var.F0 != tla.R0) {
                e97 e97Var = ic4Var.Q;
                if (e97Var != null) {
                    ic4Var.x(e97Var, ic4Var.R);
                } else {
                    ic4Var.a();
                }
            }
            ic4Var.B();
        } else if (view instanceof rb4) {
            ((rb4) view).p();
        }
    }

    @Override
    public final void j0(View view) {
        if (this.t3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override
    public final void m(Canvas canvas, View view, long j) {
        this.s3 = true;
        drawChild(canvas, view, j);
        this.s3 = false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (S1(motionEvent)) {
            return true;
        }
        T1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        R1();
        Rect rect = this.F1;
        if (!rect.isEmpty() && (view = this.E1) != null && view.getParent() == this) {
            rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
            fg0 fg0Var = this.C1;
            if (fg0Var != null) {
                fg0Var.setBounds(rect);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (S1(motionEvent)) {
            if (!this.v3) {
                this.v3 = true;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
            }
            return true;
        } else if (this.o3) {
            T1(motionEvent);
            return true;
        } else {
            if (motionEvent.getActionMasked() != 0) {
                T1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
    }
}
