package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class bvc extends vo7 {
    public final ViewGroup S1;
    public final View[] T1;
    public final Context U1;

    public bvc(Context context, ViewGroup viewGroup, vsb vsbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, vsbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof unc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean P0() {
        return !(this.S1 instanceof unc);
    }

    @Override
    public final int T0() {
        return zsb.v0(zsb.d6, this.H0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.S1 instanceof unc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                f9a f9aVar = new f9a(this, this.U1);
                viewArr[0] = f9aVar;
                this.b.addView(f9aVar, 0, rxe.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
