package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class bwe extends ag9 {
    public final byte a;
    public final nwe b;

    public bwe(nwe nweVar, byte b) {
        this.a = b;
        this.b = nweVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        nwe nweVar = this.b;
        switch (b) {
            case 0:
                if (nweVar.i()) {
                    nweVar.j();
                    return;
                }
                return;
            default:
                if (nweVar.i()) {
                    nweVar.j();
                    return;
                }
                return;
        }
    }
}
