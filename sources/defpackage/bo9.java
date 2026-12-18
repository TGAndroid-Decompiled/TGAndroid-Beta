package defpackage;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;
public final class bo9 implements Runnable {
    public int a;
    public int b;
    public OverScroller c;
    public Interpolator d;
    public boolean e;
    public boolean f;
    public final RecyclerView h;

    public bo9(RecyclerView recyclerView) {
        this.h = recyclerView;
        sk3 sk3Var = RecyclerView.V0;
        this.d = sk3Var;
        this.e = false;
        this.f = false;
        this.c = new OverScroller(recyclerView.getContext(), sk3Var);
    }

    public final void a() {
        if (this.e) {
            this.f = true;
            return;
        }
        RecyclerView recyclerView = this.h;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = c2d.a;
        recyclerView.postOnAnimation(this);
    }

    public final void b(int i, int i2, int i3, Interpolator interpolator) {
        boolean z;
        int height;
        RecyclerView recyclerView = this.h;
        if (i3 == Integer.MIN_VALUE) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            if (abs > abs2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                height = recyclerView.getWidth();
            } else {
                height = recyclerView.getHeight();
            }
            float f = height;
            if (!z) {
                abs = abs2;
            }
            i3 = Math.min((int) (((abs / f) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.V0;
        }
        if (this.d != interpolator) {
            this.d = interpolator;
            this.c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.b = 0;
        this.a = 0;
        recyclerView.setScrollState(2);
        this.c.startScroll(0, 0, i, i2, i4);
        a();
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean awakenScrollBars;
        boolean z;
        boolean z2;
        boolean z3;
        int i5;
        RecyclerView recyclerView = this.h;
        int[] iArr = recyclerView.N0;
        if (recyclerView.y == null) {
            recyclerView.S0 = true;
            recyclerView.removeCallbacks(this);
            this.c.abortAnimation();
            return;
        }
        this.f = false;
        this.e = true;
        recyclerView.s();
        OverScroller overScroller = this.c;
        recyclerView.T0 = true;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.a;
            int i7 = currY - this.b;
            this.a = currX;
            this.b = currY;
            int[] iArr2 = recyclerView.N0;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.y(i6, i7, 1, iArr2, null)) {
                i = i6 - iArr[0];
                i2 = i7 - iArr[1];
            } else {
                i = i6;
                i2 = i7;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.r(i, i2);
            }
            if (recyclerView.x != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.A0(i, i2, iArr);
                i3 = iArr[0];
                i4 = iArr[1];
                i -= i3;
                i2 -= i4;
                yn9 yn9Var = recyclerView.y.e;
                if (yn9Var != null && !yn9Var.d && yn9Var.e) {
                    int b = recyclerView.y0.b();
                    if (b == 0) {
                        yn9Var.h();
                    } else if (yn9Var.a >= b) {
                        yn9Var.a = b - 1;
                        yn9Var.c(i3, i4);
                    } else {
                        yn9Var.c(i3, i4);
                    }
                }
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.H.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.N0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.z(i3, i4, i, i2, null, 1, iArr3);
            int i8 = i - iArr[0];
            int i9 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.A(i3, i4);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            if (overScroller.getCurrX() == overScroller.getFinalX()) {
                z = true;
            } else {
                z = false;
            }
            if (overScroller.getCurrY() == overScroller.getFinalY()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!overScroller.isFinished() && ((!z && i8 == 0) || (!z2 && i9 == 0))) {
                z3 = false;
            } else {
                z3 = true;
            }
            yn9 yn9Var2 = recyclerView.y.e;
            if ((yn9Var2 == null || !yn9Var2.d) && z3) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i8 < 0) {
                        i5 = -currVelocity;
                    } else if (i8 > 0) {
                        i5 = currVelocity;
                    } else {
                        i5 = 0;
                    }
                    if (i9 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i9 <= 0) {
                        currVelocity = 0;
                    }
                    Integer num = recyclerView.M0;
                    if (num == null || num.intValue() != 0) {
                        if (i5 < 0) {
                            recyclerView.C();
                            if (recyclerView.c0.isFinished()) {
                                recyclerView.c0.onAbsorb(-i5);
                            }
                        } else if (i5 > 0) {
                            recyclerView.D();
                            if (recyclerView.e0.isFinished()) {
                                recyclerView.e0.onAbsorb(i5);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.E();
                            if (recyclerView.d0.isFinished()) {
                                recyclerView.d0.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.B();
                            if (recyclerView.f0.isFinished()) {
                                recyclerView.f0.onAbsorb(currVelocity);
                            }
                        }
                        if (i5 != 0 || currVelocity != 0) {
                            WeakHashMap weakHashMap = c2d.a;
                            recyclerView.postInvalidateOnAnimation();
                        }
                    }
                }
                ro roVar = recyclerView.x0;
                int[] iArr4 = roVar.b;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                roVar.e = 0;
            } else {
                a();
                w25 w25Var = recyclerView.w0;
                if (w25Var != null) {
                    w25Var.a(recyclerView, i3, i4);
                }
            }
        }
        recyclerView.T0 = false;
        yn9 yn9Var3 = recyclerView.y.e;
        if (yn9Var3 != null && yn9Var3.d) {
            yn9Var3.c(0, 0);
        }
        this.e = false;
        if (this.f) {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = c2d.a;
            recyclerView.postOnAnimation(this);
            return;
        }
        recyclerView.setScrollState(0);
        recyclerView.H0(1);
    }
}
