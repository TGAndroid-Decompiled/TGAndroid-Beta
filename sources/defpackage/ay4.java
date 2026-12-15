package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class ay4 extends View {
    public int a;
    public final dy4 b;

    public ay4(dy4 dy4Var, Context context) {
        super(context);
        this.b = dy4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        dy4 dy4Var = this.b;
        js0 js0Var = dy4Var.e;
        ArrayList arrayList = dy4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (dy4Var.f0 == dy4.m0) {
                i3 = arrayList.size();
            } else {
                List list = dy4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (dy4Var.d0 ? 1 : 0);
                    if (dy4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / js0Var.J)) * dy4Var.P)) * ((int) Math.ceil(i3 / js0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
