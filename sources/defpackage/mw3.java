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
public final class mw3 extends l99 {
    public static final int q3 = 0;
    public lx6 f3;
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

    public mw3(Context context) {
        super(context, null);
        this.j3 = false;
        this.k3 = new SparseArray();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void C1(int i, int i2) {
        int i3;
        if (this.f3 != null && (getLayoutManager() instanceof r65)) {
            r65 r65Var = (r65) getLayoutManager();
            View m = r65Var.m(i);
            int K0 = r65Var.K0();
            if ((m == null && Math.abs(i - K0) > r65Var.J * 9.0f) || !kha.c()) {
                lx6 lx6Var = this.f3;
                if (r65Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                lx6Var.b = i3;
                this.f3.k(i, i2, false, false);
                return;
            }
            jw3 jw3Var = new jw3((byte) 0, getContext(), this);
            jw3Var.a = i;
            jw3Var.p = i2;
            r65Var.v0(jw3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        kw3 kw3Var;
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
            yt2 yt2Var = this.n2;
            if (yt2Var != null) {
                yt2Var.accept(canvas);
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
            if (childAt instanceof lw3) {
                lw3 lw3Var = (lw3) childAt;
                if (lw3Var.getY() < this.i3 && lw3Var.getY() + lw3Var.getHeight() > this.h3) {
                    if (this.j3) {
                        top = (int) lw3Var.getY();
                    } else {
                        top = lw3Var.getTop();
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) me4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add(lw3Var);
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
            lw3 lw3Var2 = (lw3) arrayList7.get(i);
            int S = RecyclerView.S(lw3Var2);
            while (true) {
                if (i < arrayList5.size()) {
                    if (((kw3) arrayList5.get(i)).N == S) {
                        kw3Var = (kw3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                } else {
                    kw3Var = null;
                    break;
                }
            }
            if (kw3Var == null) {
                if (!arrayList2.isEmpty()) {
                    kw3Var = (kw3) me4.l(1, arrayList2);
                } else {
                    kw3Var = new kw3(this);
                    kw3Var.l(7);
                }
                kw3Var.N = S;
                kw3Var.e();
            }
            arrayList6.add(kw3Var);
            kw3Var.P = arrayList7;
            canvas.save();
            canvas.translate(lw3Var2.getLeft(), lw3Var2.getY());
            kw3Var.O = lw3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (lw3Var2.getLeft() << 1);
            int measuredHeight = lw3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                kw3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((kw3) arrayList5.get(i5));
                ((kw3) arrayList5.get(i5)).P = null;
                ((kw3) arrayList5.get(i5)).k();
            } else {
                ((kw3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof lw3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(y99 y99Var) {
        super.setLayoutManager(y99Var);
        this.f3 = null;
        if (y99Var instanceof a66) {
            lx6 lx6Var = new lx6(this, (a66) y99Var);
            this.f3 = lx6Var;
            lx6Var.r = new iw3(this, (byte) 0);
            lx6Var.n = new ou3(this, (byte) 2);
        }
    }
}
