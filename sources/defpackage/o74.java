package defpackage;
public final class o74 {
    public final r5c a;
    public final int[] b;

    public o74(r5c r5cVar, int... iArr) {
        if (iArr.length == 0) {
            xjd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = r5cVar;
        this.b = iArr;
    }
}
