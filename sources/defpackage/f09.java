package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class f09 extends sn9 {
    public final byte a;
    public final m09 b;

    public f09(m09 m09Var, byte b) {
        this.a = b;
        this.b = m09Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        m09 m09Var = this.b;
        switch (b) {
            case 0:
                m09Var.b.invalidate();
                m09Var.x0();
                return;
            default:
                m09Var.b.invalidate();
                m09Var.x0();
                return;
        }
    }
}
