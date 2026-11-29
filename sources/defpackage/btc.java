package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class btc extends pn7 {
    public final ViewGroup W1;
    public final View[] X1;
    public final Context Y1;

    public btc(Context context, ViewGroup viewGroup, wqb wqbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, wqbVar);
        this.W1 = viewGroup2;
        this.X1 = viewArr;
        this.Y1 = context2;
    }

    @Override
    public final void P0(float f) {
        super.P0(f);
        if (this.W1 instanceof xlc) {
            this.s0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean V0() {
        return !(this.W1 instanceof xlc);
    }

    @Override
    public final int Z0() {
        return brb.v0(brb.d6, this.J0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.W1 instanceof xlc) {
            View[] viewArr = this.X1;
            if (viewArr[0] == null) {
                f7a f7aVar = new f7a(this, this.Y1);
                viewArr[0] = f7aVar;
                this.b.addView(f7aVar, 0, dve.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.n1.setPadding(0, 0, 0, 0);
        }
    }
}
