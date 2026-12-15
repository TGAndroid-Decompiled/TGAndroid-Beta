package defpackage;
public final class ca4 {
    public final dcc a;
    public final int[] b;

    public ca4(dcc dccVar, int... iArr) {
        if (iArr.length == 0) {
            nqd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = dccVar;
        this.b = iArr;
    }
}
