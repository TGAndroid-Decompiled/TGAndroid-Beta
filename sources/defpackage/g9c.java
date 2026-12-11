package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class g9c extends pf9 {
    public final byte a;
    public final r9c b;

    public g9c(r9c r9cVar, byte b) {
        this.a = b;
        this.b = r9cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        r9c r9cVar = this.b;
        switch (b) {
            case 0:
                if (r9cVar.i()) {
                    r9cVar.j();
                    return;
                }
                return;
            default:
                if (r9cVar.i()) {
                    r9cVar.j();
                    return;
                }
                return;
        }
    }
}
