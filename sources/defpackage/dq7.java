package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class dq7 extends vec implements jb4, va4 {
    public static final int w3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final qq7 q3;
    public boolean r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public final hq7 v3;

    public dq7(hq7 hq7Var, Context context, int i, f fVar, af afVar, vg vgVar) {
        super(context, hq7.b0(hq7Var), hq7.c0(hq7Var), false, fVar, afVar, vgVar, hq7.d0(hq7Var));
        this.v3 = hq7Var;
        this.q3 = new qq7(hq7Var, hq7.e0(hq7Var), new gp6(this, (byte) 18));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        cq7 cq7Var = new cq7(this, i);
        this.f3 = cq7Var;
        setLayoutManager(cq7Var);
    }

    @Override
    public final boolean L0(View view, float f, float f2) {
        if (view instanceof mb4) {
            mb4 mb4Var = (mb4) view;
            fb4 fb4Var = mb4Var.E;
            if (mb4Var.T > 0.0f && fb4Var.getVisibility() == 0 && f2 >= fb4Var.getTop() && f2 <= fb4Var.getBottom()) {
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
        hq7 hq7Var = this.v3;
        boolean G0 = hq7Var.G0();
        if ((!G0 && !this.s3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!G0) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.s3 = false;
            return;
        }
        aq7 aq7Var = hq7Var.Y[this.n3];
        if (aq7Var != null && aq7Var.c) {
            view = this.f3.m(aq7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (aq7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += hq7.C0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= hq7.C0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.s3 = true;
    }

    public final void S1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (ue6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z2 = ue6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            F(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.o3) {
                float M = gl.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = nf4.A(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.p3) {
                    this.p3 = z;
                    if (z) {
                        this.v3.B0();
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

    public final boolean T1(z77 z77Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        hq7 hq7Var = this.v3;
        kc4 kc4Var = hq7Var.b0;
        boolean z3 = clickableSpan instanceof odc;
        if (z3) {
            user = hq7Var.getMessagesController().X1(Utilities.A(((odc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof mq4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && y01.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = zqe.b(str, z);
        if (b != null && kc4Var.b != null && str.equals(hq7Var.c0) && SystemClock.uptimeMillis() - kc4Var.c < 1000) {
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
            ec4 t0 = hq7Var.t0(this.n3, z77Var, str2, b);
            if (equals) {
                str3 = y01.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            hq7Var.j0(t0, false, str3);
            hq7Var.c0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            hq7Var.getMessagesController().I3(user, null, hq7Var, 0);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.t3 = false;
        }
        if (!this.t3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.u3) {
            this.u3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.t3 = false;
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.r3;
        if (z || !(view instanceof mb4) || !((mb4) view).r0) {
            if (!z && (view instanceof xa4) && ((xa4) view).P) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof mb4) {
            mb4 mb4Var = (mb4) view;
            if (mb4Var.g0 != wja.S0) {
                z77 z77Var = mb4Var.K;
                if (z77Var != null) {
                    mb4Var.r(z77Var, mb4Var.L);
                } else {
                    mb4Var.a();
                }
            }
            mb4Var.u();
        } else if (view instanceof xa4) {
            ((xa4) view).p();
        }
    }

    @Override
    public final void j0(View view) {
        if (this.s3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override
    public final void m(Canvas canvas, View view, long j) {
        this.r3 = true;
        drawChild(canvas, view, j);
        this.r3 = false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        S1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        R1();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o3) {
            S1(motionEvent);
            return true;
        }
        if (motionEvent.getActionMasked() != 0) {
            S1(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
