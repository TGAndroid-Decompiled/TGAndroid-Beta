package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class tjc extends sn9 {
    public final byte a;
    public final ekc b;

    public tjc(ekc ekcVar, byte b) {
        this.a = b;
        this.b = ekcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ekc ekcVar = this.b;
        switch (b) {
            case 0:
                if (ekcVar.i()) {
                    ekcVar.j();
                    return;
                }
                return;
            default:
                if (ekcVar.i()) {
                    ekcVar.j();
                    return;
                }
                return;
        }
    }
}
