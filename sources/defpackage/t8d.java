package defpackage;
public class t8d {
    public static final p8d c;
    public static final q8d d;
    public static final r8d e;
    public static final t8d[] f;
    public final u8d a;
    public final byte b;
    t8d EF0;
    t8d EF1;
    t8d EF2;

    static {
        t8d t8dVar = new t8d("DOUBLE", 0, u8d.d, 1);
        t8d t8dVar2 = new t8d("FLOAT", 1, u8d.c, 5);
        u8d u8dVar = u8d.b;
        t8d t8dVar3 = new t8d("INT64", 2, u8dVar, 0);
        t8d t8dVar4 = new t8d("UINT64", 3, u8dVar, 0);
        u8d u8dVar2 = u8d.a;
        t8d t8dVar5 = new t8d("INT32", 4, u8dVar2, 0);
        t8d t8dVar6 = new t8d("FIXED64", 5, u8dVar, 1);
        t8d t8dVar7 = new t8d("FIXED32", 6, u8dVar2, 5);
        t8d t8dVar8 = new t8d("BOOL", 7, u8d.e, 0);
        ?? t8dVar9 = new t8d("STRING", 8, u8d.f, 2);
        c = t8dVar9;
        u8d u8dVar3 = u8d.r;
        ?? t8dVar10 = new t8d("GROUP", 9, u8dVar3, 3);
        d = t8dVar10;
        ?? t8dVar11 = new t8d("MESSAGE", 10, u8dVar3, 2);
        e = t8dVar11;
        f = new t8d[]{t8dVar, t8dVar2, t8dVar3, t8dVar4, t8dVar5, t8dVar6, t8dVar7, t8dVar8, t8dVar9, t8dVar10, t8dVar11, new t8d("BYTES", 11, u8d.h, 2), new t8d("UINT32", 12, u8dVar2, 0), new t8d("ENUM", 13, u8d.n, 0), new t8d("SFIXED32", 14, u8dVar2, 5), new t8d("SFIXED64", 15, u8dVar, 1), new t8d("SINT32", 16, u8dVar2, 0), new t8d("SINT64", 17, u8dVar, 0)};
    }

    public t8d(String str, int i, u8d u8dVar, int i2) {
        this.a = u8dVar;
        this.b = i2;
    }

    public static t8d valueOf(String str) {
        return (t8d) Enum.valueOf(t8d.class, str);
    }

    public static t8d[] values() {
        return (t8d[]) f.clone();
    }
}
