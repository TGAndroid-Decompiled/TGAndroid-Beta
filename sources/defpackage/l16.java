package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class l16 extends j16 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        byte b;
        ggb ggbVar = (ggb) this;
        if (cj9Var.f == 3) {
            b = 0;
        } else {
            b = ggbVar.e;
        }
        return j16.m(b, 0);
    }
}
