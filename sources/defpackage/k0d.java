package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class k0d extends xr7 {
    public final ViewGroup S1;
    public final View[] T1;
    public final Context U1;

    public k0d(Context context, ViewGroup viewGroup, yxb yxbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, yxbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof dtc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean P0() {
        return !(this.S1 instanceof dtc);
    }

    @Override
    public final int T0() {
        return cyb.u0(cyb.X5, this.H0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.S1 instanceof dtc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                lda ldaVar = new lda(this, this.U1);
                viewArr[0] = ldaVar;
                this.b.addView(ldaVar, 0, h3f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
