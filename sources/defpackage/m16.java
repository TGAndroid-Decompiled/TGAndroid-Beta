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
public class m16 extends uf9 implements xf9 {
    public int I;
    public int K;
    public RecyclerView L;
    public VelocityTracker N;
    public ArrayList O;
    public ArrayList P;
    public bf3 R;
    public k16 S;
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
    public final j16 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public kg9 c = null;
    public int x = -1;
    public byte H = 0;
    public final ArrayList J = new ArrayList();
    public final qu3 M = new qu3(this, (byte) 22);
    public View Q = null;
    public final h16 T = new h16(this);

    public m16(j16 j16Var) {
        this.y = j16Var;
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
        kg9 W = this.L.W(view);
        if (W != null) {
            kg9 kg9Var = this.c;
            if (kg9Var != null && W == kg9Var) {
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
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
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
        kg9 kg9Var = this.c;
        byte b = this.H;
        j16 j16Var = this.y;
        j16Var.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            i16 i16Var = (i16) arrayList.get(i);
            kg9 kg9Var2 = i16Var.e;
            float f4 = i16Var.a;
            float f5 = i16Var.c;
            if (f4 == f5) {
                i16Var.r = kg9Var2.a.getTranslationX();
            } else {
                i16Var.r = rh4.z(f5, f4, i16Var.y, f4);
            }
            float f6 = i16Var.b;
            float f7 = i16Var.d;
            if (f6 == f7) {
                i16Var.s = kg9Var2.a.getTranslationY();
            } else {
                i16Var.s = rh4.z(f7, f6, i16Var.y, f6);
            }
            int save = canvas.save();
            kg9 kg9Var3 = i16Var.e;
            float f8 = i16Var.r;
            float f9 = i16Var.s;
            byte b2 = i16Var.f;
            j16 j16Var2 = j16Var;
            j16Var2.n(canvas, recyclerView, kg9Var3, f8, f9, b2, false);
            canvas.restoreToCount(save);
            i++;
            j16Var = j16Var2;
        }
        j16 j16Var3 = j16Var;
        if (kg9Var != null) {
            int save2 = canvas.save();
            j16Var3.n(canvas, recyclerView, kg9Var, f2, f, b, true);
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
        kg9 kg9Var = this.c;
        this.y.getClass();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            int save = canvas.save();
            View view = ((i16) arrayList.get(i)).e.a;
            canvas.restoreToCount(save);
        }
        if (kg9Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            i16 i16Var = (i16) arrayList.get(i2);
            if (i16Var.x) {
                if (!i16Var.n) {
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
            h16 h16Var = this.T;
            if (recyclerView2 != null) {
                recyclerView2.v0(this);
                RecyclerView recyclerView3 = this.L;
                recyclerView3.I.remove(h16Var);
                if (recyclerView3.J == h16Var) {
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
                    this.y.a(this.L, ((i16) arrayList2.get(0)).e);
                }
                arrayList2.clear();
                this.Q = null;
                VelocityTracker velocityTracker = this.N;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.N = null;
                }
                k16 k16Var = this.S;
                if (k16Var != null) {
                    k16Var.a = false;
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
                this.L.k(h16Var);
                this.L.j(this);
                this.S = new k16(this);
                this.R = new bf3(this.L.getContext(), this.S);
            }
        }
    }

    public final int i(kg9 kg9Var, int i) {
        int i2;
        if ((i & 12) != 0) {
            int i3 = 4;
            if (this.n > 0.0f) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            VelocityTracker velocityTracker = this.N;
            j16 j16Var = this.y;
            if (velocityTracker != null && this.x > -1) {
                velocityTracker.computeCurrentVelocity(1000, j16Var.i(this.h));
                float xVelocity = this.N.getXVelocity(this.x);
                float yVelocity = this.N.getYVelocity(this.x);
                if (xVelocity > 0.0f) {
                    i3 = 8;
                }
                float abs = Math.abs(xVelocity);
                if ((i3 & i) != 0 && i2 == i3 && abs >= j16Var.g(this.f) && abs > Math.abs(yVelocity)) {
                    return i3;
                }
            }
            float h = j16Var.h() * this.L.getWidth();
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
            j16 j16Var = this.y;
            if (j16Var.k() && this.L.getScrollState() != 1) {
                vf9 layoutManager = this.L.getLayoutManager();
                int i3 = this.x;
                kg9 kg9Var = null;
                if (i3 != -1) {
                    int findPointerIndex = motionEvent.findPointerIndex(i3);
                    float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.d);
                    float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.e);
                    float f = this.K;
                    if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.d()) && ((abs2 <= abs || !layoutManager.e()) && (m = m(motionEvent)) != null))) {
                        kg9Var = this.L.W(m);
                    }
                }
                if (kg9Var != null) {
                    RecyclerView recyclerView = this.L;
                    int f2 = j16Var.f(recyclerView, kg9Var);
                    WeakHashMap weakHashMap = fef.a;
                    int b = (j16Var.b(f2, recyclerView.getLayoutDirection()) & 65280) >> 8;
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
                            q(kg9Var, 1);
                        }
                    }
                }
            }
        }
    }

    public final int k(kg9 kg9Var, int i) {
        int i2;
        if ((i & 3) != 0) {
            int i3 = 1;
            if (this.r > 0.0f) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            VelocityTracker velocityTracker = this.N;
            j16 j16Var = this.y;
            if (velocityTracker != null && this.x > -1) {
                velocityTracker.computeCurrentVelocity(1000, j16Var.i(this.h));
                float xVelocity = this.N.getXVelocity(this.x);
                float yVelocity = this.N.getYVelocity(this.x);
                if (yVelocity > 0.0f) {
                    i3 = 2;
                }
                float abs = Math.abs(yVelocity);
                if ((i3 & i) != 0 && i3 == i2 && abs >= j16Var.g(this.f) && abs > Math.abs(xVelocity)) {
                    return i3;
                }
            }
            float h = j16Var.h() * this.L.getHeight();
            if ((i & i2) != 0 && Math.abs(this.r) > h) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    public final void l(kg9 kg9Var, boolean z) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            i16 i16Var = (i16) arrayList.get(size);
            if (i16Var.e == kg9Var) {
                i16Var.w |= z;
                if (!i16Var.x) {
                    i16Var.h.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        kg9 kg9Var = this.c;
        if (kg9Var != null) {
            View view = kg9Var.a;
            if (o(view, x, y, this.s + this.n, this.w + this.r)) {
                return view;
            }
        }
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            i16 i16Var = (i16) arrayList.get(size);
            View view2 = i16Var.e.a;
            if (o(view2, x, y, i16Var.r, i16Var.s)) {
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

    public final void p(kg9 kg9Var) {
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
            j16 j16Var = this.y;
            j16Var.getClass();
            int i3 = (int) (this.s + this.n);
            int i4 = (int) (this.w + this.r);
            View view2 = kg9Var.a;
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
                vf9 layoutManager = this.L.getLayoutManager();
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
                        kg9 W = this.L.W(q);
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
                    kg9 kg9Var2 = null;
                    int i15 = -1;
                    for (int i16 = 0; i16 < size2; i16++) {
                        kg9 kg9Var3 = (kg9) arrayList2.get(i16);
                        if (left2 > 0 && (right = kg9Var3.a.getRight() - width2) < 0 && kg9Var3.a.getRight() > view3.getRight() && (abs4 = Math.abs(right)) > i15) {
                            kg9Var2 = kg9Var3;
                            i15 = abs4;
                        }
                        if (left2 < 0 && (left = kg9Var3.a.getLeft() - i13) > 0 && kg9Var3.a.getLeft() < view3.getLeft() && (abs3 = Math.abs(left)) > i15) {
                            kg9Var2 = kg9Var3;
                            i15 = abs3;
                        }
                        if (top2 < 0 && (top = kg9Var3.a.getTop() - i14) > 0 && kg9Var3.a.getTop() < view3.getTop() && (abs2 = Math.abs(top)) > i15) {
                            kg9Var2 = kg9Var3;
                            i15 = abs2;
                        }
                        if (top2 > 0 && (bottom = kg9Var3.a.getBottom() - height2) < 0 && kg9Var3.a.getBottom() > view3.getBottom() && (abs = Math.abs(bottom)) > i15) {
                            kg9Var2 = kg9Var3;
                            i15 = abs;
                        }
                    }
                    if (kg9Var2 == null) {
                        this.O.clear();
                        this.P.clear();
                        return;
                    }
                    int b = kg9Var2.b();
                    kg9Var.b();
                    if (j16Var.o(this.L, kg9Var, kg9Var2)) {
                        this.y.p(this.L, kg9Var, kg9Var2, b, i13, i14);
                    }
                }
            }
        }
    }

    public final void q(defpackage.kg9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m16.q(kg9, int):void");
    }

    public boolean r() {
        return false;
    }

    public final void s(kg9 kg9Var) {
        RecyclerView recyclerView = this.L;
        j16 j16Var = this.y;
        int f = j16Var.f(recyclerView, kg9Var);
        WeakHashMap weakHashMap = fef.a;
        if ((j16Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
            if (kg9Var.a.getParent() != this.L) {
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
            q(kg9Var, 2);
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
