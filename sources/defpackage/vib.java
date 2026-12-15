package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class vib extends rg9 {
    public final xib a;

    public vib(xib xibVar) {
        this.a = xibVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        this.a.b.invalidate();
    }
}
