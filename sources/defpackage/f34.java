package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class f34 extends un9 {
    public static final int r3 = 0;
    public c97 i3;
    public boolean j3;
    public float k3;
    public float l3;
    public boolean m3;
    public final SparseArray n3;
    public final ArrayList o3;
    public final lr p3;
    public final PorterDuffColorFilter q3;

    public f34(Context context) {
        super(context, null);
        this.m3 = false;
        this.n3 = new SparseArray();
        this.o3 = new ArrayList();
        this.p3 = new lr(this, (byte) 4);
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void I1(int i, int i2) {
        int i3;
        if (this.i3 != null && (getLayoutManager() instanceof wh5)) {
            wh5 wh5Var = (wh5) getLayoutManager();
            View m = wh5Var.m(i);
            int K0 = wh5Var.K0();
            if ((m == null && Math.abs(i - K0) > wh5Var.J * 9.0f) || !xwa.c()) {
                c97 c97Var = this.i3;
                if (wh5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                c97Var.b = i3;
                this.i3.d(i, i2, false, false);
                return;
            }
            d34 d34Var = new d34((byte) 0, getContext(), this);
            d34Var.a = i;
            d34Var.p = i2;
            wh5Var.v0(d34Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        int i;
        lr lrVar;
        ArrayList arrayList2;
        rn rnVar;
        ImageReceiver imageReceiver;
        int top;
        ArrayList arrayList3;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        float f = 0.0f;
        canvas.clipRect(0.0f, this.k3, getWidth(), this.l3);
        if (!this.j3) {
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        Rect rect = this.I1;
        if (!rect.isEmpty()) {
            this.F1.setBounds(rect);
            canvas.save();
            my2 my2Var = this.q2;
            if (my2Var != null) {
                my2Var.accept(canvas);
            }
            this.F1.draw(canvas);
            canvas.restore();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.n3;
            int size = sparseArray.size();
            arrayList = this.o3;
            if (i3 >= size) {
                break;
            }
            ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
            arrayList4.clear();
            arrayList.add(arrayList4);
            i3++;
        }
        sparseArray.clear();
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= getChildCount()) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof e34) {
                e34 e34Var = (e34) childAt;
                if (e34Var.getY() < this.l3 && e34Var.getY() + e34Var.getHeight() > this.k3) {
                    if (this.m3) {
                        top = (int) e34Var.getY();
                    } else {
                        top = e34Var.getTop();
                    }
                    ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                    if (arrayList5 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList3 = (ArrayList) pl4.n(1, arrayList);
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        arrayList5 = arrayList3;
                        sparseArray.put(top, arrayList5);
                    }
                    arrayList5.add(e34Var);
                }
            }
            i4++;
        }
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        int i5 = 0;
        while (true) {
            int size2 = sparseArray.size();
            lrVar = this.p3;
            if (i5 >= size2) {
                break;
            }
            ArrayList arrayList6 = (ArrayList) sparseArray.valueAt(i5);
            e34 e34Var2 = (e34) arrayList6.get(i2);
            lrVar.c = arrayList6;
            canvas.save();
            canvas.translate(e34Var2.getLeft(), e34Var2.getY());
            lrVar.b = e34Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (e34Var2.getLeft() << i);
            int measuredHeight = e34Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((f34) lrVar.d).q3;
                if (((ArrayList) lrVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) lrVar.c).size();
                        arrayList2 = (ArrayList) lrVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        e34 e34Var3 = (e34) arrayList2.get(i6);
                        e34Var3.getClass();
                        rn rnVar2 = e34Var3.d;
                        if (rnVar2 != null) {
                            imageReceiver = rnVar2.k;
                        } else {
                            imageReceiver = e34Var3.f;
                        }
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(e34Var3.getAlpha());
                            rn rnVar3 = e34Var3.d;
                            if (rnVar3 != null) {
                                rnVar3.setColorFilter(porterDuffColorFilter);
                            }
                            e34Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                e34Var3.n.x().R(currentTimeMillis);
                            }
                            if (e34Var3.n.l() != null) {
                                e34Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-lrVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) lrVar.c).size()) {
                            e34 e34Var4 = (e34) ((ArrayList) lrVar.c).get(i7);
                            e34Var4.getClass();
                            float scale = e34Var4.getScale();
                            float alpha2 = e34Var4.getAlpha() * alpha;
                            Rect rect2 = cn.Q;
                            int i8 = i7;
                            rect2.set(e34Var4.getPaddingLeft() + ((int) e34Var4.getX()), e34Var4.getPaddingTop(), (e34Var4.getWidth() + ((int) e34Var4.getX())) - e34Var4.getPaddingRight(), e34Var4.getHeight() - e34Var4.getPaddingBottom());
                            rn rnVar4 = e34Var4.d;
                            if (rnVar4 != null) {
                                rnVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = e34Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.i0(rect2);
                            }
                            if (porterDuffColorFilter != null && (rnVar = e34Var4.d) != null) {
                                rnVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                lr.k(canvas, rnVar4, e34Var4, alpha2);
                                canvas.restore();
                            } else {
                                lr.k(canvas, rnVar4, e34Var4, alpha2);
                            }
                            i7 = i8 + 1;
                        }
                        canvas.restore();
                    }
                }
            }
            canvas.restore();
            i5++;
            i2 = 0;
            f = 0.0f;
            i = 1;
        }
        lrVar.c = null;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2 != null && !(childAt2 instanceof e34) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(go9 go9Var) {
        super.setLayoutManager(go9Var);
        this.i3 = null;
        if (go9Var instanceof bi6) {
            c97 c97Var = new c97(this, (bi6) go9Var);
            this.i3 = c97Var;
            c97Var.i = new c34(this, (byte) 0);
            c97Var.h = new yx3(this, (byte) 4);
        }
    }
}
