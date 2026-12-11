package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class hx4 extends View {
    public int a;
    public final kx4 b;

    public hx4(kx4 kx4Var, Context context) {
        super(context);
        this.b = kx4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        kx4 kx4Var = this.b;
        js0 js0Var = kx4Var.e;
        ArrayList arrayList = kx4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (kx4Var.f0 == kx4.m0) {
                i3 = arrayList.size();
            } else {
                List list = kx4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (kx4Var.d0 ? 1 : 0);
                    if (kx4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (am.q.y - am.M(62.0f)) - (((int) (((int) (size / js0Var.J)) * kx4Var.P)) * ((int) Math.ceil(i3 / js0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
