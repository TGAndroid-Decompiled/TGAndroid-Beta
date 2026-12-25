package defpackage;
public abstract class cae implements Cloneable {
    public final eae a;
    public eae b;
    public boolean c = false;

    public cae(eae eaeVar) {
        this.a = eaeVar;
        this.b = (eae) eaeVar.a(4);
    }

    public final void a(eae eaeVar) {
        b();
        eae eaeVar2 = this.b;
        ble bleVar = ble.c;
        bleVar.getClass();
        bleVar.a(eaeVar2.getClass()).d(eaeVar2, eaeVar);
    }

    public final void b() {
        if (this.c) {
            eae eaeVar = (eae) this.b.a(4);
            eae eaeVar2 = this.b;
            ble bleVar = ble.c;
            bleVar.getClass();
            bleVar.a(eaeVar.getClass()).d(eaeVar, eaeVar2);
            this.b = eaeVar;
            this.c = false;
        }
    }

    public final eae c() {
        boolean z = this.c;
        eae eaeVar = this.b;
        if (z) {
            return eaeVar;
        }
        ble bleVar = ble.c;
        bleVar.getClass();
        bleVar.a(eaeVar.getClass()).b(eaeVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        cae caeVar = (cae) this.a.a(5);
        caeVar.a(c());
        return caeVar;
    }
}
