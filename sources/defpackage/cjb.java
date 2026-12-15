package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class cjb extends ug9 {
    public final ejb a;

    public cjb(ejb ejbVar) {
        this.a = ejbVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        this.a.b.invalidate();
    }
}
