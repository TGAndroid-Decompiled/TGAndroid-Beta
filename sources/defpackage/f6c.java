package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class f6c extends pc9 {
    public final byte a;
    public final q6c b;

    public f6c(q6c q6cVar, byte b) {
        this.a = b;
        this.b = q6cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        q6c q6cVar = this.b;
        switch (b) {
            case 0:
                if (q6cVar.i()) {
                    q6cVar.j();
                    return;
                }
                return;
            default:
                if (q6cVar.i()) {
                    q6cVar.j();
                    return;
                }
                return;
        }
    }
}
