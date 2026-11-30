package defpackage;
public final class m74 {
    public final k4c a;
    public final int[] b;

    public m74(k4c k4cVar, int... iArr) {
        if (iArr.length == 0) {
            bid.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = k4cVar;
        this.b = iArr;
    }
}
