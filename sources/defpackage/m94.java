package defpackage;
public final class m94 {
    public final fac a;
    public final int[] b;

    public m94(fac facVar, int... iArr) {
        if (iArr.length == 0) {
            ood.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = facVar;
        this.b = iArr;
    }
}
