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
public class n16 extends mh9 implements ph9 {
    public int I;
    public int K;
    public RecyclerView L;
    public VelocityTracker N;
    public ArrayList O;
    public ArrayList P;
    public cf3 R;
    public l16 S;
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
    public final k16 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public ci9 c = null;
    public int x = -1;
    public byte H = 0;
    public final ArrayList J = new ArrayList();
    public final ru3 M = new ru3(this, (byte) 22);
    public View Q = null;
    public final i16 T = new i16(this);

    public n16(k16 k16Var) {
        this.y = k16Var;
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
        ci9 W = this.L.W(view);
        if (W != null) {
            ci9 ci9Var = this.c;
            if (ci9Var != null && W == ci9Var) {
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
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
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
        ci9 ci9Var = this.c;
        byte b = this.H;
        k16 k16Var = this.y;
        k16Var.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            j16 j16Var = (j16) arrayList.get(i);
            ci9 ci9Var2 = j16Var.e;
            float f4 = j16Var.a;
            float f5 = j16Var.c;
            if (f4 == f5) {
                j16Var.r = ci9Var2.a.getTranslationX();
            } else {
                j16Var.r = sh4.z(f5, f4, j16Var.y, f4);
            }
            float f6 = j16Var.b;
            float f7 = j16Var.d;
            if (f6 == f7) {
                j16Var.s = ci9Var2.a.getTranslationY();
            } else {
                j16Var.s = sh4.z(f7, f6, j16Var.y, f6);
            }
            int save = canvas.save();
            ci9 ci9Var3 = j16Var.e;
            float f8 = j16Var.r;
            float f9 = j16Var.s;
            byte b2 = j16Var.f;
            k16 k16Var2 = k16Var;
            k16Var2.n(canvas, recyclerView, ci9Var3, f8, f9, b2, false);
            canvas.restoreToCount(save);
            i++;
            k16Var = k16Var2;
        }
        k16 k16Var3 = k16Var;
        if (ci9Var != null) {
            int save2 = canvas.save();
            k16Var3.n(canvas, recyclerView, ci9Var, f2, f, b, true);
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
        ci9 ci9Var = this.c;
        this.y.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            int save = canvas.save();
            View view = ((j16) arrayList.get(i)).e.a;
            canvas.restoreToCount(save);
        }
        if (ci9Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            j16 j16Var = (j16) arrayList.get(i2);
            if (j16Var.x) {
                if (!j16Var.n) {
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
            i16 i16Var = this.T;
            if (recyclerView2 != null) {
                recyclerView2.v0(this);
                RecyclerView recyclerView3 = this.L;
                recyclerView3.I.remove(i16Var);
                if (recyclerView3.J == i16Var) {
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
                    this.y.a(this.L, ((j16) arrayList2.get(0)).e);
                }
                arrayList2.clear();
                this.Q = null;
                VelocityTracker velocityTracker = this.N;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.N = null;
                }
                l16 l16Var = this.S;
                if (l16Var != null) {
                    l16Var.a = false;
                    this.S = null;
                }
                if (this.R != null) {
                    this.R = null;
                }
            }
            this.L = recyclerView;
            if (recyclerView != null) {
                recyclerView.getResources();
                this.f = nm.M(120.0f);
                this.h = nm.M(800.0f);
                this.K = ViewConfiguration.get(this.L.getContext()).getScaledTouchSlop();
                this.L.i(this);
                this.L.k(i16Var);
                this.L.j(this);
                this.S = new l16(this);
                this.R = new cf3(this.L.getContext(), this.S);
            }
        }
    }

    public final int i(ci9 ci9Var, int i) {
        int i2;
        if ((i & 12) != 0) {
            int i3 = 4;
            if (this.n > 0.0f) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            VelocityTracker velocityTracker = this.N;
            k16 k16Var = this.y;
            if (velocityTracker != null && this.x > -1) {
                velocityTracker.computeCurrentVelocity(1000, k16Var.i(this.h));
                float xVelocity = this.N.getXVelocity(this.x);
                float yVelocity = this.N.getYVelocity(this.x);
                if (xVelocity > 0.0f) {
                    i3 = 8;
                }
                float abs = Math.abs(xVelocity);
                if ((i3 & i) != 0 && i2 == i3 && abs >= k16Var.g(this.f) && abs > Math.abs(yVelocity)) {
                    return i3;
                }
            }
            float h = k16Var.h() * this.L.getWidth();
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
            k16 k16Var = this.y;
            if (k16Var.k() && this.L.getScrollState() != 1) {
                nh9 layoutManager = this.L.getLayoutManager();
                int i3 = this.x;
                ci9 ci9Var = null;
                if (i3 != -1) {
                    int findPointerIndex = motionEvent.findPointerIndex(i3);
                    float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.d);
                    float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.e);
                    float f = this.K;
                    if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.d()) && ((abs2 <= abs || !layoutManager.e()) && (m = m(motionEvent)) != null))) {
                        ci9Var = this.L.W(m);
                    }
                }
                if (ci9Var != null) {
                    RecyclerView recyclerView = this.L;
                    int f2 = k16Var.f(recyclerView, ci9Var);
                    WeakHashMap weakHashMap = cif.a;
                    int b = (k16Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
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
                            q(ci9Var, 1);
                        }
                    }
                }
            }
        }
    }

    public final int k(ci9 ci9Var, int i) {
        int i2;
        if ((i & 3) != 0) {
            int i3 = 1;
            if (this.r > 0.0f) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            VelocityTracker velocityTracker = this.N;
            k16 k16Var = this.y;
            if (velocityTracker != null && this.x > -1) {
                velocityTracker.computeCurrentVelocity(1000, k16Var.i(this.h));
                float xVelocity = this.N.getXVelocity(this.x);
                float yVelocity = this.N.getYVelocity(this.x);
                if (yVelocity > 0.0f) {
                    i3 = 2;
                }
                float abs = Math.abs(yVelocity);
                if ((i3 & i) != 0 && i3 == i2 && abs >= k16Var.g(this.f) && abs > Math.abs(xVelocity)) {
                    return i3;
                }
            }
            float h = k16Var.h() * this.L.getHeight();
            if ((i & i2) != 0 && Math.abs(this.r) > h) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    public final void l(ci9 ci9Var, boolean z) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            j16 j16Var = (j16) arrayList.get(size);
            if (j16Var.e == ci9Var) {
                j16Var.w |= z;
                if (!j16Var.x) {
                    j16Var.h.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ci9 ci9Var = this.c;
        if (ci9Var != null) {
            View view = ci9Var.a;
            if (o(view, x, y, this.s + this.n, this.w + this.r)) {
                return view;
            }
        }
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            j16 j16Var = (j16) arrayList.get(size);
            View view2 = j16Var.e.a;
            if (o(view2, x, y, j16Var.r, j16Var.s)) {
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

    public final void p(ci9 ci9Var) {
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
            k16 k16Var = this.y;
            k16Var.getClass();
            int i3 = (int) (this.s + this.n);
            int i4 = (int) (this.w + this.r);
            View view2 = ci9Var.a;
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
                nh9 layoutManager = this.L.getLayoutManager();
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
                        ci9 W = this.L.W(q);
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
                    ci9 ci9Var2 = null;
                    int i15 = -1;
                    for (int i16 = 0; i16 < size2; i16++) {
                        ci9 ci9Var3 = (ci9) arrayList2.get(i16);
                        if (left2 > 0 && (right = ci9Var3.a.getRight() - width2) < 0 && ci9Var3.a.getRight() > view3.getRight() && (abs4 = Math.abs(right)) > i15) {
                            ci9Var2 = ci9Var3;
                            i15 = abs4;
                        }
                        if (left2 < 0 && (left = ci9Var3.a.getLeft() - i13) > 0 && ci9Var3.a.getLeft() < view3.getLeft() && (abs3 = Math.abs(left)) > i15) {
                            ci9Var2 = ci9Var3;
                            i15 = abs3;
                        }
                        if (top2 < 0 && (top = ci9Var3.a.getTop() - i14) > 0 && ci9Var3.a.getTop() < view3.getTop() && (abs2 = Math.abs(top)) > i15) {
                            ci9Var2 = ci9Var3;
                            i15 = abs2;
                        }
                        if (top2 > 0 && (bottom = ci9Var3.a.getBottom() - height2) < 0 && ci9Var3.a.getBottom() > view3.getBottom() && (abs = Math.abs(bottom)) > i15) {
                            ci9Var2 = ci9Var3;
                            i15 = abs;
                        }
                    }
                    if (ci9Var2 == null) {
                        this.O.clear();
                        this.P.clear();
                        return;
                    }
                    int b = ci9Var2.b();
                    ci9Var.b();
                    if (k16Var.o(this.L, ci9Var, ci9Var2)) {
                        this.y.p(this.L, ci9Var, ci9Var2, b, i13, i14);
                    }
                }
            }
        }
    }

    public final void q(defpackage.ci9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n16.q(ci9, int):void");
    }

    public boolean r() {
        return false;
    }

    public final void s(ci9 ci9Var) {
        RecyclerView recyclerView = this.L;
        k16 k16Var = this.y;
        int f = k16Var.f(recyclerView, ci9Var);
        WeakHashMap weakHashMap = cif.a;
        if ((k16Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
            if (ci9Var.a.getParent() != this.L) {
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
            q(ci9Var, 2);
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
