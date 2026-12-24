package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class flb extends si9 {
    public final hlb a;

    public flb(hlb hlbVar) {
        this.a = hlbVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        this.a.b.invalidate();
    }
}
