package defpackage;
public class t9d {
    public static final p9d c;
    public static final q9d d;
    public static final r9d e;
    public static final t9d[] f;
    public final u9d a;
    public final byte b;
    t9d EF0;
    t9d EF1;
    t9d EF2;

    static {
        t9d t9dVar = new t9d("DOUBLE", 0, u9d.d, 1);
        t9d t9dVar2 = new t9d("FLOAT", 1, u9d.c, 5);
        u9d u9dVar = u9d.b;
        t9d t9dVar3 = new t9d("INT64", 2, u9dVar, 0);
        t9d t9dVar4 = new t9d("UINT64", 3, u9dVar, 0);
        u9d u9dVar2 = u9d.a;
        t9d t9dVar5 = new t9d("INT32", 4, u9dVar2, 0);
        t9d t9dVar6 = new t9d("FIXED64", 5, u9dVar, 1);
        t9d t9dVar7 = new t9d("FIXED32", 6, u9dVar2, 5);
        t9d t9dVar8 = new t9d("BOOL", 7, u9d.e, 0);
        ?? t9dVar9 = new t9d("STRING", 8, u9d.f, 2);
        c = t9dVar9;
        u9d u9dVar3 = u9d.r;
        ?? t9dVar10 = new t9d("GROUP", 9, u9dVar3, 3);
        d = t9dVar10;
        ?? t9dVar11 = new t9d("MESSAGE", 10, u9dVar3, 2);
        e = t9dVar11;
        f = new t9d[]{t9dVar, t9dVar2, t9dVar3, t9dVar4, t9dVar5, t9dVar6, t9dVar7, t9dVar8, t9dVar9, t9dVar10, t9dVar11, new t9d("BYTES", 11, u9d.h, 2), new t9d("UINT32", 12, u9dVar2, 0), new t9d("ENUM", 13, u9d.n, 0), new t9d("SFIXED32", 14, u9dVar2, 5), new t9d("SFIXED64", 15, u9dVar, 1), new t9d("SINT32", 16, u9dVar2, 0), new t9d("SINT64", 17, u9dVar, 0)};
    }

    public t9d(String str, int i, u9d u9dVar, int i2) {
        this.a = u9dVar;
        this.b = i2;
    }

    public static t9d valueOf(String str) {
        return (t9d) Enum.valueOf(t9d.class, str);
    }

    public static t9d[] values() {
        return (t9d[]) f.clone();
    }
}
