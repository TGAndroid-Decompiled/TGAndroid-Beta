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
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class vn7 extends hcc implements ia4 {
    public static final int u3 = 0;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final go7 q3;
    public boolean r3;
    public boolean s3;
    public final zn7 t3;

    public vn7(zn7 zn7Var, Context context, int i, f fVar, af afVar, vg vgVar) {
        super(context, zn7.Z(zn7Var), zn7.a0(zn7Var), false, fVar, afVar, vgVar, zn7.b0(zn7Var));
        this.t3 = zn7Var;
        this.q3 = new go7(zn7Var, zn7.c0(zn7Var), new gn6(this, (byte) 19));
        this.n3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override
    public final boolean K0(View view, float f, float f2) {
        if (view instanceof la4) {
            la4 la4Var = (la4) view;
            ea4 ea4Var = la4Var.y;
            if (la4Var.S > 0.0f && ea4Var.getVisibility() == 0 && f2 >= ea4Var.getTop() && f2 <= ea4Var.getBottom()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void O1() {
        boolean z;
        int childCount;
        View view;
        float top;
        float f;
        zn7 zn7Var = this.t3;
        if (!zn7Var.U.b()) {
            Iterator it = zn7Var.V.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((xn7) it.next()).b()) {
                        break;
                    }
                } else {
                    for (xn7 xn7Var : zn7Var.W.values()) {
                        if (xn7Var.b()) {
                        }
                    }
                    z = false;
                }
            }
            z = true;
        } else {
            z = true;
        }
        if ((!z && !this.s3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!z) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.s3 = false;
            return;
        }
        tn7 tn7Var = zn7Var.X[this.n3];
        if (tn7Var != null && tn7Var.c) {
            view = this.f3.m(tn7Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (tn7Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += zn7.s0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= zn7.s0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.s3 = true;
    }

    public final void P1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (sc6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.o3 = false;
            getWidth();
            boolean z2 = sc6.a0;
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
                    max = me4.A(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.p3) {
                    this.p3 = z;
                    if (z) {
                        try {
                            View view = this.t3.fragmentView;
                            if (view != null) {
                                view.performHapticFeedback(3, 2);
                            }
                        } catch (Exception unused) {
                        }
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

    public final boolean Q1(y57 y57Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        zn7 zn7Var = this.t3;
        jb4 jb4Var = zn7Var.a0;
        boolean z3 = clickableSpan instanceof abc;
        if (z3) {
            user = zn7Var.getMessagesController().X1(Utilities.A(((abc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof lp4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && n01.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = sne.b(str, z);
        if (b != null && jb4Var.b != null && str.equals(zn7Var.b0) && SystemClock.uptimeMillis() - jb4Var.c < 1000) {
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
            db4 m0 = zn7Var.m0(this.n3, y57Var, str2, b);
            if (equals) {
                str3 = n01.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            zn7Var.g0(m0, false, str3);
            zn7Var.b0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            zn7Var.getMessagesController().I3(user, null, zn7Var, 0);
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.r3 && (view instanceof la4) && ((la4) view).n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void i0(View view) {
        super.i0(view);
        if (view instanceof la4) {
            ((la4) view).s();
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
