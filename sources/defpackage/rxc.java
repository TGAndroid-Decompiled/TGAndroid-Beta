package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class rxc extends xp7 {
    public final ViewGroup S1;
    public final View[] T1;
    public final Context U1;

    public rxc(Context context, ViewGroup viewGroup, hvb hvbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, hvbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof mqc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean P0() {
        return !(this.S1 instanceof mqc);
    }

    @Override
    public final int T0() {
        return lvb.v0(lvb.d6, this.H0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.S1 instanceof mqc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                gba gbaVar = new gba(this, this.U1);
                viewArr[0] = gbaVar;
                this.b.addView(gbaVar, 0, j0f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
