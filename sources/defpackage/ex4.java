package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class ex4 extends View {
    public int a;
    public final hx4 b;

    public ex4(hx4 hx4Var, Context context) {
        super(context);
        this.b = hx4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        hx4 hx4Var = this.b;
        ds0 ds0Var = hx4Var.e;
        ArrayList arrayList = hx4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (hx4Var.f0 == hx4.m0) {
                i3 = arrayList.size();
            } else {
                List list = hx4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (hx4Var.d0 ? 1 : 0);
                    if (hx4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (ul.q.y - ul.M(62.0f)) - (((int) (((int) (size / ds0Var.J)) * hx4Var.P)) * ((int) Math.ceil(i3 / ds0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
