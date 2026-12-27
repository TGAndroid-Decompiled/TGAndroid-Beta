package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class pd2 extends oo9 {
    public final zc i3;
    public boolean j3;
    public final Paint k3;
    public final qd2 l3;

    public pd2(qd2 qd2Var, Context context) {
        super(context, null);
        this.l3 = qd2Var;
        this.j3 = false;
        this.k3 = new Paint(1);
        zc zcVar = new zc(this, (byte) 3);
        this.i3 = zcVar;
        setAdapter(zcVar);
        setLayoutManager(new xh6());
        setOnItemClickListener(new od2(this));
        new e76(new i40(this, (byte) 4)).h(this);
    }

    public final void I1(cgc cgcVar, boolean z, boolean z2) {
        cgc cgcVar2;
        int min;
        qd2 qd2Var = this.l3;
        ArrayList arrayList = qd2Var.R;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == cgcVar) {
                int i3 = i2 + 1;
                if (i2 >= 0 && i2 < arrayList.size() && (cgcVar2 = (cgc) arrayList.get(i2)) != null) {
                    int i4 = -1;
                    if (cgcVar2.active != z) {
                        cgcVar2.active = z;
                        if (z) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList.size()) {
                                    if (!((cgc) arrayList.get(i5)).active) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    i5 = -1;
                                    break;
                                }
                            }
                            if (i5 >= 0) {
                                min = Math.max(0, i5 - 1);
                                i4 = min + 1;
                            }
                        } else {
                            int i6 = -1;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                if (((cgc) arrayList.get(i7)).active) {
                                    i6 = i7;
                                }
                            }
                            if (i6 >= 0) {
                                min = Math.min(arrayList.size() - 1, i6 + 1);
                                i4 = min + 1;
                            }
                        }
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= getChildCount()) {
                            break;
                        }
                        View childAt = getChildAt(i8);
                        if (RecyclerView.U(childAt) == i3) {
                            if (z2) {
                                an.E3(childAt);
                            }
                            if (childAt instanceof qh1) {
                                qh1 qh1Var = (qh1) childAt;
                                qh1Var.setLoading(qd2Var.T.contains(cgcVar2.username));
                                cgc cgcVar3 = qh1Var.w;
                                if (cgcVar3 != null) {
                                    qh1Var.a(cgcVar3, qh1Var.x, true, qh1Var.y);
                                }
                            }
                        } else {
                            i8++;
                        }
                    }
                    if (i4 >= 0 && i3 != i4) {
                        int i9 = i4 - 1;
                        zc zcVar = this.i3;
                        ArrayList arrayList2 = ((pd2) zcVar.d).l3.R;
                        if (i2 < arrayList2.size() && i9 < arrayList2.size()) {
                            arrayList2.add(i9, (cgc) arrayList2.remove(i2));
                            zcVar.j(i3, i4);
                            while (i < arrayList2.size()) {
                                i++;
                                zcVar.g(i);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int U;
        int size = this.l3.R.size();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && (U = RecyclerView.U(childAt)) >= 1 && U <= size) {
                i = Math.min(childAt.getTop(), i);
                i2 = Math.max(childAt.getBottom(), i2);
            }
        }
        if (i < i2) {
            int u0 = ord.u0(ord.X5, this.r2);
            Paint paint = this.k3;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, i, getWidth(), i2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, -2137483649);
    }
}
