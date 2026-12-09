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
public final class us7 extends gic implements mc4, xb4 {
    public static final int G3 = 0;
    public float A3;
    public float B3;
    public VelocityTracker C3;
    public boolean D3;
    public boolean E3;
    public final zs7 F3;
    public final int o3;
    public boolean p3;
    public boolean q3;
    public float r3;
    public final nt7 s3;
    public boolean t3;
    public boolean u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public float y3;
    public float z3;

    public us7(zs7 zs7Var, Context context, int i, f fVar, wf wfVar, qh qhVar) {
        super(context, zs7.c0(zs7Var), zs7.d0(zs7Var), false, fVar, wfVar, qhVar, zs7.e0(zs7Var));
        this.F3 = zs7Var;
        this.r3 = -1.0f;
        this.s3 = new nt7(zs7Var, zs7.f0(zs7Var), new dp6(this, (byte) 19));
        this.o3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        ts7 ts7Var = new ts7(this, i);
        this.g3 = ts7Var;
        setLayoutManager(ts7Var);
    }

    public static float Y1(int i, MotionEvent motionEvent) {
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

    public static float Z1(int i, MotionEvent motionEvent) {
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
    public final boolean M0(View view, float f, float f2) {
        if (view instanceof qc4) {
            qc4 qc4Var = (qc4) view;
            hc4 hc4Var = qc4Var.K;
            if (qc4Var.d0 > 0.0f && hc4Var.getVisibility() == 0 && f2 >= hc4Var.getTop() && f2 <= hc4Var.getBottom()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void S1() {
        int childCount;
        View view;
        float top;
        float f;
        zs7 zs7Var = this.F3;
        boolean X0 = zs7Var.X0();
        if ((!X0 && !this.u3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!X0) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.u3 = false;
            return;
        }
        rs7 rs7Var = zs7Var.Y[this.o3];
        if (rs7Var != null && rs7Var.c) {
            view = this.g3.m(rs7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (rs7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += zs7.U0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= zs7.U0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.u3 = true;
    }

    public final boolean T1(MotionEvent motionEvent) {
        float Z1;
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.x3 = false;
            this.w3 = false;
            this.v3 = false;
            return false;
        }
        int i = this.o3;
        zs7 zs7Var = this.F3;
        if (actionMasked == 5 && !this.v3 && motionEvent.getPointerCount() == 2 && !this.p3 && !zs7Var.W0(i)) {
            if (Z1(-1, motionEvent) >= bm.M(16.0f)) {
                this.v3 = true;
                G0();
                N0(true);
                getParent().requestDisallowInterceptTouchEvent(true);
                V1(motionEvent, -1, true);
                return true;
            }
        } else if (this.v3) {
            VelocityTracker velocityTracker = this.C3;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (actionMasked == 5) {
                if (motionEvent.getPointerCount() == 2 && !this.x3) {
                    V1(motionEvent, -1, true);
                    return true;
                } else if (this.x3) {
                    V1(motionEvent, -1, false);
                    return true;
                }
            } else if (actionMasked == 2 && motionEvent.getPointerCount() >= 2) {
                if (this.x3) {
                    if (Z1(-1, motionEvent) > 0.0f) {
                        float f = kwb.f(this.z3, (float) (Math.log(Z1 / this.y3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Y1 = Y1(-1, motionEvent) + this.A3;
                        rs7 rs7Var = zs7Var.Y[i];
                        if (rs7Var != null && rs7Var.h && rs7Var.i != Y1) {
                            z = true;
                        }
                        if (z) {
                            rs7Var.i = Y1;
                        }
                        ws7 ws7Var = zs7Var.V;
                        if (ws7Var.a != f) {
                            ws7Var.c(f);
                            return true;
                        } else if (z) {
                            zs7Var.n0(i);
                            return true;
                        }
                    }
                }
            } else if (actionMasked == 6) {
                if (motionEvent.getPointerCount() == 2) {
                    W1(motionEvent);
                    return true;
                } else if (this.x3) {
                    V1(motionEvent, motionEvent.getActionIndex(), false);
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                W1(motionEvent);
                this.v3 = false;
                VelocityTracker velocityTracker2 = this.C3;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.C3 = null;
                }
            }
            return true;
        }
        return false;
    }

    public final void U1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (kh6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.p3 = false;
            getWidth();
            boolean z2 = kh6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            F(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.p3) {
                float M = bm.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = bh4.A(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.q3) {
                    this.q3 = z;
                    if (z) {
                        this.F3.Q0();
                    }
                }
                throw null;
            }
        } else if ((actionMasked != 1 && actionMasked != 3) || !this.p3) {
        } else {
            this.p3 = false;
            throw null;
        }
    }

    public final void V1(android.view.MotionEvent r20, int r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us7.V1(android.view.MotionEvent, int, boolean):void");
    }

    public final void W1(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us7.W1(android.view.MotionEvent):void");
    }

    public final boolean X1(pa7 pa7Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        zs7 zs7Var = this.F3;
        xd4 xd4Var = zs7Var.b0;
        boolean z3 = clickableSpan instanceof zgc;
        if (z3) {
            user = zs7Var.getMessagesController().X1(Utilities.A(((zgc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof xr4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && v11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = lue.b(str, z);
        if (b != null && xd4Var.b != null && str.equals(zs7Var.c0) && SystemClock.uptimeMillis() - xd4Var.c < 1000) {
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
            rd4 F0 = zs7Var.F0(this.o3, pa7Var, str2, b);
            if (equals) {
                str3 = v11.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            zs7Var.r0(F0, false, str3);
            zs7Var.c0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            zs7Var.getMessagesController().J3(user, null, zs7Var, 0);
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zs7 zs7Var;
        ts1 ts1Var;
        int i = this.o3;
        if (i != 2 && (ts1Var = (zs7Var = this.F3).x) != null && i == ts1Var.getCurrentPosition()) {
            float M1 = zs7Var.M1(i);
            if (M1 != this.r3) {
                this.r3 = M1;
                zs7Var.e2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.D3 = false;
        }
        if (!this.D3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.E3) {
            this.E3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.D3 = false;
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.t3;
        if (z || !(view instanceof qc4) || !((qc4) view).Q0) {
            if (!z && (view instanceof zb4) && ((zb4) view).P) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof qc4) {
            qc4 qc4Var = (qc4) view;
            if (qc4Var.F0 != bna.R0) {
                pa7 pa7Var = qc4Var.Q;
                if (pa7Var != null) {
                    qc4Var.x(pa7Var, qc4Var.R);
                } else {
                    qc4Var.a();
                }
            }
            qc4Var.B();
        } else if (view instanceof zb4) {
            ((zb4) view).p();
        }
    }

    @Override
    public final void j0(View view) {
        if (this.u3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override
    public final void m(Canvas canvas, View view, long j) {
        this.t3 = true;
        drawChild(canvas, view, j);
        this.t3 = false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (T1(motionEvent)) {
            return true;
        }
        U1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        S1();
        Rect rect = this.F1;
        if (!rect.isEmpty() && (view = this.E1) != null && view.getParent() == this) {
            rect.set(this.E1.getLeft(), this.E1.getTop(), this.E1.getRight(), this.E1.getBottom());
            pg0 pg0Var = this.C1;
            if (pg0Var != null) {
                pg0Var.setBounds(rect);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (T1(motionEvent)) {
            if (!this.w3) {
                this.w3 = true;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
            }
            return true;
        } else if (this.p3) {
            U1(motionEvent);
            return true;
        } else {
            if (motionEvent.getActionMasked() != 0) {
                U1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
    }
}
