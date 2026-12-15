package defpackage;
public final class ba4 {
    public final zbc a;
    public final int[] b;

    public ba4(zbc zbcVar, int... iArr) {
        if (iArr.length == 0) {
            jqd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = zbcVar;
        this.b = iArr;
    }
}
