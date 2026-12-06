package defpackage;
public final class i94 {
    public final l9c a;
    public final int[] b;

    public i94(l9c l9cVar, int... iArr) {
        if (iArr.length == 0) {
            vnd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = l9cVar;
        this.b = iArr;
    }
}
