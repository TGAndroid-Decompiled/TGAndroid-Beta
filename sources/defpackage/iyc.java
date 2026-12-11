package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class iyc extends yq7 {
    public final ViewGroup S1;
    public final View[] T1;
    public final Context U1;

    public iyc(Context context, ViewGroup viewGroup, ewb ewbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, ewbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof crc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean P0() {
        return !(this.S1 instanceof crc);
    }

    @Override
    public final int T0() {
        return jwb.w0(jwb.d6, this.H0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.S1 instanceof crc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                eca ecaVar = new eca(this, this.U1);
                viewArr[0] = ecaVar;
                this.b.addView(ecaVar, 0, b1f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
