package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class b25 extends View {
    public int a;
    public final e25 b;

    public b25(e25 e25Var, Context context) {
        super(context);
        this.b = e25Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        e25 e25Var = this.b;
        z42 z42Var = e25Var.e;
        ArrayList arrayList = e25Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (e25Var.i0 == e25.p0) {
                i3 = arrayList.size();
            } else {
                List list = e25Var.j0;
                if (list != null) {
                    int size2 = list.size() + (e25Var.g0 ? 1 : 0);
                    if (e25Var.h0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (cm.q.y - cm.M(62.0f)) - (((int) (((int) (size / z42Var.J)) * e25Var.S)) * ((int) Math.ceil(i3 / z42Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
