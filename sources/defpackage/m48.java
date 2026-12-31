package defpackage;

import android.net.Uri;
public final class m48 implements zd6 {
    public final long a;
    public final z73 b;
    public final byte c;
    public final w4b d;
    public final l48 e;
    public volatile Object f;

    public m48(sca scaVar) {
        this.d = new w4b((t73) scaVar.c);
        this.b = (z73) scaVar.d;
        this.c = (byte) 4;
        this.e = (l48) scaVar.e;
        this.a = ud6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        x73 x73Var = new x73(this.d, this.b);
        try {
            x73Var.a.open(x73Var.b);
            x73Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.k(uri, x73Var);
        } finally {
            pjf.h(x73Var);
        }
    }

    @Override
    public final void b() {
    }

    public m48(t73 t73Var, z73 z73Var, int i, l48 l48Var) {
        this.d = new w4b(t73Var);
        this.b = z73Var;
        this.c = i;
        this.e = l48Var;
        this.a = ud6.h.getAndIncrement();
    }
}
