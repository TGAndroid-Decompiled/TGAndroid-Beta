package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class m16 extends k16 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, ci9 ci9Var) {
        byte b;
        feb febVar = (feb) this;
        if (ci9Var.f == 3) {
            b = 0;
        } else {
            b = febVar.e;
        }
        return k16.m(b, 0);
    }
}
