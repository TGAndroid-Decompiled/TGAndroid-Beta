package defpackage;
public abstract class gza extends bn9 implements bob {
    public int j3;
    public int k3;
    public int l3;
    public int m3;
    public boolean n3;

    @Override
    public final void b(int[] iArr) {
        if (this.n3) {
            iArr[0] = getPaddingTop() - cm.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
            return;
        }
        iArr[0] = (getPaddingTop() - cm.M(2.0f)) - this.l3;
        iArr[1] = (getMeasuredHeight() - getPaddingBottom()) - this.m3;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.j3 = i2;
        this.k3 = i4;
        super.setPadding(i, i2, i3, i4);
    }
}
