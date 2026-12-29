package defpackage;
public abstract class tog implements Cloneable {
    public final vog a;
    public vog b;
    public boolean c = false;

    public tog(vog vogVar) {
        this.a = vogVar;
        this.b = (vog) vogVar.a(4);
    }

    public final void a(vog vogVar) {
        b();
        vog vogVar2 = this.b;
        rzg rzgVar = rzg.c;
        rzgVar.getClass();
        rzgVar.a(vogVar2.getClass()).d(vogVar2, vogVar);
    }

    public final void b() {
        if (this.c) {
            vog vogVar = (vog) this.b.a(4);
            vog vogVar2 = this.b;
            rzg rzgVar = rzg.c;
            rzgVar.getClass();
            rzgVar.a(vogVar.getClass()).d(vogVar, vogVar2);
            this.b = vogVar;
            this.c = false;
        }
    }

    public final vog c() {
        boolean z = this.c;
        vog vogVar = this.b;
        if (z) {
            return vogVar;
        }
        rzg rzgVar = rzg.c;
        rzgVar.getClass();
        rzgVar.a(vogVar.getClass()).b(vogVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        tog togVar = (tog) this.a.a(5);
        togVar.a(c());
        return togVar;
    }
}
