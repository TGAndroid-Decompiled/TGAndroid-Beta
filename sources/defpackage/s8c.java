package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class s8c extends ue9 {
    public final byte a;
    public final d9c b;

    public s8c(d9c d9cVar, byte b) {
        this.a = b;
        this.b = d9cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        d9c d9cVar = this.b;
        switch (b) {
            case 0:
                if (d9cVar.i()) {
                    d9cVar.j();
                    return;
                }
                return;
            default:
                if (d9cVar.i()) {
                    d9cVar.j();
                    return;
                }
                return;
        }
    }
}
