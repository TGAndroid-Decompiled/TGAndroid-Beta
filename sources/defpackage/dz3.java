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
public final class dz3 extends ag9 {
    public static final int r3 = 0;
    public h27 g3;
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

    public dz3(Context context) {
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
        if (this.g3 != null && (getLayoutManager() instanceof yb5)) {
            yb5 yb5Var = (yb5) getLayoutManager();
            View m = yb5Var.m(i);
            int K0 = yb5Var.K0();
            if ((m == null && Math.abs(i - K0) > yb5Var.J * 9.0f) || !doa.c()) {
                h27 h27Var = this.g3;
                if (yb5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                h27Var.b = i3;
                this.g3.d(i, i2, false, false);
                return;
            }
            az3 az3Var = new az3((byte) 0, getContext(), this);
            az3Var.a = i;
            az3Var.p = i2;
            yb5Var.v0(az3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        bz3 bz3Var;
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
            fw2 fw2Var = this.n2;
            if (fw2Var != null) {
                fw2Var.accept(canvas);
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
            if (childAt instanceof cz3) {
                cz3 cz3Var = (cz3) childAt;
                if (cz3Var.getY() < this.j3 && cz3Var.getY() + cz3Var.getHeight() > this.i3) {
                    if (this.k3) {
                        top = (int) cz3Var.getY();
                    } else {
                        top = cz3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) go4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(cz3Var);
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
            cz3 cz3Var2 = (cz3) arrayList7.get(i);
            int T = RecyclerView.T(cz3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((bz3) arrayList5.get(i)).N == T) {
                        bz3Var = (bz3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    bz3Var = null;
                    break;
                }
            }
            if (bz3Var == null) {
                if (!arrayList2.isEmpty()) {
                    bz3Var = (bz3) go4.l(1, arrayList2);
                } else {
                    bz3Var = new bz3(this);
                    bz3Var.l(7);
                }
                bz3Var.N = T;
                bz3Var.e();
            }
            arrayList6.add(bz3Var);
            bz3Var.P = arrayList7;
            canvas.save();
            canvas.translate(cz3Var2.getLeft(), cz3Var2.getY());
            bz3Var.O = cz3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (cz3Var2.getLeft() << 1);
            int measuredHeight = cz3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                bz3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((bz3) arrayList5.get(i5));
                ((bz3) arrayList5.get(i5)).P = null;
                ((bz3) arrayList5.get(i5)).k();
            } else {
                ((bz3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof cz3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(mg9 mg9Var) {
        super.setLayoutManager(mg9Var);
        this.g3 = null;
        if (mg9Var instanceof lb6) {
            h27 h27Var = new h27(this, (lb6) mg9Var);
            this.g3 = h27Var;
            h27Var.i = new zy3(this, (byte) 0);
            h27Var.h = new ex3(this, (byte) 2);
        }
    }
}
