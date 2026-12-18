package defpackage;
public final class hd4 {
    public final nkc a;
    public final int[] b;

    public hd4(nkc nkcVar, int... iArr) {
        if (iArr.length == 0) {
            v0e.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = nkcVar;
        this.b = iArr;
    }
}
