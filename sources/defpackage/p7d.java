package defpackage;
public class p7d {
    public static final l7d c;
    public static final m7d d;
    public static final n7d e;
    public static final p7d[] f;
    public final q7d a;
    public final byte b;
    p7d EF0;
    p7d EF1;
    p7d EF2;

    static {
        p7d p7dVar = new p7d("DOUBLE", 0, q7d.d, 1);
        p7d p7dVar2 = new p7d("FLOAT", 1, q7d.c, 5);
        q7d q7dVar = q7d.b;
        p7d p7dVar3 = new p7d("INT64", 2, q7dVar, 0);
        p7d p7dVar4 = new p7d("UINT64", 3, q7dVar, 0);
        q7d q7dVar2 = q7d.a;
        p7d p7dVar5 = new p7d("INT32", 4, q7dVar2, 0);
        p7d p7dVar6 = new p7d("FIXED64", 5, q7dVar, 1);
        p7d p7dVar7 = new p7d("FIXED32", 6, q7dVar2, 5);
        p7d p7dVar8 = new p7d("BOOL", 7, q7d.e, 0);
        ?? p7dVar9 = new p7d("STRING", 8, q7d.f, 2);
        c = p7dVar9;
        q7d q7dVar3 = q7d.r;
        ?? p7dVar10 = new p7d("GROUP", 9, q7dVar3, 3);
        d = p7dVar10;
        ?? p7dVar11 = new p7d("MESSAGE", 10, q7dVar3, 2);
        e = p7dVar11;
        f = new p7d[]{p7dVar, p7dVar2, p7dVar3, p7dVar4, p7dVar5, p7dVar6, p7dVar7, p7dVar8, p7dVar9, p7dVar10, p7dVar11, new p7d("BYTES", 11, q7d.h, 2), new p7d("UINT32", 12, q7dVar2, 0), new p7d("ENUM", 13, q7d.n, 0), new p7d("SFIXED32", 14, q7dVar2, 5), new p7d("SFIXED64", 15, q7dVar, 1), new p7d("SINT32", 16, q7dVar2, 0), new p7d("SINT64", 17, q7dVar, 0)};
    }

    public p7d(String str, int i, q7d q7dVar, int i2) {
        this.a = q7dVar;
        this.b = i2;
    }

    public static p7d valueOf(String str) {
        return (p7d) Enum.valueOf(p7d.class, str);
    }

    public static p7d[] values() {
        return (p7d[]) f.clone();
    }
}
