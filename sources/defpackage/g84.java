package defpackage;
public final class g84 {
    public final u4c a;
    public final int[] b;

    public g84(u4c u4cVar, int... iArr) {
        if (iArr.length == 0) {
            rid.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = u4cVar;
        this.b = iArr;
    }
}
