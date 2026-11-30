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
public final class ap7 extends odc implements oa4, aa4 {
    public static final int w3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final np7 q3;
    public boolean r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public final ep7 v3;

    public ap7(ep7 ep7Var, Context context, int i, f fVar, bf bfVar, wg wgVar) {
        super(context, ep7.a0(ep7Var), ep7.b0(ep7Var), false, fVar, bfVar, wgVar, ep7.c0(ep7Var));
        this.v3 = ep7Var;
        this.q3 = new np7(ep7Var, ep7.d0(ep7Var), new fp6(this, (byte) 18));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override
    public final boolean K0(View view, float f, float f2) {
        if (view instanceof ra4) {
            ra4 ra4Var = (ra4) view;
            ka4 ka4Var = ra4Var.y;
            if (ra4Var.S > 0.0f && ka4Var.getVisibility() == 0 && f2 >= ka4Var.getTop() && f2 <= ka4Var.getBottom()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void O1() {
        int childCount;
        View view;
        float top;
        float f;
        ep7 ep7Var = this.v3;
        boolean z0 = ep7Var.z0();
        if ((!z0 && !this.s3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!z0) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.s3 = false;
            return;
        }
        yo7 yo7Var = ep7Var.X[this.n3];
        if (yo7Var != null && yo7Var.c) {
            view = this.f3.m(yo7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (yo7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += ep7.w0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= ep7.w0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.s3 = true;
    }

    public final void P1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (xd6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z2 = xd6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            F(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.o3) {
                float M = hl.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = se4.A(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.p3) {
                    this.p3 = z;
                    if (z) {
                        this.v3.v0();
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

    public final boolean Q1(a77 a77Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        ep7 ep7Var = this.v3;
        pb4 pb4Var = ep7Var.a0;
        boolean z3 = clickableSpan instanceof hcc;
        if (z3) {
            user = ep7Var.getMessagesController().X1(Utilities.A(((hcc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof qp4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && n01.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = tpe.b(str, z);
        if (b != null && pb4Var.b != null && str.equals(ep7Var.b0) && SystemClock.uptimeMillis() - pb4Var.c < 1000) {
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
            jb4 p0 = ep7Var.p0(this.n3, a77Var, str2, b);
            if (equals) {
                str3 = n01.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            ep7Var.i0(p0, false, str3);
            ep7Var.b0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            ep7Var.getMessagesController().I3(user, null, ep7Var, 0);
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
        if (z || !(view instanceof ra4) || !((ra4) view).o0) {
            if (!z && (view instanceof ca4) && ((ca4) view).P) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof ra4) {
            ((ra4) view).r();
        } else if (view instanceof ca4) {
            ((ca4) view).p();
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
        P1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        O1();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o3) {
            P1(motionEvent);
            return true;
        }
        if (motionEvent.getActionMasked() != 0) {
            P1(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
