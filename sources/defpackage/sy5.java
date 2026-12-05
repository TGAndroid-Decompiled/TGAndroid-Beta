package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class sy5 extends qy5 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, ue9 ue9Var) {
        byte b;
        sbb sbbVar = (sbb) this;
        if (ue9Var.f == 3) {
            b = 0;
        } else {
            b = sbbVar.e;
        }
        return qy5.m(b, 0);
    }
}
