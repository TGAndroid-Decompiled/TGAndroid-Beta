package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nkc extends lo9 {
    public final byte a;
    public final ykc b;

    public nkc(ykc ykcVar, byte b) {
        this.a = b;
        this.b = ykcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ykc ykcVar = this.b;
        switch (b) {
            case 0:
                if (ykcVar.i()) {
                    ykcVar.j();
                    return;
                }
                return;
            default:
                if (ykcVar.i()) {
                    ykcVar.j();
                    return;
                }
                return;
        }
    }
}
