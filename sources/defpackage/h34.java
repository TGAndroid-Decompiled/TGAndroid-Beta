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
public final class h34 extends uo9 {
    public static final int r3 = 0;
    public r97 i3;
    public boolean j3;
    public float k3;
    public float l3;
    public boolean m3;
    public final SparseArray n3;
    public final ArrayList o3;
    public final lr p3;
    public final PorterDuffColorFilter q3;

    public h34(Context context) {
        super(context, null);
        this.m3 = false;
        this.n3 = new SparseArray();
        this.o3 = new ArrayList();
        this.p3 = new lr(this, (byte) 4);
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void H1(int i, int i2) {
        int i3;
        if (this.i3 != null && (getLayoutManager() instanceof ai5)) {
            ai5 ai5Var = (ai5) getLayoutManager();
            View m = ai5Var.m(i);
            int K0 = ai5Var.K0();
            if ((m == null && Math.abs(i - K0) > ai5Var.J * 9.0f) || !yxa.c()) {
                r97 r97Var = this.i3;
                if (ai5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                r97Var.b = i3;
                this.i3.d(i, i2, false, false);
                return;
            }
            f34 f34Var = new f34((byte) 0, getContext(), this);
            f34Var.a = i;
            f34Var.p = i2;
            ai5Var.v0(f34Var);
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
            oy2 oy2Var = this.q2;
            if (oy2Var != null) {
                oy2Var.accept(canvas);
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
            if (childAt instanceof g34) {
                g34 g34Var = (g34) childAt;
                if (g34Var.getY() < this.l3 && g34Var.getY() + g34Var.getHeight() > this.k3) {
                    if (this.m3) {
                        top = (int) g34Var.getY();
                    } else {
                        top = g34Var.getTop();
                    }
                    ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                    if (arrayList5 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList3 = (ArrayList) rl4.n(1, arrayList);
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        arrayList5 = arrayList3;
                        sparseArray.put(top, arrayList5);
                    }
                    arrayList5.add(g34Var);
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
            g34 g34Var2 = (g34) arrayList6.get(i2);
            lrVar.c = arrayList6;
            canvas.save();
            canvas.translate(g34Var2.getLeft(), g34Var2.getY());
            lrVar.b = g34Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (g34Var2.getLeft() << i);
            int measuredHeight = g34Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((h34) lrVar.d).q3;
                if (((ArrayList) lrVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) lrVar.c).size();
                        arrayList2 = (ArrayList) lrVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        g34 g34Var3 = (g34) arrayList2.get(i6);
                        g34Var3.getClass();
                        rn rnVar2 = g34Var3.d;
                        if (rnVar2 != null) {
                            imageReceiver = rnVar2.k;
                        } else {
                            imageReceiver = g34Var3.f;
                        }
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(g34Var3.getAlpha());
                            rn rnVar3 = g34Var3.d;
                            if (rnVar3 != null) {
                                rnVar3.setColorFilter(porterDuffColorFilter);
                            }
                            g34Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                g34Var3.n.x().R(currentTimeMillis);
                            }
                            if (g34Var3.n.l() != null) {
                                g34Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-lrVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) lrVar.c).size()) {
                            g34 g34Var4 = (g34) ((ArrayList) lrVar.c).get(i7);
                            g34Var4.getClass();
                            float scale = g34Var4.getScale();
                            float alpha2 = g34Var4.getAlpha() * alpha;
                            Rect rect2 = cn.Q;
                            int i8 = i7;
                            rect2.set(g34Var4.getPaddingLeft() + ((int) g34Var4.getX()), g34Var4.getPaddingTop(), (g34Var4.getWidth() + ((int) g34Var4.getX())) - g34Var4.getPaddingRight(), g34Var4.getHeight() - g34Var4.getPaddingBottom());
                            rn rnVar4 = g34Var4.d;
                            if (rnVar4 != null) {
                                rnVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = g34Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.i0(rect2);
                            }
                            if (porterDuffColorFilter != null && (rnVar = g34Var4.d) != null) {
                                rnVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                lr.k(canvas, rnVar4, g34Var4, alpha2);
                                canvas.restore();
                            } else {
                                lr.k(canvas, rnVar4, g34Var4, alpha2);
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
            if (childAt2 != null && !(childAt2 instanceof g34) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(gp9 gp9Var) {
        super.setLayoutManager(gp9Var);
        this.i3 = null;
        if (gp9Var instanceof di6) {
            r97 r97Var = new r97(this, (di6) gp9Var);
            this.i3 = r97Var;
            r97Var.i = new e34(this, (byte) 0);
            r97Var.h = new ay3(this, (byte) 4);
        }
    }
}
