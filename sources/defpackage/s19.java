package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class s19 extends lp9 {
    public final byte a;
    public final z19 b;

    public s19(z19 z19Var, byte b) {
        this.a = b;
        this.b = z19Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                z19Var.b.invalidate();
                z19Var.z0();
                return;
            default:
                z19Var.b.invalidate();
                z19Var.z0();
                return;
        }
    }
}
