package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class a6c extends lc9 {
    public final byte a;
    public final l6c b;

    public a6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                if (l6cVar.i()) {
                    l6cVar.j();
                    return;
                }
                return;
            default:
                if (l6cVar.i()) {
                    l6cVar.j();
                    return;
                }
                return;
        }
    }
}
