package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class fa2 extends rb9 {
    public static final int m3 = 0;
    public final xc i3;
    public boolean j3;
    public final Paint k3;
    public final ga2 l3;

    public fa2(ga2 ga2Var, Context context) {
        super(context, null);
        this.l3 = ga2Var;
        this.j3 = false;
        this.k3 = new Paint(1);
        xc xcVar = new xc(this, (byte) 3);
        this.i3 = xcVar;
        setAdapter(xcVar);
        setLayoutManager(new l86());
        setOnItemClickListener(new qf1(this, (byte) 1));
        new cy5(new o30(this, (byte) 4)).h(this);
    }

    public final void I1(sad sadVar, boolean z, boolean z2) {
        sad sadVar2;
        int min;
        ga2 ga2Var = this.l3;
        ArrayList arrayList = ga2Var.R;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == sadVar) {
                int i3 = i2 + 1;
                if (i2 >= 0 && i2 < arrayList.size() && (sadVar2 = (sad) arrayList.get(i2)) != null) {
                    int i4 = -1;
                    if (sadVar2.active != z) {
                        sadVar2.active = z;
                        if (z) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList.size()) {
                                    if (!((sad) arrayList.get(i5)).active) {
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
                                if (((sad) arrayList.get(i7)).active) {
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
                                pm.E3(childAt);
                            }
                            if (childAt instanceof uf1) {
                                uf1 uf1Var = (uf1) childAt;
                                uf1Var.setLoading(ga2Var.T.contains(sadVar2.username));
                                sad sadVar3 = uf1Var.w;
                                if (sadVar3 != null) {
                                    uf1Var.a(sadVar3, uf1Var.x, true, uf1Var.y);
                                }
                            }
                        } else {
                            i8++;
                        }
                    }
                    if (i4 >= 0 && i3 != i4) {
                        int i9 = i4 - 1;
                        xc xcVar = this.i3;
                        ArrayList arrayList2 = ((fa2) xcVar.d).l3.R;
                        if (i2 < arrayList2.size() && i9 < arrayList2.size()) {
                            arrayList2.add(i9, (sad) arrayList2.remove(i2));
                            xcVar.j(i3, i4);
                            while (i < arrayList2.size()) {
                                i++;
                                xcVar.g(i);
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
            int u0 = ave.u0(ave.X5, this.r2);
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
