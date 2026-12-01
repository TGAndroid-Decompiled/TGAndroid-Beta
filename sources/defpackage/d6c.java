package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class d6c extends oc9 {
    public final byte a;
    public final o6c b;

    public d6c(o6c o6cVar, byte b) {
        this.a = b;
        this.b = o6cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        o6c o6cVar = this.b;
        switch (b) {
            case 0:
                if (o6cVar.i()) {
                    o6cVar.j();
                    return;
                }
                return;
            default:
                if (o6cVar.i()) {
                    o6cVar.j();
                    return;
                }
                return;
        }
    }
}
