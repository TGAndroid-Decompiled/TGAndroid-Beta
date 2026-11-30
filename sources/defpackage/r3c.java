package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class r3c extends da9 {
    public final byte a;
    public final c4c b;

    public r3c(c4c c4cVar, byte b) {
        this.a = b;
        this.b = c4cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        c4c c4cVar = this.b;
        switch (b) {
            case 0:
                if (c4cVar.i()) {
                    c4cVar.j();
                    return;
                }
                return;
            default:
                if (c4cVar.i()) {
                    c4cVar.j();
                    return;
                }
                return;
        }
    }
}
