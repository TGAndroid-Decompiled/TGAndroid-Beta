package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class a16 extends y06 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, hh9 hh9Var) {
        byte b;
        leb lebVar = (leb) this;
        if (hh9Var.f == 3) {
            b = 0;
        } else {
            b = lebVar.e;
        }
        return y06.m(b, 0);
    }
}
