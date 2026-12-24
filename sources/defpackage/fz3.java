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
public final class fz3 extends bi9 {
    public static final int o3 = 0;
    public q37 f3;
    public boolean g3;
    public float h3;
    public float i3;
    public boolean j3;
    public final SparseArray k3;
    public final ArrayList l3;
    public final kq m3;
    public final PorterDuffColorFilter n3;

    public fz3(Context context) {
        super(context, null);
        this.j3 = false;
        this.k3 = new SparseArray();
        this.l3 = new ArrayList();
        this.m3 = new kq(this, (byte) 4);
        this.n3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void H1(int i, int i2) {
        int i3;
        if (this.f3 != null && (getLayoutManager() instanceof jc5)) {
            jc5 jc5Var = (jc5) getLayoutManager();
            View m = jc5Var.m(i);
            int K0 = jc5Var.K0();
            if ((m == null && Math.abs(i - K0) > jc5Var.J * 9.0f) || !hqa.c()) {
                q37 q37Var = this.f3;
                if (jc5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                q37Var.b = i3;
                this.f3.d(i, i2, false, false);
                return;
            }
            dz3 dz3Var = new dz3((byte) 0, getContext(), this);
            dz3Var.a = i;
            dz3Var.p = i2;
            jc5Var.v0(dz3Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        int i;
        kq kqVar;
        ArrayList arrayList2;
        qm qmVar;
        ImageReceiver imageReceiver;
        int top;
        ArrayList arrayList3;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        float f = 0.0f;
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
            dw2 dw2Var = this.n2;
            if (dw2Var != null) {
                dw2Var.accept(canvas);
            }
            this.C1.draw(canvas);
            canvas.restore();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.k3;
            int size = sparseArray.size();
            arrayList = this.l3;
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
            if (childAt instanceof ez3) {
                ez3 ez3Var = (ez3) childAt;
                if (ez3Var.getY() < this.i3 && ez3Var.getY() + ez3Var.getHeight() > this.h3) {
                    if (this.j3) {
                        top = (int) ez3Var.getY();
                    } else {
                        top = ez3Var.getTop();
                    }
                    ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                    if (arrayList5 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList3 = (ArrayList) ho4.l(1, arrayList);
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        arrayList5 = arrayList3;
                        sparseArray.put(top, arrayList5);
                    }
                    arrayList5.add(ez3Var);
                }
            }
            i4++;
        }
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        int i5 = 0;
        while (true) {
            int size2 = sparseArray.size();
            kqVar = this.m3;
            if (i5 >= size2) {
                break;
            }
            ArrayList arrayList6 = (ArrayList) sparseArray.valueAt(i5);
            ez3 ez3Var2 = (ez3) arrayList6.get(i2);
            kqVar.c = arrayList6;
            canvas.save();
            canvas.translate(ez3Var2.getLeft(), ez3Var2.getY());
            kqVar.b = ez3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (ez3Var2.getLeft() << i);
            int measuredHeight = ez3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((fz3) kqVar.d).n3;
                if (((ArrayList) kqVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) kqVar.c).size();
                        arrayList2 = (ArrayList) kqVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        ez3 ez3Var3 = (ez3) arrayList2.get(i6);
                        ez3Var3.getClass();
                        qm qmVar2 = ez3Var3.d;
                        if (qmVar2 != null) {
                            imageReceiver = qmVar2.k;
                        } else {
                            imageReceiver = ez3Var3.f;
                        }
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(ez3Var3.getAlpha());
                            qm qmVar3 = ez3Var3.d;
                            if (qmVar3 != null) {
                                qmVar3.setColorFilter(porterDuffColorFilter);
                            }
                            ez3Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                ez3Var3.n.x().R(currentTimeMillis);
                            }
                            if (ez3Var3.n.l() != null) {
                                ez3Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-kqVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) kqVar.c).size()) {
                            ez3 ez3Var4 = (ez3) ((ArrayList) kqVar.c).get(i7);
                            ez3Var4.getClass();
                            float scale = ez3Var4.getScale();
                            float alpha2 = ez3Var4.getAlpha() * alpha;
                            Rect rect2 = bm.Q;
                            int i8 = i7;
                            rect2.set(ez3Var4.getPaddingLeft() + ((int) ez3Var4.getX()), ez3Var4.getPaddingTop(), (ez3Var4.getWidth() + ((int) ez3Var4.getX())) - ez3Var4.getPaddingRight(), ez3Var4.getHeight() - ez3Var4.getPaddingBottom());
                            qm qmVar4 = ez3Var4.d;
                            if (qmVar4 != null) {
                                qmVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = ez3Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.h0(rect2);
                            }
                            if (porterDuffColorFilter != null && (qmVar = ez3Var4.d) != null) {
                                qmVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                kq.j(canvas, qmVar4, ez3Var4, alpha2);
                                canvas.restore();
                            } else {
                                kq.j(canvas, qmVar4, ez3Var4, alpha2);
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
        kqVar.c = null;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2 != null && !(childAt2 instanceof ez3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(ni9 ni9Var) {
        super.setLayoutManager(ni9Var);
        this.f3 = null;
        if (ni9Var instanceof cc6) {
            q37 q37Var = new q37(this, (cc6) ni9Var);
            this.f3 = q37Var;
            q37Var.i = new cz3(this, (byte) 0);
            q37Var.h = new dx3(this, (byte) 3);
        }
    }
}
