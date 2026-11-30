package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class qu4 extends View {
    public int a;
    public final tu4 b;

    public qu4(tu4 tu4Var, Context context) {
        super(context);
        this.b = tu4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        tu4 tu4Var = this.b;
        ar0 ar0Var = tu4Var.e;
        ArrayList arrayList = tu4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (tu4Var.f0 == tu4.k0) {
                i3 = arrayList.size();
            } else {
                ArrayList arrayList2 = tu4Var.g0;
                if (arrayList2 != null) {
                    int size2 = arrayList2.size() + (tu4Var.d0 ? 1 : 0);
                    if (tu4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (gl.q.y - gl.M(62.0f)) - (((int) (((int) (size / ar0Var.J)) * tu4Var.P)) * ((int) Math.ceil(i3 / ar0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
