package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gbc extends ug9 {
    public final byte a;
    public final rbc b;

    public gbc(rbc rbcVar, byte b) {
        this.a = b;
        this.b = rbcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        rbc rbcVar = this.b;
        switch (b) {
            case 0:
                if (rbcVar.i()) {
                    rbcVar.j();
                    return;
                }
                return;
            default:
                if (rbcVar.i()) {
                    rbcVar.j();
                    return;
                }
                return;
        }
    }
}
