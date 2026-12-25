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
public final class j08 extends ptc implements rh4, ch4 {
    public static final int G3 = 0;
    public float A3;
    public float B3;
    public float C3;
    public float D3;
    public VelocityTracker E3;
    public final o08 F3;
    public final int q3;
    public boolean r3;
    public boolean s3;
    public float t3;
    public final d18 u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    public j08(o08 o08Var, Context context, int i, e eVar, xg xgVar, ri riVar) {
        super(context, o08.j0(o08Var), o08.k0(o08Var), false, eVar, xgVar, riVar, o08.l0(o08Var));
        this.F3 = o08Var;
        this.t3 = -1.0f;
        this.u3 = new d18(o08Var, o08.m0(o08Var), new gs6(this, (byte) 22));
        this.q3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        i08 i08Var = new i08(this, i);
        this.i3 = i08Var;
        setLayoutManager(i08Var);
    }

    public static float a2(int i, MotionEvent motionEvent) {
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

    public static float b2(int i, MotionEvent motionEvent) {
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
        if (view instanceof vh4) {
            vh4 vh4Var = (vh4) view;
            mh4 mh4Var = vh4Var.O;
            if (vh4Var.h0 > 0.0f && mh4Var.getVisibility() == 0 && f2 >= mh4Var.getTop() && f2 <= mh4Var.getBottom()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void U1() {
        int childCount;
        View view;
        float top;
        float f;
        o08 o08Var = this.F3;
        boolean c1 = o08Var.c1();
        if ((!c1 && !this.w3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!c1) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.w3 = false;
            return;
        }
        g08 g08Var = o08Var.b0[this.q3];
        if (g08Var != null && g08Var.c) {
            view = this.i3.m(g08Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (g08Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += o08.Z0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= o08.Z0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.w3 = true;
    }

    public final boolean V1(MotionEvent motionEvent) {
        float b2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.z3 = false;
            this.y3 = false;
            this.x3 = false;
            return false;
        }
        int i = this.q3;
        o08 o08Var = this.F3;
        if (actionMasked == 5 && !this.x3 && motionEvent.getPointerCount() == 2 && !this.r3 && !o08Var.b1(i)) {
            if (b2(-1, motionEvent) >= cn.M(16.0f)) {
                this.x3 = true;
                I0();
                P0(true);
                getParent().requestDisallowInterceptTouchEvent(true);
                X1(motionEvent, -1, true);
                return true;
            }
        } else if (this.x3) {
            VelocityTracker velocityTracker = this.E3;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (actionMasked == 5) {
                if (motionEvent.getPointerCount() == 2 && !this.z3) {
                    X1(motionEvent, -1, true);
                    return true;
                } else if (this.z3) {
                    X1(motionEvent, -1, false);
                    return true;
                }
            } else if (actionMasked == 2 && motionEvent.getPointerCount() >= 2) {
                if (this.z3) {
                    if (b2(-1, motionEvent) > 0.0f) {
                        float y = bxb.y(this.B3, (float) (Math.log(b2 / this.A3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float a2 = a2(-1, motionEvent) + this.C3;
                        g08 g08Var = o08Var.b0[i];
                        if (g08Var != null && g08Var.h && g08Var.i != a2) {
                            z = true;
                        }
                        if (z) {
                            g08Var.i = a2;
                        }
                        l08 l08Var = o08Var.Y;
                        if (l08Var.a != y) {
                            l08Var.c(y);
                            return true;
                        } else if (z) {
                            o08Var.t0(i);
                            return true;
                        }
                    }
                }
            } else if (actionMasked == 6) {
                if (motionEvent.getPointerCount() == 2) {
                    Y1(motionEvent);
                    return true;
                } else if (this.z3) {
                    X1(motionEvent, motionEvent.getActionIndex(), false);
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                Y1(motionEvent);
                this.x3 = false;
                VelocityTracker velocityTracker2 = this.E3;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.E3 = null;
                }
            }
            return true;
        }
        return false;
    }

    public final void W1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (uo6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.r3 = false;
            getWidth();
            boolean z2 = uo6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            H(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.r3) {
                float M = cn.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = pl4.z(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.s3) {
                    this.s3 = z;
                    if (z) {
                        this.F3.V0();
                    }
                }
                throw null;
            }
        } else if ((actionMasked != 1 && actionMasked != 3) || !this.r3) {
        } else {
            this.r3 = false;
            throw null;
        }
    }

    public final void X1(android.view.MotionEvent r20, int r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j08.X1(android.view.MotionEvent, int, boolean):void");
    }

    public final void Y1(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j08.Y1(android.view.MotionEvent):void");
    }

    public final boolean Z1(qh7 qh7Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        o08 o08Var = this.F3;
        cj4 cj4Var = o08Var.e0;
        boolean z3 = clickableSpan instanceof fsc;
        if (z3) {
            user = o08Var.getMessagesController().b2(Utilities.A(((fsc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof jx4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && k31.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = h9f.b(str, z);
        if (b != null && cj4Var.b != null && str.equals(o08Var.f0) && SystemClock.uptimeMillis() - cj4Var.c < 1000) {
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
            vi4 M0 = o08Var.M0(this.q3, qh7Var, str2, b);
            if (equals) {
                str3 = k31.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            o08Var.x0(M0, false, str3);
            o08Var.f0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            o08Var.getMessagesController().O3(user, null, o08Var, 0);
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        o08 o08Var;
        eu1 eu1Var;
        int i = this.q3;
        if (i != 2 && (eu1Var = (o08Var = this.F3).x) != null && i == eu1Var.getCurrentPosition()) {
            float U1 = o08Var.U1(i);
            if (U1 != this.t3) {
                this.t3 = U1;
                o08Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.v3;
        if (z || !(view instanceof vh4) || !((vh4) view).U0) {
            if (!z && (view instanceof eh4) && ((eh4) view).S) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void k0(View view) {
        super.k0(view);
        if (view instanceof vh4) {
            vh4 vh4Var = (vh4) view;
            if (vh4Var.J0 != xwa.S0) {
                qh7 qh7Var = vh4Var.U;
                if (qh7Var != null) {
                    vh4Var.x(qh7Var, vh4Var.V);
                } else {
                    vh4Var.a();
                }
            }
            vh4Var.B();
        } else if (view instanceof eh4) {
            ((eh4) view).p();
        }
    }

    @Override
    public final void l0(View view) {
        if (this.w3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override
    public final void o(Canvas canvas, View view, long j) {
        this.v3 = true;
        drawChild(canvas, view, j);
        this.v3 = false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (V1(motionEvent)) {
            return true;
        }
        W1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        U1();
        Rect rect = this.I1;
        if (!rect.isEmpty() && (view = this.H1) != null && view.getParent() == this) {
            rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
            k3a k3aVar = this.F1;
            if (k3aVar != null) {
                k3aVar.setBounds(rect);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (V1(motionEvent)) {
            if (!this.y3) {
                this.y3 = true;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
            }
            return true;
        } else if (this.r3) {
            W1(motionEvent);
            return true;
        } else {
            if (motionEvent.getActionMasked() != 0) {
                W1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
    }
}
