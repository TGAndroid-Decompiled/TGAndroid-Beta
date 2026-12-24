package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class ey4 extends View {
    public int a;
    public final hy4 b;

    public ey4(hy4 hy4Var, Context context) {
        super(context);
        this.b = hy4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        hy4 hy4Var = this.b;
        r32 r32Var = hy4Var.e;
        ArrayList arrayList = hy4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (hy4Var.f0 == hy4.m0) {
                i3 = arrayList.size();
            } else {
                List list = hy4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (hy4Var.d0 ? 1 : 0);
                    if (hy4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / r32Var.J)) * hy4Var.P)) * ((int) Math.ceil(i3 / r32Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
