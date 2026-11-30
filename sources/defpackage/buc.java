package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class buc extends wn7 {
    public final ViewGroup W1;
    public final View[] X1;
    public final Context Y1;

    public buc(Context context, ViewGroup viewGroup, trb trbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, trbVar);
        this.W1 = viewGroup2;
        this.X1 = viewArr;
        this.Y1 = context2;
    }

    @Override
    public final void P0(float f) {
        super.P0(f);
        if (this.W1 instanceof umc) {
            this.s0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean V0() {
        return !(this.W1 instanceof umc);
    }

    @Override
    public final int Z0() {
        return xrb.v0(xrb.d6, this.J0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.W1 instanceof umc) {
            View[] viewArr = this.X1;
            if (viewArr[0] == null) {
                f8a f8aVar = new f8a(this, this.Y1);
                viewArr[0] = f8aVar;
                this.b.addView(f8aVar, 0, rwe.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.n1.setPadding(0, 0, 0, 0);
        }
    }
}
