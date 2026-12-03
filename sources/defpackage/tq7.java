package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class tq7 extends qfc implements ec4, qb4 {
    public static final int w3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final gr7 q3;
    public boolean r3;
    public boolean s3;
    public boolean t3;
    public boolean u3;
    public final xq7 v3;

    public tq7(xq7 xq7Var, Context context, int i, f fVar, kf kfVar, eh ehVar) {
        super(context, xq7.b0(xq7Var), xq7.c0(xq7Var), false, fVar, kfVar, ehVar, xq7.d0(xq7Var));
        this.v3 = xq7Var;
        this.q3 = new gr7(xq7Var, xq7.e0(xq7Var), new bq6(this, (byte) 18));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        sq7 sq7Var = new sq7(this, i);
        this.f3 = sq7Var;
        setLayoutManager(sq7Var);
    }

    @Override
    public final boolean L0(View view, float f, float f2) {
        if (view instanceof hc4) {
            hc4 hc4Var = (hc4) view;
            ac4 ac4Var = hc4Var.E;
            if (hc4Var.T > 0.0f && ac4Var.getVisibility() == 0 && f2 >= ac4Var.getTop() && f2 <= ac4Var.getBottom()) {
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
        xq7 xq7Var = this.v3;
        boolean H0 = xq7Var.H0();
        if ((!H0 && !this.s3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!H0) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.s3 = false;
            return;
        }
        qq7 qq7Var = xq7Var.Y[this.n3];
        if (qq7Var != null && qq7Var.c) {
            view = this.f3.m(qq7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (qq7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += xq7.D0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= xq7.D0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.s3 = true;
    }

    public final void T1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (qf6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z2 = qf6.a0;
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
                    max = en4.z(max, M, 0.3f, M);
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

    public final boolean U1(u87 u87Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        xq7 xq7Var = this.v3;
        gd4 gd4Var = xq7Var.b0;
        boolean z3 = clickableSpan instanceof jec;
        if (z3) {
            user = xq7Var.getMessagesController().X1(Utilities.A(((jec) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof hr4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && l11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = xre.b(str, z);
        if (b != null && gd4Var.b != null && str.equals(xq7Var.c0) && SystemClock.uptimeMillis() - gd4Var.c < 1000) {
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
            zc4 t0 = xq7Var.t0(this.n3, u87Var, str2, b);
            if (equals) {
                str3 = l11.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            xq7Var.j0(t0, false, str3);
            xq7Var.c0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            xq7Var.getMessagesController().J3(user, null, xq7Var, 0);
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
        if (z || !(view instanceof hc4) || !((hc4) view).r0) {
            if (!z && (view instanceof sb4) && ((sb4) view).P) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof hc4) {
            hc4 hc4Var = (hc4) view;
            if (hc4Var.g0 != mka.R0) {
                u87 u87Var = hc4Var.K;
                if (u87Var != null) {
                    hc4Var.r(u87Var, hc4Var.L);
                } else {
                    hc4Var.a();
                }
            }
            hc4Var.u();
        } else if (view instanceof sb4) {
            ((sb4) view).p();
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
        T1(motionEvent);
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
            fg0 fg0Var = this.C1;
            if (fg0Var != null) {
                fg0Var.setBounds(rect);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o3) {
            T1(motionEvent);
            return true;
        }
        if (motionEvent.getActionMasked() != 0) {
            T1(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
