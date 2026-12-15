package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class v06 extends t06 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, bh9 bh9Var) {
        byte b;
        feb febVar = (feb) this;
        if (bh9Var.f == 3) {
            b = 0;
        } else {
            b = febVar.e;
        }
        return t06.m(b, 0);
    }
}
