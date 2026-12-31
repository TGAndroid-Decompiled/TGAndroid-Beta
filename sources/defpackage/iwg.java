package defpackage;
public abstract class iwg implements Cloneable {
    public final kwg a;
    public kwg b;
    public boolean c = false;

    public iwg(kwg kwgVar) {
        this.a = kwgVar;
        this.b = (kwg) kwgVar.a(4);
    }

    public final void a(kwg kwgVar) {
        b();
        kwg kwgVar2 = this.b;
        f7h f7hVar = f7h.c;
        f7hVar.getClass();
        f7hVar.a(kwgVar2.getClass()).d(kwgVar2, kwgVar);
    }

    public final void b() {
        if (this.c) {
            kwg kwgVar = (kwg) this.b.a(4);
            kwg kwgVar2 = this.b;
            f7h f7hVar = f7h.c;
            f7hVar.getClass();
            f7hVar.a(kwgVar.getClass()).d(kwgVar, kwgVar2);
            this.b = kwgVar;
            this.c = false;
        }
    }

    public final kwg c() {
        boolean z = this.c;
        kwg kwgVar = this.b;
        if (z) {
            return kwgVar;
        }
        f7h f7hVar = f7h.c;
        f7hVar.getClass();
        f7hVar.a(kwgVar.getClass()).b(kwgVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        iwg iwgVar = (iwg) this.a.a(5);
        iwgVar.a(c());
        return iwgVar;
    }
}
