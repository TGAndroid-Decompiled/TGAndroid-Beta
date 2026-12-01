package defpackage;
public final class j84 {
    public final y6c a;
    public final int[] b;

    public j84(y6c y6cVar, int... iArr) {
        if (iArr.length == 0) {
            bld.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = y6cVar;
        this.b = iArr;
    }
}
