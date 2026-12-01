package defpackage;
public class q8d {
    public static final m8d c;
    public static final n8d d;
    public static final o8d e;
    public static final q8d[] f;
    public final r8d a;
    public final byte b;
    q8d EF0;
    q8d EF1;
    q8d EF2;

    static {
        q8d q8dVar = new q8d("DOUBLE", 0, r8d.d, 1);
        q8d q8dVar2 = new q8d("FLOAT", 1, r8d.c, 5);
        r8d r8dVar = r8d.b;
        q8d q8dVar3 = new q8d("INT64", 2, r8dVar, 0);
        q8d q8dVar4 = new q8d("UINT64", 3, r8dVar, 0);
        r8d r8dVar2 = r8d.a;
        q8d q8dVar5 = new q8d("INT32", 4, r8dVar2, 0);
        q8d q8dVar6 = new q8d("FIXED64", 5, r8dVar, 1);
        q8d q8dVar7 = new q8d("FIXED32", 6, r8dVar2, 5);
        q8d q8dVar8 = new q8d("BOOL", 7, r8d.e, 0);
        ?? q8dVar9 = new q8d("STRING", 8, r8d.f, 2);
        c = q8dVar9;
        r8d r8dVar3 = r8d.r;
        ?? q8dVar10 = new q8d("GROUP", 9, r8dVar3, 3);
        d = q8dVar10;
        ?? q8dVar11 = new q8d("MESSAGE", 10, r8dVar3, 2);
        e = q8dVar11;
        f = new q8d[]{q8dVar, q8dVar2, q8dVar3, q8dVar4, q8dVar5, q8dVar6, q8dVar7, q8dVar8, q8dVar9, q8dVar10, q8dVar11, new q8d("BYTES", 11, r8d.h, 2), new q8d("UINT32", 12, r8dVar2, 0), new q8d("ENUM", 13, r8d.n, 0), new q8d("SFIXED32", 14, r8dVar2, 5), new q8d("SFIXED64", 15, r8dVar, 1), new q8d("SINT32", 16, r8dVar2, 0), new q8d("SINT64", 17, r8dVar, 0)};
    }

    public q8d(String str, int i, r8d r8dVar, int i2) {
        this.a = r8dVar;
        this.b = i2;
    }

    public static q8d valueOf(String str) {
        return (q8d) Enum.valueOf(q8d.class, str);
    }

    public static q8d[] values() {
        return (q8d[]) f.clone();
    }
}
