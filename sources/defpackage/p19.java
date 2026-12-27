package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class p19 extends fp9 {
    public final byte a;
    public final w19 b;

    public p19(w19 w19Var, byte b) {
        this.a = b;
        this.b = w19Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        w19 w19Var = this.b;
        switch (b) {
            case 0:
                w19Var.b.invalidate();
                w19Var.z0();
                return;
            default:
                w19Var.b.invalidate();
                w19Var.z0();
                return;
        }
    }
}
