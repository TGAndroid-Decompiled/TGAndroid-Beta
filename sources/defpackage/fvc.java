package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class fvc extends wo7 {
    public final ViewGroup S1;
    public final View[] T1;
    public final Context U1;

    public fvc(Context context, ViewGroup viewGroup, atb atbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, atbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof boc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean P0() {
        return !(this.S1 instanceof boc);
    }

    @Override
    public final int T0() {
        return etb.v0(etb.d6, this.H0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.S1 instanceof boc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                j9a j9aVar = new j9a(this, this.U1);
                viewArr[0] = j9aVar;
                this.b.addView(j9aVar, 0, vxe.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
