package defpackage;
public final class e94 {
    public final q7c a;
    public final int[] b;

    public e94(q7c q7cVar, int... iArr) {
        if (iArr.length == 0) {
            amd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = q7cVar;
        this.b = iArr;
    }
}
