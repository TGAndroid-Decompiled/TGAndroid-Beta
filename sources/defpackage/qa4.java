package defpackage;
public final class qa4 {
    public final wwe a;
    public final int[] b;

    public qa4(wwe wweVar, int... iArr) {
        if (iArr.length == 0) {
            cdg.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = wweVar;
        this.b = iArr;
    }
}
