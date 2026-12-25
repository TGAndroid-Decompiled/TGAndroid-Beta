package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class d35 extends View {
    public int a;
    public final g35 b;

    public d35(g35 g35Var, Context context) {
        super(context);
        this.b = g35Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        g35 g35Var = this.b;
        u52 u52Var = g35Var.e;
        ArrayList arrayList = g35Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (g35Var.i0 == g35.p0) {
                i3 = arrayList.size();
            } else {
                List list = g35Var.j0;
                if (list != null) {
                    int size2 = list.size() + (g35Var.g0 ? 1 : 0);
                    if (g35Var.h0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (cn.q.y - cn.M(62.0f)) - (((int) (((int) (size / u52Var.J)) * g35Var.S)) * ((int) Math.ceil(i3 / u52Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
