package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class rsc extends um7 {
    public final ViewGroup W1;
    public final View[] X1;
    public final Context Y1;

    public rsc(Context context, ViewGroup viewGroup, kqb kqbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, kqbVar);
        this.W1 = viewGroup2;
        this.X1 = viewArr;
        this.Y1 = context2;
    }

    @Override
    public final void P0(float f) {
        super.P0(f);
        if (this.W1 instanceof mlc) {
            this.s0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean V0() {
        return !(this.W1 instanceof mlc);
    }

    @Override
    public final int Z0() {
        return pqb.v0(pqb.d6, this.J0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.W1 instanceof mlc) {
            View[] viewArr = this.X1;
            if (viewArr[0] == null) {
                y6a y6aVar = new y6a(this, this.Y1);
                viewArr[0] = y6aVar;
                this.b.addView(y6aVar, 0, que.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.n1.setPadding(0, 0, 0, 0);
        }
    }
}
