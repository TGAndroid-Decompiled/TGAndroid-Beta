package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class pw4 extends View {
    public int a;
    public final sw4 b;

    public pw4(sw4 sw4Var, Context context) {
        super(context);
        this.b = sw4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        sw4 sw4Var = this.b;
        xr0 xr0Var = sw4Var.e;
        ArrayList arrayList = sw4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (sw4Var.f0 == sw4.m0) {
                i3 = arrayList.size();
            } else {
                List list = sw4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (sw4Var.d0 ? 1 : 0);
                    if (sw4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (ol.q.y - ol.M(62.0f)) - (((int) (((int) (size / xr0Var.J)) * sw4Var.P)) * ((int) Math.ceil(i3 / xr0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
