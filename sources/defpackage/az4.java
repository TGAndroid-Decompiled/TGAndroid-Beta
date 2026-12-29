package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class az4 extends View {
    public int a;
    public final dz4 b;

    public az4(dz4 dz4Var, Context context) {
        super(context);
        this.b = dz4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        dz4 dz4Var = this.b;
        s32 s32Var = dz4Var.e;
        ArrayList arrayList = dz4Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (dz4Var.i0 == dz4.p0) {
                i3 = arrayList.size();
            } else {
                List list = dz4Var.j0;
                if (list != null) {
                    int size2 = list.size() + (dz4Var.g0 ? 1 : 0);
                    if (dz4Var.h0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (nm.q.y - nm.M(62.0f)) - (((int) (((int) (size / s32Var.J)) * dz4Var.S)) * ((int) Math.ceil(i3 / s32Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
