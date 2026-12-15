package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kbc extends xg9 {
    public final byte a;
    public final vbc b;

    public kbc(vbc vbcVar, byte b) {
        this.a = b;
        this.b = vbcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        vbc vbcVar = this.b;
        switch (b) {
            case 0:
                if (vbcVar.i()) {
                    vbcVar.j();
                    return;
                }
                return;
            default:
                if (vbcVar.i()) {
                    vbcVar.j();
                    return;
                }
                return;
        }
    }
}
