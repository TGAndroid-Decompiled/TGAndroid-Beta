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
public final class nu7 extends pmc implements yc4, kc4 {
    public static final int D3 = 0;
    public float A3;
    public VelocityTracker B3;
    public final su7 C3;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public float q3;
    public final hv7 r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public boolean v3;
    public boolean w3;
    public float x3;
    public float y3;
    public float z3;

    public nu7(su7 su7Var, Context context, int i, f fVar, wf wfVar, qh qhVar) {
        super(context, su7.c0(su7Var), su7.d0(su7Var), false, fVar, wfVar, qhVar, su7.e0(su7Var));
        this.C3 = su7Var;
        this.q3 = -1.0f;
        this.r3 = new hv7(su7Var, su7.f0(su7Var), new rq6(this, (byte) 20));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        mu7 mu7Var = new mu7(this, i);
        this.f3 = mu7Var;
        setLayoutManager(mu7Var);
    }

    public static float Z1(int i, MotionEvent motionEvent) {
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

    public static float a2(int i, MotionEvent motionEvent) {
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
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof cd4) {
            cd4 cd4Var = (cd4) view;
            tc4 tc4Var = cd4Var.L;
            if (cd4Var.e0 > 0.0f && tc4Var.getVisibility() == 0 && f2 >= tc4Var.getTop() && f2 <= tc4Var.getBottom()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void T1() {
        int childCount;
        View view;
        float top;
        float f;
        su7 su7Var = this.C3;
        boolean V0 = su7Var.V0();
        if ((!V0 && !this.t3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!V0) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.t3 = false;
            return;
        }
        ku7 ku7Var = su7Var.Y[this.n3];
        if (ku7Var != null && ku7Var.c) {
            view = this.f3.m(ku7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (ku7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += su7.S0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= su7.S0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.t3 = true;
    }

    public final boolean U1(MotionEvent motionEvent) {
        float a2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.w3 = false;
            this.v3 = false;
            this.u3 = false;
            return false;
        }
        int i = this.n3;
        su7 su7Var = this.C3;
        if (actionMasked == 5 && !this.u3 && motionEvent.getPointerCount() == 2 && !this.o3 && !su7Var.U0(i)) {
            if (a2(-1, motionEvent) >= bm.M(16.0f)) {
                this.u3 = true;
                I0();
                P0(true);
                getParent().requestDisallowInterceptTouchEvent(true);
                W1(motionEvent, -1, true);
                return true;
            }
        } else if (this.u3) {
            VelocityTracker velocityTracker = this.B3;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (actionMasked == 5) {
                if (motionEvent.getPointerCount() == 2 && !this.w3) {
                    W1(motionEvent, -1, true);
                    return true;
                } else if (this.w3) {
                    W1(motionEvent, -1, false);
                    return true;
                }
            } else if (actionMasked == 2 && motionEvent.getPointerCount() >= 2) {
                if (this.w3) {
                    if (a2(-1, motionEvent) > 0.0f) {
                        float f = m0c.f(this.y3, (float) (Math.log(a2 / this.x3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Z1 = Z1(-1, motionEvent) + this.z3;
                        ku7 ku7Var = su7Var.Y[i];
                        if (ku7Var != null && ku7Var.h && ku7Var.i != Z1) {
                            z = true;
                        }
                        if (z) {
                            ku7Var.i = Z1;
                        }
                        pu7 pu7Var = su7Var.V;
                        if (pu7Var.a != f) {
                            pu7Var.c(f);
                            return true;
                        } else if (z) {
                            su7Var.m0(i);
                            return true;
                        }
                    }
                }
            } else if (actionMasked == 6) {
                if (motionEvent.getPointerCount() == 2) {
                    X1(motionEvent);
                    return true;
                } else if (this.w3) {
                    W1(motionEvent, motionEvent.getActionIndex(), false);
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                X1(motionEvent);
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

    public final void V1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (wi6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z2 = wi6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            H(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.o3) {
                float M = bm.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = ho4.z(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.p3) {
                    this.p3 = z;
                    if (z) {
                        this.C3.O0();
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

    public final void W1(android.view.MotionEvent r20, int r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu7.W1(android.view.MotionEvent, int, boolean):void");
    }

    public final void X1(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu7.X1(android.view.MotionEvent):void");
    }

    public final boolean Y1(fc7 fc7Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        su7 su7Var = this.C3;
        ke4 ke4Var = su7Var.b0;
        boolean z3 = clickableSpan instanceof flc;
        if (z3) {
            user = su7Var.getMessagesController().Z1(Utilities.A(((flc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof ls4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && s11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = pze.b(str, z);
        if (b != null && ke4Var.b != null && str.equals(su7Var.c0) && SystemClock.uptimeMillis() - ke4Var.c < 1000) {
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
            ee4 F0 = su7Var.F0(this.n3, fc7Var, str2, b);
            if (equals) {
                str3 = s11.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            su7Var.q0(F0, false, str3);
            su7Var.c0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            su7Var.getMessagesController().L3(user, null, su7Var, 0);
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        su7 su7Var;
        ks1 ks1Var;
        int i = this.n3;
        if (i != 2 && (ks1Var = (su7Var = this.C3).x) != null && i == ks1Var.getCurrentPosition()) {
            float N1 = su7Var.N1(i);
            if (N1 != this.q3) {
                this.q3 = N1;
                su7Var.f2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.s3;
        if (z || !(view instanceof cd4) || !((cd4) view).R0) {
            if (!z && (view instanceof mc4) && ((mc4) view).P) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void k0(View view) {
        super.k0(view);
        if (view instanceof cd4) {
            cd4 cd4Var = (cd4) view;
            if (cd4Var.G0 != hqa.T0) {
                fc7 fc7Var = cd4Var.R;
                if (fc7Var != null) {
                    cd4Var.x(fc7Var, cd4Var.S);
                } else {
                    cd4Var.a();
                }
            }
            cd4Var.B();
        } else if (view instanceof mc4) {
            ((mc4) view).p();
        }
    }

    @Override
    public final void l0(View view) {
        if (this.t3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override
    public final void o(Canvas canvas, View view, long j) {
        this.s3 = true;
        drawChild(canvas, view, j);
        this.s3 = false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (U1(motionEvent)) {
            return true;
        }
        V1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        T1();
        Rect rect = this.F1;
        if (!rect.isEmpty() && (view = this.E1) != null && view.getParent() == this) {
            rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
            tx9 tx9Var = this.C1;
            if (tx9Var != null) {
                tx9Var.setBounds(rect);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (U1(motionEvent)) {
            if (!this.v3) {
                this.v3 = true;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
            }
            return true;
        } else if (this.o3) {
            V1(motionEvent);
            return true;
        } else {
            if (motionEvent.getActionMasked() != 0) {
                V1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
    }
}
