package defpackage;
public final class ke4 {
    public final hlc a;
    public final int[] b;

    public ke4(hlc hlcVar, int... iArr) {
        if (iArr.length == 0) {
            b2e.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = hlcVar;
        this.b = iArr;
    }
}
