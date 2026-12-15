package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ibc extends vg9 {
    public final byte a;
    public final tbc b;

    public ibc(tbc tbcVar, byte b) {
        this.a = b;
        this.b = tbcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        tbc tbcVar = this.b;
        switch (b) {
            case 0:
                if (tbcVar.i()) {
                    tbcVar.j();
                    return;
                }
                return;
            default:
                if (tbcVar.i()) {
                    tbcVar.j();
                    return;
                }
                return;
        }
    }
}
