package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class mx5 extends kx5 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, vc9 vc9Var) {
        byte b;
        j9b j9bVar = (j9b) this;
        if (vc9Var.f == 3) {
            b = 0;
        } else {
            b = j9bVar.e;
        }
        return kx5.m(b, 0);
    }
}
