package defpackage;
public final class bnd implements nh5 {
    public final dnd a;
    public final mnd b;
    public final long c;
    public final byte[] d;

    public bnd(dnd dndVar, mnd mndVar, long j, byte[] bArr) {
        this.a = dndVar;
        this.b = mndVar;
        this.c = j;
        this.d = bArr;
    }

    @Override
    public final void a() {
        this.b.b(5, null, this.c);
    }

    @Override
    public final void b() {
        this.b.b(3, null, this.c);
    }
}
