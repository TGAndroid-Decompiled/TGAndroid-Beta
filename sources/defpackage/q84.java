package defpackage;
public final class q84 {
    public final i8f a;
    public final int[] b;

    public q84(i8f i8fVar, int... iArr) {
        if (iArr.length == 0) {
            log.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = i8fVar;
        this.b = iArr;
    }
}
