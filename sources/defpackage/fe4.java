package defpackage;
public final class fe4 {
    public final v5e a;
    public final int[] b;

    public fe4(v5e v5eVar, int... iArr) {
        if (iArr.length == 0) {
            rmf.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = v5eVar;
        this.b = iArr;
    }
}
