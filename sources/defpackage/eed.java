package defpackage;
public class eed {
    public static final aed c;
    public static final bed d;
    public static final ced e;
    public static final eed[] f;
    public final fed a;
    public final byte b;
    eed EF0;
    eed EF1;
    eed EF2;

    static {
        eed eedVar = new eed("DOUBLE", 0, fed.d, 1);
        eed eedVar2 = new eed("FLOAT", 1, fed.c, 5);
        fed fedVar = fed.b;
        eed eedVar3 = new eed("INT64", 2, fedVar, 0);
        eed eedVar4 = new eed("UINT64", 3, fedVar, 0);
        fed fedVar2 = fed.a;
        eed eedVar5 = new eed("INT32", 4, fedVar2, 0);
        eed eedVar6 = new eed("FIXED64", 5, fedVar, 1);
        eed eedVar7 = new eed("FIXED32", 6, fedVar2, 5);
        eed eedVar8 = new eed("BOOL", 7, fed.e, 0);
        ?? eedVar9 = new eed("STRING", 8, fed.f, 2);
        c = eedVar9;
        fed fedVar3 = fed.r;
        ?? eedVar10 = new eed("GROUP", 9, fedVar3, 3);
        d = eedVar10;
        ?? eedVar11 = new eed("MESSAGE", 10, fedVar3, 2);
        e = eedVar11;
        f = new eed[]{eedVar, eedVar2, eedVar3, eedVar4, eedVar5, eedVar6, eedVar7, eedVar8, eedVar9, eedVar10, eedVar11, new eed("BYTES", 11, fed.h, 2), new eed("UINT32", 12, fedVar2, 0), new eed("ENUM", 13, fed.n, 0), new eed("SFIXED32", 14, fedVar2, 5), new eed("SFIXED64", 15, fedVar, 1), new eed("SINT32", 16, fedVar2, 0), new eed("SINT64", 17, fedVar, 0)};
    }

    public eed(String str, int i, fed fedVar, int i2) {
        this.a = fedVar;
        this.b = i2;
    }

    public static eed valueOf(String str) {
        return (eed) Enum.valueOf(eed.class, str);
    }

    public static eed[] values() {
        return (eed[]) f.clone();
    }
}
