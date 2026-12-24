package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class us3 extends vh0 {
    public zs3 d;

    @Override
    public final gi9 a() {
        zs3 zs3Var = new zs3(znc.t0, this.a);
        this.d = zs3Var;
        zs3Var.r = this;
        return zs3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zs3 zs3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = zs3Var.f;
        bt3 bt3Var = new bt3(context, zs3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            bt3Var.a((at3) arrayList.get(i4));
            bt3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((at3) arrayList.get(i4)).e = i3;
            i3 += bt3Var.getMeasuredHeight();
        }
        zs3Var.n = i3;
    }
}
