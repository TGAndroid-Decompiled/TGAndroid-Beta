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
public final class jx3 extends u99 {
    public static final int q3 = 0;
    public ey6 f3;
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

    public jx3(Context context) {
        super(context, null);
        this.j3 = false;
        this.k3 = new SparseArray();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void B1(int i, int i2) {
        int i3;
        if (this.f3 != null && (getLayoutManager() instanceof m75)) {
            m75 m75Var = (m75) getLayoutManager();
            View m = m75Var.m(i);
            int K0 = m75Var.K0();
            if ((m == null && Math.abs(i - K0) > m75Var.J * 9.0f) || !rha.c()) {
                ey6 ey6Var = this.f3;
                if (m75Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                ey6Var.b = i3;
                this.f3.m(i, i2, false, false);
                return;
            }
            gx3 gx3Var = new gx3((byte) 0, getContext(), this);
            gx3Var.a = i;
            gx3Var.p = i2;
            m75Var.v0(gx3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        hx3 hx3Var;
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
            uu2 uu2Var = this.n2;
            if (uu2Var != null) {
                uu2Var.accept(canvas);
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
            if (childAt instanceof ix3) {
                ix3 ix3Var = (ix3) childAt;
                if (ix3Var.getY() < this.i3 && ix3Var.getY() + ix3Var.getHeight() > this.h3) {
                    if (this.j3) {
                        top = (int) ix3Var.getY();
                    } else {
                        top = ix3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) te4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(ix3Var);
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
            ix3 ix3Var2 = (ix3) arrayList7.get(i);
            int S = RecyclerView.S(ix3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((hx3) arrayList5.get(i)).N == S) {
                        hx3Var = (hx3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    hx3Var = null;
                    break;
                }
            }
            if (hx3Var == null) {
                if (!arrayList2.isEmpty()) {
                    hx3Var = (hx3) te4.l(1, arrayList2);
                } else {
                    hx3Var = new hx3(this);
                    hx3Var.l(7);
                }
                hx3Var.N = S;
                hx3Var.e();
            }
            arrayList6.add(hx3Var);
            hx3Var.P = arrayList7;
            canvas.save();
            canvas.translate(ix3Var2.getLeft(), ix3Var2.getY());
            hx3Var.O = ix3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (ix3Var2.getLeft() << 1);
            int measuredHeight = ix3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                hx3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((hx3) arrayList5.get(i5));
                ((hx3) arrayList5.get(i5)).P = null;
                ((hx3) arrayList5.get(i5)).k();
            } else {
                ((hx3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof ix3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(ia9 ia9Var) {
        super.setLayoutManager(ia9Var);
        this.f3 = null;
        if (ia9Var instanceof v66) {
            ey6 ey6Var = new ey6(this, (v66) ia9Var);
            this.f3 = ey6Var;
            ey6Var.r = new fx3(this, (byte) 0);
            ey6Var.n = new ks3(this, (byte) 4);
        }
    }
}
