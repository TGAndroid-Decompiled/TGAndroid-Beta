package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class b5e extends fp9 {
    public final byte a;
    public final m5e b;

    public b5e(m5e m5eVar, byte b) {
        this.a = b;
        this.b = m5eVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        m5e m5eVar = this.b;
        switch (b) {
            case 0:
                if (m5eVar.i()) {
                    m5eVar.j();
                    return;
                }
                return;
            default:
                if (m5eVar.i()) {
                    m5eVar.j();
                    return;
                }
                return;
        }
    }
}
