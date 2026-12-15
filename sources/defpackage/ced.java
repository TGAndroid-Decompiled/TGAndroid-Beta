package defpackage;
public class ced {
    public static final ydd c;
    public static final zdd d;
    public static final aed e;
    public static final ced[] f;
    public final ded a;
    public final byte b;
    ced EF0;
    ced EF1;
    ced EF2;

    static {
        ced cedVar = new ced("DOUBLE", 0, ded.d, 1);
        ced cedVar2 = new ced("FLOAT", 1, ded.c, 5);
        ded dedVar = ded.b;
        ced cedVar3 = new ced("INT64", 2, dedVar, 0);
        ced cedVar4 = new ced("UINT64", 3, dedVar, 0);
        ded dedVar2 = ded.a;
        ced cedVar5 = new ced("INT32", 4, dedVar2, 0);
        ced cedVar6 = new ced("FIXED64", 5, dedVar, 1);
        ced cedVar7 = new ced("FIXED32", 6, dedVar2, 5);
        ced cedVar8 = new ced("BOOL", 7, ded.e, 0);
        ?? cedVar9 = new ced("STRING", 8, ded.f, 2);
        c = cedVar9;
        ded dedVar3 = ded.r;
        ?? cedVar10 = new ced("GROUP", 9, dedVar3, 3);
        d = cedVar10;
        ?? cedVar11 = new ced("MESSAGE", 10, dedVar3, 2);
        e = cedVar11;
        f = new ced[]{cedVar, cedVar2, cedVar3, cedVar4, cedVar5, cedVar6, cedVar7, cedVar8, cedVar9, cedVar10, cedVar11, new ced("BYTES", 11, ded.h, 2), new ced("UINT32", 12, dedVar2, 0), new ced("ENUM", 13, ded.n, 0), new ced("SFIXED32", 14, dedVar2, 5), new ced("SFIXED64", 15, dedVar, 1), new ced("SINT32", 16, dedVar2, 0), new ced("SINT64", 17, dedVar, 0)};
    }

    public ced(String str, int i, ded dedVar, int i2) {
        this.a = dedVar;
        this.b = i2;
    }

    public static ced valueOf(String str) {
        return (ced) Enum.valueOf(ced.class, str);
    }

    public static ced[] values() {
        return (ced[]) f.clone();
    }
}
