package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class d76 extends b76 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, pp9 pp9Var) {
        byte b;
        unb unbVar = (unb) this;
        if (pp9Var.f == 3) {
            b = 0;
        } else {
            b = unbVar.e;
        }
        return b76.m(b, 0);
    }
}
