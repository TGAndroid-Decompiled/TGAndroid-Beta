package defpackage;
public final class dia implements wy {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final et4 d;
    public final et4 e;
    public boolean f;
    public boolean g;
    public final fia h;

    public dia(fia fiaVar, long j) {
        boolean z;
        boolean z2;
        this.h = fiaVar;
        this.a = j;
        boolean z3 = false;
        if (!fiaVar.y && !fiaVar.b.contains(1)) {
            z = false;
        } else {
            z = true;
        }
        this.b = z;
        if (!fiaVar.z && !fiaVar.b.contains(2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.c = z2;
        wyh.q((z || z2) ? true : z3);
        dt4 dt4Var = new dt4();
        dt4Var.s = xn7.n("audio/raw");
        this.d = new et4(dt4Var);
        dt4 dt4Var2 = new dt4();
        dt4Var2.s = xn7.n("audio/raw");
        dt4Var2.O = 44100;
        dt4Var2.M = 2;
        dt4Var2.P = 2;
        this.e = new et4(dt4Var2);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dia.a():void");
    }

    @Override
    public final int b(i50 i50Var) {
        boolean z;
        boolean z2 = true;
        if (this.b && !this.f) {
            z = true;
        } else {
            z = false;
        }
        if (!this.c || this.g) {
            z2 = false;
        }
        if (z) {
            if (z2) {
                i50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            i50Var.a = 99;
            return 2;
        }
        i50Var.a = 50;
        return 2;
    }

    @Override
    public final jv5 e() {
        return lj9.h;
    }

    @Override
    public final void start() {
        int i;
        long j = this.a;
        fia fiaVar = this.h;
        fiaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        if (z2 && z) {
            i = 2;
        } else {
            i = 1;
        }
        fiaVar.c(i);
        if (z2) {
            fiaVar.g(2, this.d);
        }
        if (z) {
            fiaVar.g(2, fia.B);
        }
        a();
    }

    @Override
    public final void release() {
    }
}
