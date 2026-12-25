package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class i76 extends g76 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        byte b;
        cnb cnbVar = (cnb) this;
        if (vo9Var.f == 3) {
            b = 0;
        } else {
            b = cnbVar.e;
        }
        return g76.m(b, 0);
    }
}
