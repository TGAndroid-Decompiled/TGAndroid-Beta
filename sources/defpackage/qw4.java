package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class qw4 extends View {
    public int a;
    public final tw4 b;

    public qw4(tw4 tw4Var, Context context) {
        super(context);
        this.b = tw4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        tw4 tw4Var = this.b;
        yr0 yr0Var = tw4Var.e;
        ArrayList arrayList = tw4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (tw4Var.f0 == tw4.m0) {
                i3 = arrayList.size();
            } else {
                List list = tw4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (tw4Var.d0 ? 1 : 0);
                    if (tw4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (pl.q.y - pl.M(62.0f)) - (((int) (((int) (size / yr0Var.J)) * tw4Var.P)) * ((int) Math.ceil(i3 / yr0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
