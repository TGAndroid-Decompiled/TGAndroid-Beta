package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ona extends ke9 {
    public final ena a;
    public final fna b;
    public final bqa c;

    public ona(bqa bqaVar, ena enaVar, fna fnaVar) {
        this.c = bqaVar;
        this.a = enaVar;
        this.b = fnaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c.e1 = z;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        bqa bqaVar = this.c;
        qpa[] qpaVarArr = bqaVar.w1;
        fna fnaVar = this.b;
        ena enaVar = this.a;
        bqaVar.A(enaVar, (td9) recyclerView, fnaVar);
        if (i2 != 0 && ((i4 = bqaVar.n0[0].F) == 0 || i4 == 5)) {
            qpaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = enaVar.F) == 0 || bqa.m0(i3))) {
            bqa.q1(enaVar, qpaVarArr, true);
        }
        enaVar.h.P0(true);
        if (enaVar.G != null) {
            enaVar.invalidate();
        }
    }
}
