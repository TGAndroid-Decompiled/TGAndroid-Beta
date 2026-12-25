package defpackage;
public class vpd {
    public static final rpd c;
    public static final spd d;
    public static final tpd e;
    public static final vpd[] f;
    public final wpd a;
    public final byte b;
    vpd EF0;
    vpd EF1;
    vpd EF2;

    static {
        vpd vpdVar = new vpd("DOUBLE", 0, wpd.d, 1);
        vpd vpdVar2 = new vpd("FLOAT", 1, wpd.c, 5);
        wpd wpdVar = wpd.b;
        vpd vpdVar3 = new vpd("INT64", 2, wpdVar, 0);
        vpd vpdVar4 = new vpd("UINT64", 3, wpdVar, 0);
        wpd wpdVar2 = wpd.a;
        vpd vpdVar5 = new vpd("INT32", 4, wpdVar2, 0);
        vpd vpdVar6 = new vpd("FIXED64", 5, wpdVar, 1);
        vpd vpdVar7 = new vpd("FIXED32", 6, wpdVar2, 5);
        vpd vpdVar8 = new vpd("BOOL", 7, wpd.e, 0);
        ?? vpdVar9 = new vpd("STRING", 8, wpd.f, 2);
        c = vpdVar9;
        wpd wpdVar3 = wpd.r;
        ?? vpdVar10 = new vpd("GROUP", 9, wpdVar3, 3);
        d = vpdVar10;
        ?? vpdVar11 = new vpd("MESSAGE", 10, wpdVar3, 2);
        e = vpdVar11;
        f = new vpd[]{vpdVar, vpdVar2, vpdVar3, vpdVar4, vpdVar5, vpdVar6, vpdVar7, vpdVar8, vpdVar9, vpdVar10, vpdVar11, new vpd("BYTES", 11, wpd.h, 2), new vpd("UINT32", 12, wpdVar2, 0), new vpd("ENUM", 13, wpd.n, 0), new vpd("SFIXED32", 14, wpdVar2, 5), new vpd("SFIXED64", 15, wpdVar, 1), new vpd("SINT32", 16, wpdVar2, 0), new vpd("SINT64", 17, wpdVar, 0)};
    }

    public vpd(String str, int i, wpd wpdVar, int i2) {
        this.a = wpdVar;
        this.b = i2;
    }

    public static vpd valueOf(String str) {
        return (vpd) Enum.valueOf(vpd.class, str);
    }

    public static vpd[] values() {
        return (vpd[]) f.clone();
    }
}
