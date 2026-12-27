package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class qwe extends lz7 {
    public final ViewGroup V1;
    public final View[] W1;
    public final Context X1;

    public qwe(Context context, ViewGroup viewGroup, krd krdVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, krdVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof fpe) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean Q0() {
        return !(this.V1 instanceof fpe);
    }

    @Override
    public final int U0() {
        return ord.u0(ord.X5, this.K0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.V1 instanceof fpe) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                sma smaVar = new sma(this, this.X1);
                viewArr[0] = smaVar;
                this.b.addView(smaVar, 0, tzg.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
