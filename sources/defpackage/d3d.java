package defpackage;
public final class d3d implements j65 {
    public final e3d a;
    public final n3d b;
    public final long c;
    public final byte[] d;

    public d3d(e3d e3dVar, n3d n3dVar, long j, byte[] bArr) {
        this.a = e3dVar;
        this.b = n3dVar;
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
