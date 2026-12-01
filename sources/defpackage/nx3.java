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
public final class nx3 extends ub9 {
    public static final int q3 = 0;
    public kz6 f3;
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

    public nx3(Context context) {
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
        if (this.f3 != null && (getLayoutManager() instanceof r85)) {
            r85 r85Var = (r85) getLayoutManager();
            View m = r85Var.m(i);
            int K0 = r85Var.K0();
            if ((m == null && Math.abs(i - K0) > r85Var.J * 9.0f) || !wja.c()) {
                kz6 kz6Var = this.f3;
                if (r85Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                kz6Var.b = i3;
                this.f3.o(i, i2, false, false);
                return;
            }
            kx3 kx3Var = new kx3((byte) 0, getContext(), this);
            kx3Var.a = i;
            kx3Var.p = i2;
            r85Var.v0(kx3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        lx3 lx3Var;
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
            su2 su2Var = this.n2;
            if (su2Var != null) {
                su2Var.accept(canvas);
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
            if (childAt instanceof mx3) {
                mx3 mx3Var = (mx3) childAt;
                if (mx3Var.getY() < this.i3 && mx3Var.getY() + mx3Var.getHeight() > this.h3) {
                    if (this.j3) {
                        top = (int) mx3Var.getY();
                    } else {
                        top = mx3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) nf4.m(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(mx3Var);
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
            mx3 mx3Var2 = (mx3) arrayList7.get(i);
            int S = RecyclerView.S(mx3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((lx3) arrayList5.get(i)).N == S) {
                        lx3Var = (lx3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    lx3Var = null;
                    break;
                }
            }
            if (lx3Var == null) {
                if (!arrayList2.isEmpty()) {
                    lx3Var = (lx3) nf4.m(1, arrayList2);
                } else {
                    lx3Var = new lx3(this);
                    lx3Var.l(7);
                }
                lx3Var.N = S;
                lx3Var.e();
            }
            arrayList6.add(lx3Var);
            lx3Var.P = arrayList7;
            canvas.save();
            canvas.translate(mx3Var2.getLeft(), mx3Var2.getY());
            lx3Var.O = mx3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (mx3Var2.getLeft() << 1);
            int measuredHeight = mx3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                lx3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((lx3) arrayList5.get(i5));
                ((lx3) arrayList5.get(i5)).P = null;
                ((lx3) arrayList5.get(i5)).k();
            } else {
                ((lx3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof mx3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(kc9 kc9Var) {
        super.setLayoutManager(kc9Var);
        this.f3 = null;
        if (kc9Var instanceof a86) {
            kz6 kz6Var = new kz6(this, (a86) kc9Var);
            this.f3 = kz6Var;
            kz6Var.r = new jx3(this, (byte) 0);
            kz6Var.n = new ov3(this, (byte) 2);
        }
    }
}
