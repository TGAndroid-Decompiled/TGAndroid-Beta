package defpackage;
public class s9d {
    public static final o9d c;
    public static final p9d d;
    public static final q9d e;
    public static final s9d[] f;
    public final t9d a;
    public final byte b;
    s9d EF0;
    s9d EF1;
    s9d EF2;

    static {
        s9d s9dVar = new s9d("DOUBLE", 0, t9d.d, 1);
        s9d s9dVar2 = new s9d("FLOAT", 1, t9d.c, 5);
        t9d t9dVar = t9d.b;
        s9d s9dVar3 = new s9d("INT64", 2, t9dVar, 0);
        s9d s9dVar4 = new s9d("UINT64", 3, t9dVar, 0);
        t9d t9dVar2 = t9d.a;
        s9d s9dVar5 = new s9d("INT32", 4, t9dVar2, 0);
        s9d s9dVar6 = new s9d("FIXED64", 5, t9dVar, 1);
        s9d s9dVar7 = new s9d("FIXED32", 6, t9dVar2, 5);
        s9d s9dVar8 = new s9d("BOOL", 7, t9d.e, 0);
        ?? s9dVar9 = new s9d("STRING", 8, t9d.f, 2);
        c = s9dVar9;
        t9d t9dVar3 = t9d.r;
        ?? s9dVar10 = new s9d("GROUP", 9, t9dVar3, 3);
        d = s9dVar10;
        ?? s9dVar11 = new s9d("MESSAGE", 10, t9dVar3, 2);
        e = s9dVar11;
        f = new s9d[]{s9dVar, s9dVar2, s9dVar3, s9dVar4, s9dVar5, s9dVar6, s9dVar7, s9dVar8, s9dVar9, s9dVar10, s9dVar11, new s9d("BYTES", 11, t9d.h, 2), new s9d("UINT32", 12, t9dVar2, 0), new s9d("ENUM", 13, t9d.n, 0), new s9d("SFIXED32", 14, t9dVar2, 5), new s9d("SFIXED64", 15, t9dVar, 1), new s9d("SINT32", 16, t9dVar2, 0), new s9d("SINT64", 17, t9dVar, 0)};
    }

    public s9d(String str, int i, t9d t9dVar, int i2) {
        this.a = t9dVar;
        this.b = i2;
    }

    public static s9d valueOf(String str) {
        return (s9d) Enum.valueOf(s9d.class, str);
    }

    public static s9d[] values() {
        return (s9d[]) f.clone();
    }
}
