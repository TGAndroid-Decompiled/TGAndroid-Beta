package defpackage;
public final class j84 {
    public final t6c a;
    public final int[] b;

    public j84(t6c t6cVar, int... iArr) {
        if (iArr.length == 0) {
            xkd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = t6cVar;
        this.b = iArr;
    }
}
