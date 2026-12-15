package defpackage;
public final class ca4 {
    public final bcc a;
    public final int[] b;

    public ca4(bcc bccVar, int... iArr) {
        if (iArr.length == 0) {
            lqd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = bccVar;
        this.b = iArr;
    }
}
