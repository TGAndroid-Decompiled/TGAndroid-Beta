package defpackage;
public final class l94 {
    public final z9c a;
    public final int[] b;

    public l94(z9c z9cVar, int... iArr) {
        if (iArr.length == 0) {
            hod.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = z9cVar;
        this.b = iArr;
    }
}
