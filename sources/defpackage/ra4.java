package defpackage;
public final class ra4 {
    public final a0f a;
    public final int[] b;

    public ra4(a0f a0fVar, int... iArr) {
        if (iArr.length == 0) {
            tgg.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = a0fVar;
        this.b = iArr;
    }
}
