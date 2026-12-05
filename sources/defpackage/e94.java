package defpackage;
public final class e94 {
    public final f9c a;
    public final int[] b;

    public e94(f9c f9cVar, int... iArr) {
        if (iArr.length == 0) {
            qnd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = f9cVar;
        this.b = iArr;
    }
}
