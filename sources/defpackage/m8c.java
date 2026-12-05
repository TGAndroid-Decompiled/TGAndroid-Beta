package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class m8c extends ke9 {
    public final byte a;
    public final x8c b;

    public m8c(x8c x8cVar, byte b) {
        this.a = b;
        this.b = x8cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        x8c x8cVar = this.b;
        switch (b) {
            case 0:
                if (x8cVar.i()) {
                    x8cVar.j();
                    return;
                }
                return;
            default:
                if (x8cVar.i()) {
                    x8cVar.j();
                    return;
                }
                return;
        }
    }
}
