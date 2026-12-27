package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gza extends fp9 {
    public final yya a;
    public final zya b;
    public final s1b c;

    public gza(s1b s1bVar, yya yyaVar, zya zyaVar) {
        this.c = s1bVar;
        this.a = yyaVar;
        this.b = zyaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c.U0 = z;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        s1b s1bVar = this.c;
        h1b[] h1bVarArr = s1bVar.i1;
        zya zyaVar = this.b;
        yya yyaVar = this.a;
        s1bVar.A(yyaVar, (oo9) recyclerView, zyaVar);
        if (i2 != 0 && ((i4 = s1bVar.b0[0].y) == 0 || i4 == 5)) {
            h1bVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = yyaVar.y) == 0 || s1b.m0(i3))) {
            s1b.s1(yyaVar, h1bVarArr, true);
        }
        yyaVar.h.S0(true);
        if (yyaVar.H != null) {
            yyaVar.invalidate();
        }
    }
}
