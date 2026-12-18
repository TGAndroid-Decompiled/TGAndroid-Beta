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
public final class kz7 extends qsc implements pg4, ag4 {
    public static final int J3 = 0;
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public VelocityTracker F3;
    public boolean G3;
    public boolean H3;
    public final pz7 I3;
    public final int r3;
    public boolean s3;
    public boolean t3;
    public float u3;
    public final e08 v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    public kz7(pz7 pz7Var, Context context, int i, e eVar, xf xfVar, rh rhVar) {
        super(context, pz7.j0(pz7Var), pz7.k0(pz7Var), false, eVar, xfVar, rhVar, pz7.l0(pz7Var));
        this.I3 = pz7Var;
        this.u3 = -1.0f;
        this.v3 = new e08(pz7Var, pz7.m0(pz7Var), new vw6(this, (byte) 19));
        this.r3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        jz7 jz7Var = new jz7(this, i);
        this.j3 = jz7Var;
        setLayoutManager(jz7Var);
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
        if (view instanceof tg4) {
            tg4 tg4Var = (tg4) view;
            jg4 jg4Var = tg4Var.N;
            if (tg4Var.g0 > 0.0f && jg4Var.getVisibility() == 0 && f2 >= jg4Var.getTop() && f2 <= jg4Var.getBottom()) {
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
        pz7 pz7Var = this.I3;
        boolean f1 = pz7Var.f1();
        if ((!f1 && !this.x3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!f1) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.x3 = false;
            return;
        }
        hz7 hz7Var = pz7Var.b0[this.r3];
        if (hz7Var != null && hz7Var.c) {
            view = this.j3.m(hz7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (hz7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += pz7.c1(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= pz7.c1(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.x3 = true;
    }

    public final boolean T1(MotionEvent motionEvent) {
        float Z1;
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.A3 = false;
            this.z3 = false;
            this.y3 = false;
            return false;
        }
        int i = this.r3;
        pz7 pz7Var = this.I3;
        if (actionMasked == 5 && !this.y3 && motionEvent.getPointerCount() == 2 && !this.s3 && !pz7Var.e1(i)) {
            if (Z1(-1, motionEvent) >= cm.M(16.0f)) {
                this.y3 = true;
                I0();
                O0(true);
                getParent().requestDisallowInterceptTouchEvent(true);
                V1(motionEvent, -1, true);
                return true;
            }
        } else if (this.y3) {
            VelocityTracker velocityTracker = this.F3;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (actionMasked == 5) {
                if (motionEvent.getPointerCount() == 2 && !this.A3) {
                    V1(motionEvent, -1, true);
                    return true;
                } else if (this.A3) {
                    V1(motionEvent, -1, false);
                    return true;
                }
            } else if (actionMasked == 2 && motionEvent.getPointerCount() >= 2) {
                if (this.A3) {
                    if (Z1(-1, motionEvent) > 0.0f) {
                        float y = cyb.y(this.C3, (float) (Math.log(Z1 / this.B3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Y1 = Y1(-1, motionEvent) + this.D3;
                        hz7 hz7Var = pz7Var.b0[i];
                        if (hz7Var != null && hz7Var.h && hz7Var.i != Y1) {
                            z = true;
                        }
                        if (z) {
                            hz7Var.i = Y1;
                        }
                        mz7 mz7Var = pz7Var.Y;
                        if (mz7Var.a != y) {
                            mz7Var.c(y);
                            return true;
                        } else if (z) {
                            pz7Var.u0(i);
                            return true;
                        }
                    }
                }
            } else if (actionMasked == 6) {
                if (motionEvent.getPointerCount() == 2) {
                    W1(motionEvent);
                    return true;
                } else if (this.A3) {
                    V1(motionEvent, motionEvent.getActionIndex(), false);
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                W1(motionEvent);
                this.y3 = false;
                VelocityTracker velocityTracker2 = this.F3;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.F3 = null;
                }
            }
            return true;
        }
        return false;
    }

    public final void U1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (on6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.s3 = false;
            getWidth();
            boolean z2 = on6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            H(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.s3) {
                float M = cm.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = nk4.z(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.t3) {
                    this.t3 = z;
                    if (z) {
                        this.I3.Y0();
                    }
                }
                throw null;
            }
        } else if ((actionMasked != 1 && actionMasked != 3) || !this.s3) {
        } else {
            this.s3 = false;
            throw null;
        }
    }

    public final void V1(android.view.MotionEvent r20, int r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz7.V1(android.view.MotionEvent, int, boolean):void");
    }

    public final void W1(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz7.W1(android.view.MotionEvent):void");
    }

    public final boolean X1(ug7 ug7Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        pz7 pz7Var = this.I3;
        ai4 ai4Var = pz7Var.e0;
        boolean z3 = clickableSpan instanceof grc;
        if (z3) {
            user = pz7Var.getMessagesController().X1(Utilities.A(((grc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof hw4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && l21.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = a8f.b(str, z);
        if (b != null && ai4Var.b != null && str.equals(pz7Var.f0) && SystemClock.uptimeMillis() - ai4Var.c < 1000) {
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
            th4 N0 = pz7Var.N0(this.r3, ug7Var, str2, b);
            if (equals) {
                str3 = l21.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            pz7Var.y0(N0, false, str3);
            pz7Var.f0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            pz7Var.getMessagesController().J3(user, null, pz7Var, 0);
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pz7 pz7Var;
        jt1 jt1Var;
        int i = this.r3;
        if (i != 2 && (jt1Var = (pz7Var = this.I3).x) != null && i == jt1Var.getCurrentPosition()) {
            float U1 = pz7Var.U1(i);
            if (U1 != this.u3) {
                this.u3 = U1;
                pz7Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.G3 = false;
        }
        if (!this.G3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.H3) {
            this.H3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.G3 = false;
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.w3;
        if (z || !(view instanceof tg4) || !((tg4) view).T0) {
            if (!z && (view instanceof cg4) && ((cg4) view).S) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void k0(View view) {
        super.k0(view);
        if (view instanceof tg4) {
            tg4 tg4Var = (tg4) view;
            if (tg4Var.I0 != hwa.S0) {
                ug7 ug7Var = tg4Var.T;
                if (ug7Var != null) {
                    tg4Var.x(ug7Var, tg4Var.U);
                } else {
                    tg4Var.a();
                }
            }
            tg4Var.B();
        } else if (view instanceof cg4) {
            ((cg4) view).p();
        }
    }

    @Override
    public final void l0(View view) {
        if (this.x3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override
    public final void o(Canvas canvas, View view, long j) {
        this.w3 = true;
        drawChild(canvas, view, j);
        this.w3 = false;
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
        Rect rect = this.I1;
        if (!rect.isEmpty() && (view = this.H1) != null && view.getParent() == this) {
            rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
            w2a w2aVar = this.F1;
            if (w2aVar != null) {
                w2aVar.setBounds(rect);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (T1(motionEvent)) {
            if (!this.z3) {
                this.z3 = true;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
            }
            return true;
        } else if (this.s3) {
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
