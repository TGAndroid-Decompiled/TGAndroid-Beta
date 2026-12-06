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
public final class ny3 extends ce9 {
    public static final int r3 = 0;
    public v07 g3;
    public boolean h3;
    public float i3;
    public float j3;
    public boolean k3;
    public final SparseArray l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public final PorterDuffColorFilter q3;

    public ny3(Context context) {
        super(context, null);
        this.k3 = false;
        this.l3 = new SparseArray();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList();
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void G1(int i, int i2) {
        int i3;
        if (this.g3 != null && (getLayoutManager() instanceof ba5)) {
            ba5 ba5Var = (ba5) getLayoutManager();
            View m = ba5Var.m(i);
            int K0 = ba5Var.K0();
            if ((m == null && Math.abs(i - K0) > ba5Var.J * 9.0f) || !fma.c()) {
                v07 v07Var = this.g3;
                if (ba5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                v07Var.b = i3;
                this.g3.o(i, i2, false, false);
                return;
            }
            ky3 ky3Var = new ky3((byte) 0, getContext(), this);
            ky3Var.a = i;
            ky3Var.p = i2;
            ba5Var.v0(ky3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        ly3 ly3Var;
        int top;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.clipRect(0.0f, this.i3, getWidth(), this.j3);
        if (!this.h3) {
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        Rect rect = this.F1;
        if (!rect.isEmpty()) {
            this.C1.setBounds(rect);
            canvas.save();
            pv2 pv2Var = this.n2;
            if (pv2Var != null) {
                pv2Var.accept(canvas);
            }
            this.C1.draw(canvas);
            canvas.restore();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            sparseArray = this.l3;
            int size = sparseArray.size();
            arrayList = this.m3;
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
            if (childAt instanceof my3) {
                my3 my3Var = (my3) childAt;
                if (my3Var.getY() < this.j3 && my3Var.getY() + my3Var.getHeight() > this.i3) {
                    if (this.k3) {
                        top = (int) my3Var.getY();
                    } else {
                        top = my3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) xg4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(my3Var);
                }
            }
        }
        ArrayList arrayList5 = this.p3;
        arrayList5.clear();
        ArrayList arrayList6 = this.o3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        while (true) {
            int size2 = sparseArray.size();
            arrayList2 = this.n3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            my3 my3Var2 = (my3) arrayList7.get(i);
            int S = RecyclerView.S(my3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((ly3) arrayList5.get(i)).N == S) {
                        ly3Var = (ly3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    ly3Var = null;
                    break;
                }
            }
            if (ly3Var == null) {
                if (!arrayList2.isEmpty()) {
                    ly3Var = (ly3) xg4.l(1, arrayList2);
                } else {
                    ly3Var = new ly3(this);
                    ly3Var.l(7);
                }
                ly3Var.N = S;
                ly3Var.e();
            }
            arrayList6.add(ly3Var);
            ly3Var.P = arrayList7;
            canvas.save();
            canvas.translate(my3Var2.getLeft(), my3Var2.getY());
            ly3Var.O = my3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (my3Var2.getLeft() << 1);
            int measuredHeight = my3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                ly3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((ly3) arrayList5.get(i5));
                ((ly3) arrayList5.get(i5)).P = null;
                ((ly3) arrayList5.get(i5)).k();
            } else {
                ((ly3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof my3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(pe9 pe9Var) {
        super.setLayoutManager(pe9Var);
        this.g3 = null;
        if (pe9Var instanceof l96) {
            v07 v07Var = new v07(this, (l96) pe9Var);
            this.g3 = v07Var;
            v07Var.r = new jy3(this, (byte) 0);
            v07Var.n = new ow3(this, (byte) 2);
        }
    }
}
