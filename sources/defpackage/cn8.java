package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class cn8 extends na9 {
    public final byte a;
    public final jn8 b;

    public cn8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                jn8Var.b.invalidate();
                jn8Var.E0();
                return;
            default:
                jn8Var.b.invalidate();
                jn8Var.E0();
                return;
        }
    }
}
