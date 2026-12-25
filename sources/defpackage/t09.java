package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class t09 extends lo9 {
    public final byte a;
    public final a19 b;

    public t09(a19 a19Var, byte b) {
        this.a = b;
        this.b = a19Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        a19 a19Var = this.b;
        switch (b) {
            case 0:
                a19Var.b.invalidate();
                a19Var.z0();
                return;
            default:
                a19Var.b.invalidate();
                a19Var.z0();
                return;
        }
    }
}
