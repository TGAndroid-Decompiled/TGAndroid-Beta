package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class p7f extends hc9 {
    public final byte a;
    public final z7f b;

    public p7f(z7f z7fVar, byte b) {
        this.a = b;
        this.b = z7fVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        z7f z7fVar = this.b;
        switch (b) {
            case 0:
                if (z7fVar.i()) {
                    z7fVar.j();
                    return;
                }
                return;
            default:
                if (z7fVar.i()) {
                    z7fVar.j();
                    return;
                }
                return;
        }
    }
}
