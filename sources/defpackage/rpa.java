package defpackage;
public abstract class rpa extends kf9 implements jeb {
    public int i3;
    public int j3;
    public int k3;
    public int l3;
    public boolean m3;

    @Override
    public final void b(int[] iArr) {
        if (this.m3) {
            iArr[0] = getPaddingTop() - nm.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
            return;
        }
        iArr[0] = (getPaddingTop() - nm.M(2.0f)) - this.k3;
        iArr[1] = (getMeasuredHeight() - getPaddingBottom()) - this.l3;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.i3 = i2;
        this.j3 = i4;
        super.setPadding(i, i2, i3, i4);
    }
}
