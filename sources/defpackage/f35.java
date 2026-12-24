package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class f35 extends View {
    public int a;
    public final i35 b;

    public f35(i35 i35Var, Context context) {
        super(context);
        this.b = i35Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        i35 i35Var = this.b;
        w52 w52Var = i35Var.e;
        ArrayList arrayList = i35Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (i35Var.i0 == i35.p0) {
                i3 = arrayList.size();
            } else {
                List list = i35Var.j0;
                if (list != null) {
                    int size2 = list.size() + (i35Var.g0 ? 1 : 0);
                    if (i35Var.h0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (cn.q.y - cn.M(62.0f)) - (((int) (((int) (size / w52Var.J)) * i35Var.S)) * ((int) Math.ceil(i3 / w52Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
