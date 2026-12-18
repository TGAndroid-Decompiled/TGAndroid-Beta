package defpackage;
public class pod {
    public static final lod c;
    public static final mod d;
    public static final nod e;
    public static final pod[] f;
    public final qod a;
    public final byte b;
    pod EF0;
    pod EF1;
    pod EF2;

    static {
        pod podVar = new pod("DOUBLE", 0, qod.d, 1);
        pod podVar2 = new pod("FLOAT", 1, qod.c, 5);
        qod qodVar = qod.b;
        pod podVar3 = new pod("INT64", 2, qodVar, 0);
        pod podVar4 = new pod("UINT64", 3, qodVar, 0);
        qod qodVar2 = qod.a;
        pod podVar5 = new pod("INT32", 4, qodVar2, 0);
        pod podVar6 = new pod("FIXED64", 5, qodVar, 1);
        pod podVar7 = new pod("FIXED32", 6, qodVar2, 5);
        pod podVar8 = new pod("BOOL", 7, qod.e, 0);
        ?? podVar9 = new pod("STRING", 8, qod.f, 2);
        c = podVar9;
        qod qodVar3 = qod.r;
        ?? podVar10 = new pod("GROUP", 9, qodVar3, 3);
        d = podVar10;
        ?? podVar11 = new pod("MESSAGE", 10, qodVar3, 2);
        e = podVar11;
        f = new pod[]{podVar, podVar2, podVar3, podVar4, podVar5, podVar6, podVar7, podVar8, podVar9, podVar10, podVar11, new pod("BYTES", 11, qod.h, 2), new pod("UINT32", 12, qodVar2, 0), new pod("ENUM", 13, qod.n, 0), new pod("SFIXED32", 14, qodVar2, 5), new pod("SFIXED64", 15, qodVar, 1), new pod("SINT32", 16, qodVar2, 0), new pod("SINT64", 17, qodVar, 0)};
    }

    public pod(String str, int i, qod qodVar, int i2) {
        this.a = qodVar;
        this.b = i2;
    }

    public static pod valueOf(String str) {
        return (pod) Enum.valueOf(pod.class, str);
    }

    public static pod[] values() {
        return (pod[]) f.clone();
    }
}
