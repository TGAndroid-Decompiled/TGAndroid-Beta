package defpackage;
public final class f94 {
    public final r7c a;
    public final int[] b;

    public f94(r7c r7cVar, int... iArr) {
        if (iArr.length == 0) {
            amd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = r7cVar;
        this.b = iArr;
    }
}
