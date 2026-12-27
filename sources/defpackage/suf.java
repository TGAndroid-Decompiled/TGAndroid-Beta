package defpackage;
public abstract class suf implements Cloneable {
    public final uuf a;
    public uuf b;
    public boolean c = false;

    public suf(uuf uufVar) {
        this.a = uufVar;
        this.b = (uuf) uufVar.a(4);
    }

    public final void a(uuf uufVar) {
        b();
        uuf uufVar2 = this.b;
        q5g q5gVar = q5g.c;
        q5gVar.getClass();
        q5gVar.a(uufVar2.getClass()).d(uufVar2, uufVar);
    }

    public final void b() {
        if (this.c) {
            uuf uufVar = (uuf) this.b.a(4);
            uuf uufVar2 = this.b;
            q5g q5gVar = q5g.c;
            q5gVar.getClass();
            q5gVar.a(uufVar.getClass()).d(uufVar, uufVar2);
            this.b = uufVar;
            this.c = false;
        }
    }

    public final uuf c() {
        boolean z = this.c;
        uuf uufVar = this.b;
        if (z) {
            return uufVar;
        }
        q5g q5gVar = q5g.c;
        q5gVar.getClass();
        q5gVar.a(uufVar.getClass()).b(uufVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        suf sufVar = (suf) this.a.a(5);
        sufVar.a(c());
        return sufVar;
    }
}
