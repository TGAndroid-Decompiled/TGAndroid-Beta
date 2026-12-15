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
public final class gz3 extends eg9 {
    public static final int r3 = 0;
    public l27 g3;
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

    public gz3(Context context) {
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
        if (this.g3 != null && (getLayoutManager() instanceof bc5)) {
            bc5 bc5Var = (bc5) getLayoutManager();
            View m = bc5Var.m(i);
            int K0 = bc5Var.K0();
            if ((m == null && Math.abs(i - K0) > bc5Var.J * 9.0f) || !hoa.c()) {
                l27 l27Var = this.g3;
                if (bc5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                l27Var.b = i3;
                this.g3.d(i, i2, false, false);
                return;
            }
            dz3 dz3Var = new dz3((byte) 0, getContext(), this);
            dz3Var.a = i;
            dz3Var.p = i2;
            bc5Var.v0(dz3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        ez3 ez3Var;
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
            if (childAt instanceof fz3) {
                fz3 fz3Var = (fz3) childAt;
                if (fz3Var.getY() < this.j3 && fz3Var.getY() + fz3Var.getHeight() > this.i3) {
                    if (this.k3) {
                        top = (int) fz3Var.getY();
                    } else {
                        top = fz3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) jo4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(fz3Var);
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
            fz3 fz3Var2 = (fz3) arrayList7.get(i);
            int T = RecyclerView.T(fz3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((ez3) arrayList5.get(i)).N == T) {
                        ez3Var = (ez3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    ez3Var = null;
                    break;
                }
            }
            if (ez3Var == null) {
                if (!arrayList2.isEmpty()) {
                    ez3Var = (ez3) jo4.l(1, arrayList2);
                } else {
                    ez3Var = new ez3(this);
                    ez3Var.l(7);
                }
                ez3Var.N = T;
                ez3Var.e();
            }
            arrayList6.add(ez3Var);
            ez3Var.P = arrayList7;
            canvas.save();
            canvas.translate(fz3Var2.getLeft(), fz3Var2.getY());
            ez3Var.O = fz3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (fz3Var2.getLeft() << 1);
            int measuredHeight = fz3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                ez3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((ez3) arrayList5.get(i5));
                ((ez3) arrayList5.get(i5)).P = null;
                ((ez3) arrayList5.get(i5)).k();
            } else {
                ((ez3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof fz3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(qg9 qg9Var) {
        super.setLayoutManager(qg9Var);
        this.g3 = null;
        if (qg9Var instanceof ob6) {
            l27 l27Var = new l27(this, (ob6) qg9Var);
            this.g3 = l27Var;
            l27Var.i = new cz3(this, (byte) 0);
            l27Var.h = new hx3(this, (byte) 2);
        }
    }
}
