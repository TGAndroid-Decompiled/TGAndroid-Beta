package defpackage;
public abstract class v8e implements Cloneable {
    public final x8e a;
    public x8e b;
    public boolean c = false;

    public v8e(x8e x8eVar) {
        this.a = x8eVar;
        this.b = (x8e) x8eVar.a(4);
    }

    public final void a(x8e x8eVar) {
        b();
        x8e x8eVar2 = this.b;
        uje ujeVar = uje.c;
        ujeVar.getClass();
        ujeVar.a(x8eVar2.getClass()).d(x8eVar2, x8eVar);
    }

    public final void b() {
        if (this.c) {
            x8e x8eVar = (x8e) this.b.a(4);
            x8e x8eVar2 = this.b;
            uje ujeVar = uje.c;
            ujeVar.getClass();
            ujeVar.a(x8eVar.getClass()).d(x8eVar, x8eVar2);
            this.b = x8eVar;
            this.c = false;
        }
    }

    public final x8e c() {
        boolean z = this.c;
        x8e x8eVar = this.b;
        if (z) {
            return x8eVar;
        }
        uje ujeVar = uje.c;
        ujeVar.getClass();
        ujeVar.a(x8eVar.getClass()).b(x8eVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        v8e v8eVar = (v8e) this.a.a(5);
        v8eVar.a(c());
        return v8eVar;
    }
}
