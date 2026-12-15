package defpackage;
public class mra extends gg9 implements kgb {
    public int g3;
    public int h3;
    public int i3;
    public int j3;
    public boolean k3;

    @Override
    public final void b(int[] iArr) {
        if (this.k3) {
            iArr[0] = getPaddingTop() - bm.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
            return;
        }
        iArr[0] = (getPaddingTop() - bm.M(2.0f)) - this.i3;
        iArr[1] = (getMeasuredHeight() - getPaddingBottom()) - this.j3;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.g3 = i2;
        this.h3 = i4;
        super.setPadding(i, i2, i3, i4);
    }
}
