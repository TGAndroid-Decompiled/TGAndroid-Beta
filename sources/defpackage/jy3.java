package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class jy3 extends td9 {
    public static final int q3 = 0;
    public p07 f3;
    public boolean g3;
    public float h3;
    public float i3;
    public boolean j3;
    public final SparseArray k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final PorterDuffColorFilter p3;

    public jy3(Context context) {
        super(context, null);
        this.j3 = false;
        this.k3 = new SparseArray();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void F1(int i, int i2) {
        int i3;
        if (this.f3 != null && (getLayoutManager() instanceof v95)) {
            v95 v95Var = (v95) getLayoutManager();
            View m = v95Var.m(i);
            int K0 = v95Var.K0();
            if ((m == null && Math.abs(i - K0) > v95Var.J * 9.0f) || !tla.c()) {
                p07 p07Var = this.f3;
                if (v95Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                p07Var.b = i3;
                this.f3.n(i, i2, false, false);
                return;
            }
            gy3 gy3Var = new gy3((byte) 0, getContext(), this);
            gy3Var.a = i;
            gy3Var.p = i2;
            v95Var.v0(gy3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        hy3 hy3Var;
        int top;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.clipRect(0.0f, this.h3, getWidth(), this.i3);
        if (!this.g3) {
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        Rect rect = this.F1;
        if (!rect.isEmpty()) {
            this.C1.setBounds(rect);
            canvas.save();
            lv2 lv2Var = this.n2;
            if (lv2Var != null) {
                lv2Var.accept(canvas);
            }
            this.C1.draw(canvas);
            canvas.restore();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            sparseArray = this.k3;
            int size = sparseArray.size();
            arrayList = this.l3;
            if (i2 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i2);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i2++;
        }
        sparseArray.clear();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof iy3) {
                iy3 iy3Var = (iy3) childAt;
                if (iy3Var.getY() < this.i3 && iy3Var.getY() + iy3Var.getHeight() > this.h3) {
                    if (this.j3) {
                        top = (int) iy3Var.getY();
                    } else {
                        top = iy3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) tg4.m(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(iy3Var);
                }
            }
        }
        ArrayList arrayList5 = this.o3;
        arrayList5.clear();
        ArrayList arrayList6 = this.n3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        while (true) {
            int size2 = sparseArray.size();
            arrayList2 = this.m3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            iy3 iy3Var2 = (iy3) arrayList7.get(i);
            int S = RecyclerView.S(iy3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((hy3) arrayList5.get(i)).N == S) {
                        hy3Var = (hy3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    hy3Var = null;
                    break;
                }
            }
            if (hy3Var == null) {
                if (!arrayList2.isEmpty()) {
                    hy3Var = (hy3) tg4.m(1, arrayList2);
                } else {
                    hy3Var = new hy3(this);
                    hy3Var.l(7);
                }
                hy3Var.N = S;
                hy3Var.e();
            }
            arrayList6.add(hy3Var);
            hy3Var.P = arrayList7;
            canvas.save();
            canvas.translate(iy3Var2.getLeft(), iy3Var2.getY());
            hy3Var.O = iy3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (iy3Var2.getLeft() << 1);
            int measuredHeight = iy3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                hy3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((hy3) arrayList5.get(i5));
                ((hy3) arrayList5.get(i5)).P = null;
                ((hy3) arrayList5.get(i5)).k();
            } else {
                ((hy3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof iy3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
                canvas.save();
                canvas.translate((int) childAt2.getX(), (int) childAt2.getY());
                childAt2.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
        canvas.restoreToCount(saveCount);
    }

    @Override
    public final void setLayoutManager(fe9 fe9Var) {
        super.setLayoutManager(fe9Var);
        this.f3 = null;
        if (fe9Var instanceof g96) {
            p07 p07Var = new p07(this, (g96) fe9Var);
            this.f3 = p07Var;
            p07Var.r = new fy3(this, (byte) 0);
            p07Var.n = new kw3(this, (byte) 2);
        }
    }
}
