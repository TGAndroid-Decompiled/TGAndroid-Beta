package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class kw4 extends View {
    public int a;
    public final nw4 b;

    public kw4(nw4 nw4Var, Context context) {
        super(context);
        this.b = nw4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        nw4 nw4Var = this.b;
        o22 o22Var = nw4Var.e;
        ArrayList arrayList = nw4Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (nw4Var.i0 == nw4.p0) {
                i3 = arrayList.size();
            } else {
                List list = nw4Var.j0;
                if (list != null) {
                    int size2 = list.size() + (nw4Var.g0 ? 1 : 0);
                    if (nw4Var.h0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (pm.q.y - pm.M(62.0f)) - (((int) (((int) (size / o22Var.J)) * nw4Var.S)) * ((int) Math.ceil(i3 / o22Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
