package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
public class cy5 extends bc9 implements ec9 {
    public int I;
    public int K;
    public RecyclerView L;
    public VelocityTracker N;
    public ArrayList O;
    public ArrayList P;
    public lh3 R;
    public ay5 S;
    public Rect U;
    public long V;
    public float d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public final zx5 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public rc9 c = null;
    public int x = -1;
    public byte H = 0;
    public final ArrayList J = new ArrayList();
    public final bt3 M = new bt3(this, (byte) 22);
    public View Q = null;
    public final xx5 T = new xx5(this);

    public cy5(zx5 zx5Var) {
        this.y = zx5Var;
    }

    public static boolean o(View view, float f, float f2, float f3, float f4) {
        if (f >= f3 && f <= f3 + view.getWidth() && f2 >= f4 && f2 <= f4 + view.getHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(View view) {
        if (view == this.Q) {
            this.Q = null;
        }
        rc9 W = this.L.W(view);
        if (W != null) {
            rc9 rc9Var = this.c;
            if (rc9Var != null && W == rc9Var) {
                q(null, 0);
                return;
            }
            l(W, false);
            if (this.a.remove(W.a)) {
                this.y.a(this.L, W);
            }
        }
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        rect.setEmpty();
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            n(fArr);
            float f3 = fArr[0];
            f = fArr[1];
            f2 = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        rc9 rc9Var = this.c;
        byte b = this.H;
        zx5 zx5Var = this.y;
        zx5Var.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            yx5 yx5Var = (yx5) arrayList.get(i);
            rc9 rc9Var2 = yx5Var.e;
            float f4 = yx5Var.a;
            float f5 = yx5Var.c;
            if (f4 == f5) {
                yx5Var.r = rc9Var2.a.getTranslationX();
            } else {
                yx5Var.r = of4.A(f5, f4, yx5Var.y, f4);
            }
            float f6 = yx5Var.b;
            float f7 = yx5Var.d;
            if (f6 == f7) {
                yx5Var.s = rc9Var2.a.getTranslationY();
            } else {
                yx5Var.s = of4.A(f7, f6, yx5Var.y, f6);
            }
            int save = canvas.save();
            rc9 rc9Var3 = yx5Var.e;
            float f8 = yx5Var.r;
            float f9 = yx5Var.s;
            byte b2 = yx5Var.f;
            zx5 zx5Var2 = zx5Var;
            zx5Var2.n(canvas, recyclerView, rc9Var3, f8, f9, b2, false);
            canvas.restoreToCount(save);
            i++;
            zx5Var = zx5Var2;
        }
        zx5 zx5Var3 = zx5Var;
        if (rc9Var != null) {
            int save2 = canvas.save();
            zx5Var3.n(canvas, recyclerView, rc9Var, f2, f, b, true);
            canvas.restoreToCount(save2);
        }
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            n(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        rc9 rc9Var = this.c;
        this.y.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            int save = canvas.save();
            View view = ((yx5) arrayList.get(i)).e.a;
            canvas.restoreToCount(save);
        }
        if (rc9Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            yx5 yx5Var = (yx5) arrayList.get(i2);
            if (yx5Var.x) {
                if (!yx5Var.n) {
                    arrayList.remove(i2);
                }
            } else {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final void h(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.L;
        if (recyclerView2 != recyclerView) {
            xx5 xx5Var = this.T;
            if (recyclerView2 != null) {
                recyclerView2.v0(this);
                RecyclerView recyclerView3 = this.L;
                recyclerView3.I.remove(xx5Var);
                if (recyclerView3.J == xx5Var) {
                    recyclerView3.J = null;
                }
                ArrayList arrayList = this.L.T;
                if (arrayList != null) {
                    arrayList.remove(this);
                }
                ArrayList arrayList2 = this.J;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.y.a(this.L, ((yx5) arrayList2.get(0)).e);
                }
                arrayList2.clear();
                this.Q = null;
                VelocityTracker velocityTracker = this.N;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.N = null;
                }
                ay5 ay5Var = this.S;
                if (ay5Var != null) {
                    ay5Var.a = false;
                    this.S = null;
                }
                if (this.R != null) {
                    this.R = null;
                }
            }
            this.L = recyclerView;
            if (recyclerView != null) {
                recyclerView.getResources();
                this.f = pm.M(120.0f);
                this.h = pm.M(800.0f);
                this.K = ViewConfiguration.get(this.L.getContext()).getScaledTouchSlop();
                this.L.i(this);
                this.L.k(xx5Var);
                this.L.j(this);
                this.S = new ay5(this);
                this.R = new lh3(this.L.getContext(), this.S);
            }
        }
    }

    public final int i(rc9 rc9Var, int i) {
        int i2;
        if ((i & 12) != 0) {
            int i3 = 4;
            if (this.n > 0.0f) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            VelocityTracker velocityTracker = this.N;
            zx5 zx5Var = this.y;
            if (velocityTracker != null && this.x > -1) {
                velocityTracker.computeCurrentVelocity(1000, zx5Var.i(this.h));
                float xVelocity = this.N.getXVelocity(this.x);
                float yVelocity = this.N.getYVelocity(this.x);
                if (xVelocity > 0.0f) {
                    i3 = 8;
                }
                float abs = Math.abs(xVelocity);
                if ((i3 & i) != 0 && i2 == i3 && abs >= zx5Var.g(this.f) && abs > Math.abs(yVelocity)) {
                    return i3;
                }
            }
            float h = zx5Var.h() * this.L.getWidth();
            if ((i & i2) != 0 && Math.abs(this.n) > h) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    public final void j(int i, int i2, MotionEvent motionEvent) {
        View m;
        if (this.c == null && i == 2 && this.H != 2) {
            zx5 zx5Var = this.y;
            if (zx5Var.k() && this.L.getScrollState() != 1) {
                cc9 layoutManager = this.L.getLayoutManager();
                int i3 = this.x;
                rc9 rc9Var = null;
                if (i3 != -1) {
                    int findPointerIndex = motionEvent.findPointerIndex(i3);
                    float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.d);
                    float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.e);
                    float f = this.K;
                    if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.d()) && ((abs2 <= abs || !layoutManager.e()) && (m = m(motionEvent)) != null))) {
                        rc9Var = this.L.W(m);
                    }
                }
                if (rc9Var != null) {
                    RecyclerView recyclerView = this.L;
                    int f2 = zx5Var.f(recyclerView, rc9Var);
                    WeakHashMap weakHashMap = fqf.a;
                    int b = (zx5Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
                    if (b != 0) {
                        float x = motionEvent.getX(i2);
                        float y = motionEvent.getY(i2);
                        float f3 = x - this.d;
                        float f4 = y - this.e;
                        float abs3 = Math.abs(f3);
                        float abs4 = Math.abs(f4);
                        float f5 = this.K;
                        if (abs3 >= f5 || abs4 >= f5) {
                            if (abs3 > abs4) {
                                if (f3 >= 0.0f || (b & 4) != 0) {
                                    if (f3 > 0.0f && (b & 8) == 0) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else if (f4 >= 0.0f || (b & 1) != 0) {
                                if (f4 > 0.0f && (b & 2) == 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                            this.r = 0.0f;
                            this.n = 0.0f;
                            this.x = motionEvent.getPointerId(0);
                            q(rc9Var, 1);
                        }
                    }
                }
            }
        }
    }

    public final int k(rc9 rc9Var, int i) {
        int i2;
        if ((i & 3) != 0) {
            int i3 = 1;
            if (this.r > 0.0f) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            VelocityTracker velocityTracker = this.N;
            zx5 zx5Var = this.y;
            if (velocityTracker != null && this.x > -1) {
                velocityTracker.computeCurrentVelocity(1000, zx5Var.i(this.h));
                float xVelocity = this.N.getXVelocity(this.x);
                float yVelocity = this.N.getYVelocity(this.x);
                if (yVelocity > 0.0f) {
                    i3 = 2;
                }
                float abs = Math.abs(yVelocity);
                if ((i3 & i) != 0 && i3 == i2 && abs >= zx5Var.g(this.f) && abs > Math.abs(xVelocity)) {
                    return i3;
                }
            }
            float h = zx5Var.h() * this.L.getHeight();
            if ((i & i2) != 0 && Math.abs(this.r) > h) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    public final void l(rc9 rc9Var, boolean z) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yx5 yx5Var = (yx5) arrayList.get(size);
            if (yx5Var.e == rc9Var) {
                yx5Var.w |= z;
                if (!yx5Var.x) {
                    yx5Var.h.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        rc9 rc9Var = this.c;
        if (rc9Var != null) {
            View view = rc9Var.a;
            if (o(view, x, y, this.s + this.n, this.w + this.r)) {
                return view;
            }
        }
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yx5 yx5Var = (yx5) arrayList.get(size);
            View view2 = yx5Var.e.a;
            if (o(view2, x, y, yx5Var.r, yx5Var.s)) {
                return view2;
            }
        }
        return this.L.H(x, y);
    }

    public final void n(float[] fArr) {
        if ((this.I & 12) != 0) {
            fArr[0] = (this.s + this.n) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.I & 3) != 0) {
            fArr[1] = (this.w + this.r) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public final void p(rc9 rc9Var) {
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        View view;
        int i;
        int i2;
        if (!this.L.isLayoutRequested() && this.H == 2) {
            zx5 zx5Var = this.y;
            zx5Var.getClass();
            int i3 = (int) (this.s + this.n);
            int i4 = (int) (this.w + this.r);
            View view2 = rc9Var.a;
            if (Math.abs(i4 - view2.getTop()) >= view2.getHeight() * 0.5f || Math.abs(i3 - view2.getLeft()) >= view2.getWidth() * 0.5f) {
                ArrayList arrayList = this.O;
                if (arrayList == null) {
                    this.O = new ArrayList();
                    this.P = new ArrayList();
                } else {
                    arrayList.clear();
                    this.P.clear();
                }
                int round = Math.round(this.s + this.n);
                int round2 = Math.round(this.w + this.r);
                int width = view2.getWidth() + round;
                int height = view2.getHeight() + round2;
                int i5 = (round + width) / 2;
                int i6 = (round2 + height) / 2;
                cc9 layoutManager = this.L.getLayoutManager();
                int r = layoutManager.r();
                int i7 = 0;
                while (i7 < r) {
                    View q = layoutManager.q(i7);
                    int i8 = i7;
                    if (q == view2 || q.getBottom() < round2 || q.getTop() > height || q.getRight() < round || q.getLeft() > width) {
                        view = view2;
                        i = i3;
                        i2 = i4;
                    } else {
                        rc9 W = this.L.W(q);
                        int abs5 = Math.abs(i5 - ((q.getRight() + q.getLeft()) / 2));
                        int abs6 = Math.abs(i6 - ((q.getBottom() + q.getTop()) / 2));
                        int i9 = (abs6 * abs6) + (abs5 * abs5);
                        view = view2;
                        int size = this.O.size();
                        i = i3;
                        i2 = i4;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < size) {
                            int i12 = size;
                            if (i9 <= ((Integer) this.P.get(i10)).intValue()) {
                                break;
                            }
                            i11++;
                            i10++;
                            size = i12;
                        }
                        this.O.add(i11, W);
                        this.P.add(i11, Integer.valueOf(i9));
                    }
                    i7 = i8 + 1;
                    view2 = view;
                    i3 = i;
                    i4 = i2;
                }
                View view3 = view2;
                int i13 = i3;
                int i14 = i4;
                ArrayList arrayList2 = this.O;
                if (arrayList2.size() != 0) {
                    int width2 = view3.getWidth() + i13;
                    int height2 = view3.getHeight() + i14;
                    int left2 = i13 - view3.getLeft();
                    int top2 = i14 - view3.getTop();
                    int size2 = arrayList2.size();
                    rc9 rc9Var2 = null;
                    int i15 = -1;
                    for (int i16 = 0; i16 < size2; i16++) {
                        rc9 rc9Var3 = (rc9) arrayList2.get(i16);
                        if (left2 > 0 && (right = rc9Var3.a.getRight() - width2) < 0 && rc9Var3.a.getRight() > view3.getRight() && (abs4 = Math.abs(right)) > i15) {
                            rc9Var2 = rc9Var3;
                            i15 = abs4;
                        }
                        if (left2 < 0 && (left = rc9Var3.a.getLeft() - i13) > 0 && rc9Var3.a.getLeft() < view3.getLeft() && (abs3 = Math.abs(left)) > i15) {
                            rc9Var2 = rc9Var3;
                            i15 = abs3;
                        }
                        if (top2 < 0 && (top = rc9Var3.a.getTop() - i14) > 0 && rc9Var3.a.getTop() < view3.getTop() && (abs2 = Math.abs(top)) > i15) {
                            rc9Var2 = rc9Var3;
                            i15 = abs2;
                        }
                        if (top2 > 0 && (bottom = rc9Var3.a.getBottom() - height2) < 0 && rc9Var3.a.getBottom() > view3.getBottom() && (abs = Math.abs(bottom)) > i15) {
                            rc9Var2 = rc9Var3;
                            i15 = abs;
                        }
                    }
                    if (rc9Var2 == null) {
                        this.O.clear();
                        this.P.clear();
                        return;
                    }
                    int b = rc9Var2.b();
                    rc9Var.b();
                    if (zx5Var.o(this.L, rc9Var, rc9Var2)) {
                        this.y.p(this.L, rc9Var, rc9Var2, b, i13, i14);
                    }
                }
            }
        }
    }

    public final void q(defpackage.rc9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy5.q(rc9, int):void");
    }

    public boolean r() {
        return false;
    }

    public final void s(rc9 rc9Var) {
        RecyclerView recyclerView = this.L;
        zx5 zx5Var = this.y;
        int f = zx5Var.f(recyclerView, rc9Var);
        WeakHashMap weakHashMap = fqf.a;
        if ((zx5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
            if (rc9Var.a.getParent() != this.L) {
                Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
                return;
            }
            VelocityTracker velocityTracker = this.N;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.N = VelocityTracker.obtain();
            this.r = 0.0f;
            this.n = 0.0f;
            q(rc9Var, 2);
            return;
        }
        Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
    }

    public final void t(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.d;
        this.n = f;
        this.r = y - this.e;
        if ((i & 4) == 0) {
            f = Math.max(0.0f, f);
            this.n = f;
        }
        if ((i & 8) == 0) {
            this.n = Math.min(0.0f, f);
        }
        if ((i & 1) == 0) {
            this.r = Math.max(0.0f, this.r);
        }
        if ((i & 2) == 0) {
            this.r = Math.min(0.0f, this.r);
        }
    }

    @Override
    public final void c(View view) {
    }
}
