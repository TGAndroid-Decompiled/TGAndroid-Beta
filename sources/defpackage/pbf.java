package defpackage;
public final class pbf implements s26, r26 {
    public final ecf a;
    public final e0d b;
    public final qci c;

    public pbf(ecf ecfVar, e0d e0dVar, qci qciVar) {
        this.a = ecfVar;
        this.b = e0dVar;
        this.c = qciVar;
    }

    @Override
    public final void a(String str) {
        pm.h3(new cva((Object) this.a, (Object) this.b, str, (Object) this.c, (byte) 20));
    }

    @Override
    public final void m(Exception exc) {
        pm.h3(new w7b(this.a, this.b, this.c, (byte) 22));
    }
}
