package defpackage;
public final class me4 {
    public final rmc a;
    public final int[] b;

    public me4(rmc rmcVar, int... iArr) {
        if (iArr.length == 0) {
            j3e.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = rmcVar;
        this.b = iArr;
    }
}
