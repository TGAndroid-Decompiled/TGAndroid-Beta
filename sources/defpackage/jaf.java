package defpackage;
public class jaf {
    public static final faf c;
    public static final gaf d;
    public static final haf e;
    public static final jaf[] f;
    public final kaf a;
    public final byte b;
    jaf EF0;
    jaf EF1;
    jaf EF2;

    static {
        jaf jafVar = new jaf("DOUBLE", 0, kaf.d, 1);
        jaf jafVar2 = new jaf("FLOAT", 1, kaf.c, 5);
        kaf kafVar = kaf.b;
        jaf jafVar3 = new jaf("INT64", 2, kafVar, 0);
        jaf jafVar4 = new jaf("UINT64", 3, kafVar, 0);
        kaf kafVar2 = kaf.a;
        jaf jafVar5 = new jaf("INT32", 4, kafVar2, 0);
        jaf jafVar6 = new jaf("FIXED64", 5, kafVar, 1);
        jaf jafVar7 = new jaf("FIXED32", 6, kafVar2, 5);
        jaf jafVar8 = new jaf("BOOL", 7, kaf.e, 0);
        ?? jafVar9 = new jaf("STRING", 8, kaf.f, 2);
        c = jafVar9;
        kaf kafVar3 = kaf.r;
        ?? jafVar10 = new jaf("GROUP", 9, kafVar3, 3);
        d = jafVar10;
        ?? jafVar11 = new jaf("MESSAGE", 10, kafVar3, 2);
        e = jafVar11;
        f = new jaf[]{jafVar, jafVar2, jafVar3, jafVar4, jafVar5, jafVar6, jafVar7, jafVar8, jafVar9, jafVar10, jafVar11, new jaf("BYTES", 11, kaf.h, 2), new jaf("UINT32", 12, kafVar2, 0), new jaf("ENUM", 13, kaf.n, 0), new jaf("SFIXED32", 14, kafVar2, 5), new jaf("SFIXED64", 15, kafVar, 1), new jaf("SINT32", 16, kafVar2, 0), new jaf("SINT64", 17, kafVar, 0)};
    }

    public jaf(String str, int i, kaf kafVar, int i2) {
        this.a = kafVar;
        this.b = i2;
    }

    public static jaf valueOf(String str) {
        return (jaf) Enum.valueOf(jaf.class, str);
    }

    public static jaf[] values() {
        return (jaf[]) f.clone();
    }
}
