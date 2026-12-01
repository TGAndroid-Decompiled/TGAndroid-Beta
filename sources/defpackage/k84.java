package defpackage;
public final class k84 {
    public final w6c a;
    public final int[] b;

    public k84(w6c w6cVar, int... iArr) {
        if (iArr.length == 0) {
            ald.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = w6cVar;
        this.b = iArr;
    }
}
