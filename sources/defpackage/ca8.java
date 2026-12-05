package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ca8 extends ke9 {
    public final boolean a;
    public final ia8 b;

    public ca8(ia8 ia8Var, int i) {
        this.b = ia8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        f4b f4bVar;
        ia8 ia8Var = this.b;
        ia8Var.h();
        if (ia8Var.L != null) {
            if (ia8Var.K != null && ia8Var.b()) {
                ia8Var.K.o(false);
                return;
            }
            return;
        }
        pa8 pa8Var = ia8Var.q0;
        if (this.a) {
            f4bVar = pa8Var.c;
        } else {
            f4bVar = pa8Var.b;
        }
        if (f4bVar != null && ia8Var.b()) {
            f4bVar.a();
        }
    }
}
