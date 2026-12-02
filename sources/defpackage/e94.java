package defpackage;
public final class e94 {
    public final r7c a;
    public final int[] b;

    public e94(r7c r7cVar, int... iArr) {
        if (iArr.length == 0) {
            bmd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = r7cVar;
        this.b = iArr;
    }
}
