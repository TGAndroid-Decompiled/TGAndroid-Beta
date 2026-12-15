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
public final class kt7 extends akc implements bd4, nc4 {
    public static final int G3 = 0;
    public float A3;
    public float B3;
    public VelocityTracker C3;
    public boolean D3;
    public boolean E3;
    public final pt7 F3;
    public final int o3;
    public boolean p3;
    public boolean q3;
    public float r3;
    public final eu7 s3;
    public boolean t3;
    public boolean u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public float y3;
    public float z3;

    public kt7(pt7 pt7Var, Context context, int i, f fVar, wf wfVar, qh qhVar) {
        super(context, pt7.d0(pt7Var), pt7.e0(pt7Var), false, fVar, wfVar, qhVar, pt7.f0(pt7Var));
        this.F3 = pt7Var;
        this.r3 = -1.0f;
        this.s3 = new eu7(pt7Var, pt7.g0(pt7Var), new ws6(this, (byte) 18));
        this.o3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        jt7 jt7Var = new jt7(this, i);
        this.g3 = jt7Var;
        setLayoutManager(jt7Var);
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
    public final boolean N0(View view, float f, float f2) {
        if (view instanceof fd4) {
            fd4 fd4Var = (fd4) view;
            wc4 wc4Var = fd4Var.K;
            if (fd4Var.d0 > 0.0f && wc4Var.getVisibility() == 0 && f2 >= wc4Var.getTop() && f2 <= wc4Var.getBottom()) {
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
        pt7 pt7Var = this.F3;
        boolean Y0 = pt7Var.Y0();
        if ((!Y0 && !this.u3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!Y0) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.u3 = false;
            return;
        }
        ht7 ht7Var = pt7Var.Y[this.o3];
        if (ht7Var != null && ht7Var.c) {
            view = this.g3.m(ht7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (ht7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += pt7.V0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= pt7.V0(childAt2, -1.0f);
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
        pt7 pt7Var = this.F3;
        if (actionMasked == 5 && !this.v3 && motionEvent.getPointerCount() == 2 && !this.p3 && !pt7Var.X0(i)) {
            if (Z1(-1, motionEvent) >= bm.M(16.0f)) {
                this.v3 = true;
                H0();
                O0(true);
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
                        float y = ss9.y(this.z3, (float) (Math.log(Z1 / this.y3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Y1 = Y1(-1, motionEvent) + this.A3;
                        ht7 ht7Var = pt7Var.Y[i];
                        if (ht7Var != null && ht7Var.h && ht7Var.i != Y1) {
                            z = true;
                        }
                        if (z) {
                            ht7Var.i = Y1;
                        }
                        mt7 mt7Var = pt7Var.V;
                        if (mt7Var.a != y) {
                            mt7Var.c(y);
                            return true;
                        } else if (z) {
                            pt7Var.o0(i);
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
        if (ki6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.p3 = false;
            getWidth();
            boolean z2 = ki6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            G(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.p3) {
                float M = bm.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = jo4.z(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.q3) {
                    this.q3 = z;
                    if (z) {
                        this.F3.R0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt7.V1(android.view.MotionEvent, int, boolean):void");
    }

    public final void W1(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt7.W1(android.view.MotionEvent):void");
    }

    public final boolean X1(db7 db7Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        pt7 pt7Var = this.F3;
        ne4 ne4Var = pt7Var.b0;
        boolean z3 = clickableSpan instanceof ric;
        if (z3) {
            user = pt7Var.getMessagesController().X1(Utilities.A(((ric) clickableSpan).getURL()));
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
        if (str != null && v11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = owe.b(str, z);
        if (b != null && ne4Var.b != null && str.equals(pt7Var.c0) && SystemClock.uptimeMillis() - ne4Var.c < 1000) {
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
            he4 G0 = pt7Var.G0(this.o3, db7Var, str2, b);
            if (equals) {
                str3 = v11.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            pt7Var.s0(G0, false, str3);
            pt7Var.c0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            pt7Var.getMessagesController().J3(user, null, pt7Var, 0);
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pt7 pt7Var;
        rs1 rs1Var;
        int i = this.o3;
        if (i != 2 && (rs1Var = (pt7Var = this.F3).x) != null && i == rs1Var.getCurrentPosition()) {
            float N1 = pt7Var.N1(i);
            if (N1 != this.r3) {
                this.r3 = N1;
                pt7Var.f2();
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
        if (z || !(view instanceof fd4) || !((fd4) view).Q0) {
            if (!z && (view instanceof pc4) && ((pc4) view).P) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void j0(View view) {
        super.j0(view);
        if (view instanceof fd4) {
            fd4 fd4Var = (fd4) view;
            if (fd4Var.F0 != joa.S0) {
                db7 db7Var = fd4Var.Q;
                if (db7Var != null) {
                    fd4Var.x(db7Var, fd4Var.R);
                } else {
                    fd4Var.a();
                }
            }
            fd4Var.B();
        } else if (view instanceof pc4) {
            ((pc4) view).p();
        }
    }

    @Override
    public final void k0(View view) {
        if (this.u3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override
    public final void n(Canvas canvas, View view, long j) {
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
            zv9 zv9Var = this.C1;
            if (zv9Var != null) {
                zv9Var.setBounds(rect);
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
