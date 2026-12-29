package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gze extends sh9 {
    public final byte a;
    public final rze b;

    public gze(rze rzeVar, byte b) {
        this.a = b;
        this.b = rzeVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        rze rzeVar = this.b;
        switch (b) {
            case 0:
                if (rzeVar.i()) {
                    rzeVar.j();
                    return;
                }
                return;
            default:
                if (rzeVar.i()) {
                    rzeVar.j();
                    return;
                }
                return;
        }
    }
}
