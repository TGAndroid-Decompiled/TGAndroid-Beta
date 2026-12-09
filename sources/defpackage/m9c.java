package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class m9c extends yf9 {
    public final byte a;
    public final x9c b;

    public m9c(x9c x9cVar, byte b) {
        this.a = b;
        this.b = x9cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        x9c x9cVar = this.b;
        switch (b) {
            case 0:
                if (x9cVar.i()) {
                    x9cVar.j();
                    return;
                }
                return;
            default:
                if (x9cVar.i()) {
                    x9cVar.j();
                    return;
                }
                return;
        }
    }
}
