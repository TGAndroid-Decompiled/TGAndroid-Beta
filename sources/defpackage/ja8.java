package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ja8 extends ue9 {
    public final boolean a;
    public final pa8 b;

    public ja8(pa8 pa8Var, int i) {
        this.b = pa8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o4b o4bVar;
        pa8 pa8Var = this.b;
        pa8Var.h();
        if (pa8Var.L != null) {
            if (pa8Var.K != null && pa8Var.b()) {
                pa8Var.K.o(false);
                return;
            }
            return;
        }
        wa8 wa8Var = pa8Var.q0;
        if (this.a) {
            o4bVar = wa8Var.c;
        } else {
            o4bVar = wa8Var.b;
        }
        if (o4bVar != null && pa8Var.b()) {
            o4bVar.a();
        }
    }
}
