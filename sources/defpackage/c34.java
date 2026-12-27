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
public final class c34 extends oo9 {
    public static final int r3 = 0;
    public j97 i3;
    public boolean j3;
    public float k3;
    public float l3;
    public boolean m3;
    public final SparseArray n3;
    public final ArrayList o3;
    public final jr p3;
    public final PorterDuffColorFilter q3;

    public c34(Context context) {
        super(context, null);
        this.m3 = false;
        this.n3 = new SparseArray();
        this.o3 = new ArrayList();
        this.p3 = new jr(this, (byte) 4);
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void I1(int i, int i2) {
        int i3;
        if (this.i3 != null && (getLayoutManager() instanceof rh5)) {
            rh5 rh5Var = (rh5) getLayoutManager();
            View m = rh5Var.m(i);
            int K0 = rh5Var.K0();
            if ((m == null && Math.abs(i - K0) > rh5Var.J * 9.0f) || !pxa.c()) {
                j97 j97Var = this.i3;
                if (rh5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                j97Var.b = i3;
                this.i3.d(i, i2, false, false);
                return;
            }
            a34 a34Var = new a34((byte) 0, getContext(), this);
            a34Var.a = i;
            a34Var.p = i2;
            rh5Var.v0(a34Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        int i;
        jr jrVar;
        ArrayList arrayList2;
        pn pnVar;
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
            gy2 gy2Var = this.q2;
            if (gy2Var != null) {
                gy2Var.accept(canvas);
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
            if (childAt instanceof b34) {
                b34 b34Var = (b34) childAt;
                if (b34Var.getY() < this.l3 && b34Var.getY() + b34Var.getHeight() > this.k3) {
                    if (this.m3) {
                        top = (int) b34Var.getY();
                    } else {
                        top = b34Var.getTop();
                    }
                    ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                    if (arrayList5 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList3 = (ArrayList) kl4.n(1, arrayList);
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        arrayList5 = arrayList3;
                        sparseArray.put(top, arrayList5);
                    }
                    arrayList5.add(b34Var);
                }
            }
            i4++;
        }
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        int i5 = 0;
        while (true) {
            int size2 = sparseArray.size();
            jrVar = this.p3;
            if (i5 >= size2) {
                break;
            }
            ArrayList arrayList6 = (ArrayList) sparseArray.valueAt(i5);
            b34 b34Var2 = (b34) arrayList6.get(i2);
            jrVar.c = arrayList6;
            canvas.save();
            canvas.translate(b34Var2.getLeft(), b34Var2.getY());
            jrVar.b = b34Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (b34Var2.getLeft() << i);
            int measuredHeight = b34Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((c34) jrVar.d).q3;
                if (((ArrayList) jrVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) jrVar.c).size();
                        arrayList2 = (ArrayList) jrVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        b34 b34Var3 = (b34) arrayList2.get(i6);
                        b34Var3.getClass();
                        pn pnVar2 = b34Var3.d;
                        if (pnVar2 != null) {
                            imageReceiver = pnVar2.k;
                        } else {
                            imageReceiver = b34Var3.f;
                        }
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(b34Var3.getAlpha());
                            pn pnVar3 = b34Var3.d;
                            if (pnVar3 != null) {
                                pnVar3.setColorFilter(porterDuffColorFilter);
                            }
                            b34Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                b34Var3.n.x().R(currentTimeMillis);
                            }
                            if (b34Var3.n.l() != null) {
                                b34Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-jrVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) jrVar.c).size()) {
                            b34 b34Var4 = (b34) ((ArrayList) jrVar.c).get(i7);
                            b34Var4.getClass();
                            float scale = b34Var4.getScale();
                            float alpha2 = b34Var4.getAlpha() * alpha;
                            Rect rect2 = an.Q;
                            int i8 = i7;
                            rect2.set(b34Var4.getPaddingLeft() + ((int) b34Var4.getX()), b34Var4.getPaddingTop(), (b34Var4.getWidth() + ((int) b34Var4.getX())) - b34Var4.getPaddingRight(), b34Var4.getHeight() - b34Var4.getPaddingBottom());
                            pn pnVar4 = b34Var4.d;
                            if (pnVar4 != null) {
                                pnVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = b34Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.i0(rect2);
                            }
                            if (porterDuffColorFilter != null && (pnVar = b34Var4.d) != null) {
                                pnVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                jr.k(canvas, pnVar4, b34Var4, alpha2);
                                canvas.restore();
                            } else {
                                jr.k(canvas, pnVar4, b34Var4, alpha2);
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
        jrVar.c = null;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2 != null && !(childAt2 instanceof b34) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(ap9 ap9Var) {
        super.setLayoutManager(ap9Var);
        this.i3 = null;
        if (ap9Var instanceof xh6) {
            j97 j97Var = new j97(this, (xh6) ap9Var);
            this.i3 = j97Var;
            j97Var.i = new z24(this, (byte) 0);
            j97Var.h = new ux3(this, (byte) 4);
        }
    }
}
