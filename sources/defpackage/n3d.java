package defpackage;
public final class n3d implements e75 {
    public final o3d a;
    public final y3d b;
    public final long c;
    public final byte[] d;

    public n3d(o3d o3dVar, y3d y3dVar, long j, byte[] bArr) {
        this.a = o3dVar;
        this.b = y3dVar;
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
