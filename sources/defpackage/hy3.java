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
public final class hy3 extends mc9 {
    public static final int q3 = 0;
    public e07 f3;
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

    public hy3(Context context) {
        super(context, null);
        this.j3 = false;
        this.k3 = new SparseArray();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void G1(int i, int i2) {
        int i3;
        if (this.f3 != null && (getLayoutManager() instanceof m95)) {
            m95 m95Var = (m95) getLayoutManager();
            View m = m95Var.m(i);
            int K0 = m95Var.K0();
            if ((m == null && Math.abs(i - K0) > m95Var.J * 9.0f) || !mka.c()) {
                e07 e07Var = this.f3;
                if (m95Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                e07Var.b = i3;
                this.f3.o(i, i2, false, false);
                return;
            }
            ey3 ey3Var = new ey3((byte) 0, getContext(), this);
            ey3Var.a = i;
            ey3Var.p = i2;
            m95Var.v0(ey3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        fy3 fy3Var;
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
            if (childAt instanceof gy3) {
                gy3 gy3Var = (gy3) childAt;
                if (gy3Var.getY() < this.i3 && gy3Var.getY() + gy3Var.getHeight() > this.h3) {
                    if (this.j3) {
                        top = (int) gy3Var.getY();
                    } else {
                        top = gy3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) jg4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(gy3Var);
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
            gy3 gy3Var2 = (gy3) arrayList7.get(i);
            int S = RecyclerView.S(gy3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((fy3) arrayList5.get(i)).N == S) {
                        fy3Var = (fy3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    fy3Var = null;
                    break;
                }
            }
            if (fy3Var == null) {
                if (!arrayList2.isEmpty()) {
                    fy3Var = (fy3) jg4.l(1, arrayList2);
                } else {
                    fy3Var = new fy3(this);
                    fy3Var.l(7);
                }
                fy3Var.N = S;
                fy3Var.e();
            }
            arrayList6.add(fy3Var);
            fy3Var.P = arrayList7;
            canvas.save();
            canvas.translate(gy3Var2.getLeft(), gy3Var2.getY());
            fy3Var.O = gy3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (gy3Var2.getLeft() << 1);
            int measuredHeight = gy3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                fy3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((fy3) arrayList5.get(i5));
                ((fy3) arrayList5.get(i5)).P = null;
                ((fy3) arrayList5.get(i5)).k();
            } else {
                ((fy3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof gy3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(ad9 ad9Var) {
        super.setLayoutManager(ad9Var);
        this.f3 = null;
        if (ad9Var instanceof v86) {
            e07 e07Var = new e07(this, (v86) ad9Var);
            this.f3 = e07Var;
            e07Var.r = new dy3(this, (byte) 0);
            e07Var.n = new iw3(this, (byte) 2);
        }
    }
}
