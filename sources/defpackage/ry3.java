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
public final class ry3 extends hf9 {
    public static final int r3 = 0;
    public z17 g3;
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

    public ry3(Context context) {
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
        if (this.g3 != null && (getLayoutManager() instanceof gb5)) {
            gb5 gb5Var = (gb5) getLayoutManager();
            View m = gb5Var.m(i);
            int K0 = gb5Var.K0();
            if ((m == null && Math.abs(i - K0) > gb5Var.J * 9.0f) || !bna.c()) {
                z17 z17Var = this.g3;
                if (gb5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                z17Var.b = i3;
                this.g3.n(i, i2, false, false);
                return;
            }
            oy3 oy3Var = new oy3((byte) 0, getContext(), this);
            oy3Var.a = i;
            oy3Var.p = i2;
            gb5Var.v0(oy3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        py3 py3Var;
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
            vv2 vv2Var = this.n2;
            if (vv2Var != null) {
                vv2Var.accept(canvas);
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
            if (childAt instanceof qy3) {
                qy3 qy3Var = (qy3) childAt;
                if (qy3Var.getY() < this.j3 && qy3Var.getY() + qy3Var.getHeight() > this.i3) {
                    if (this.k3) {
                        top = (int) qy3Var.getY();
                    } else {
                        top = qy3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) bh4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(qy3Var);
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
            qy3 qy3Var2 = (qy3) arrayList7.get(i);
            int S = RecyclerView.S(qy3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((py3) arrayList5.get(i)).N == S) {
                        py3Var = (py3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    py3Var = null;
                    break;
                }
            }
            if (py3Var == null) {
                if (!arrayList2.isEmpty()) {
                    py3Var = (py3) bh4.l(1, arrayList2);
                } else {
                    py3Var = new py3(this);
                    py3Var.l(7);
                }
                py3Var.N = S;
                py3Var.e();
            }
            arrayList6.add(py3Var);
            py3Var.P = arrayList7;
            canvas.save();
            canvas.translate(qy3Var2.getLeft(), qy3Var2.getY());
            py3Var.O = qy3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (qy3Var2.getLeft() << 1);
            int measuredHeight = qy3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                py3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((py3) arrayList5.get(i5));
                ((py3) arrayList5.get(i5)).P = null;
                ((py3) arrayList5.get(i5)).k();
            } else {
                ((py3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof qy3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(tf9 tf9Var) {
        super.setLayoutManager(tf9Var);
        this.g3 = null;
        if (tf9Var instanceof ra6) {
            z17 z17Var = new z17(this, (ra6) tf9Var);
            this.g3 = z17Var;
            z17Var.r = new ny3(this, (byte) 0);
            z17Var.n = new nw3(this, (byte) 3);
        }
    }
}
