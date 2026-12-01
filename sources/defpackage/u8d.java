package defpackage;
public class u8d {
    public static final q8d c;
    public static final r8d d;
    public static final s8d e;
    public static final u8d[] f;
    public final v8d a;
    public final byte b;
    u8d EF0;
    u8d EF1;
    u8d EF2;

    static {
        u8d u8dVar = new u8d("DOUBLE", 0, v8d.d, 1);
        u8d u8dVar2 = new u8d("FLOAT", 1, v8d.c, 5);
        v8d v8dVar = v8d.b;
        u8d u8dVar3 = new u8d("INT64", 2, v8dVar, 0);
        u8d u8dVar4 = new u8d("UINT64", 3, v8dVar, 0);
        v8d v8dVar2 = v8d.a;
        u8d u8dVar5 = new u8d("INT32", 4, v8dVar2, 0);
        u8d u8dVar6 = new u8d("FIXED64", 5, v8dVar, 1);
        u8d u8dVar7 = new u8d("FIXED32", 6, v8dVar2, 5);
        u8d u8dVar8 = new u8d("BOOL", 7, v8d.e, 0);
        ?? u8dVar9 = new u8d("STRING", 8, v8d.f, 2);
        c = u8dVar9;
        v8d v8dVar3 = v8d.r;
        ?? u8dVar10 = new u8d("GROUP", 9, v8dVar3, 3);
        d = u8dVar10;
        ?? u8dVar11 = new u8d("MESSAGE", 10, v8dVar3, 2);
        e = u8dVar11;
        f = new u8d[]{u8dVar, u8dVar2, u8dVar3, u8dVar4, u8dVar5, u8dVar6, u8dVar7, u8dVar8, u8dVar9, u8dVar10, u8dVar11, new u8d("BYTES", 11, v8d.h, 2), new u8d("UINT32", 12, v8dVar2, 0), new u8d("ENUM", 13, v8d.n, 0), new u8d("SFIXED32", 14, v8dVar2, 5), new u8d("SFIXED64", 15, v8dVar, 1), new u8d("SINT32", 16, v8dVar2, 0), new u8d("SINT64", 17, v8dVar, 0)};
    }

    public u8d(String str, int i, v8d v8dVar, int i2) {
        this.a = v8dVar;
        this.b = i2;
    }

    public static u8d valueOf(String str) {
        return (u8d) Enum.valueOf(u8d.class, str);
    }

    public static u8d[] values() {
        return (u8d[]) f.clone();
    }
}
