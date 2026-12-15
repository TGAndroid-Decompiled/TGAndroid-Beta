package defpackage;

import android.util.SparseIntArray;
public final class jxb extends w97 {
    public final byte U;
    public final Object V;

    public jxb(boolean z, SparseIntArray sparseIntArray, byte b) {
        super(2, z, false, null);
        this.U = b;
        this.V = sparseIntArray;
    }

    @Override
    public final int h(int i) {
        byte b = this.U;
        Object obj = this.V;
        switch (b) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey > 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                return vxb.Zl[i];
            case 1:
                return ((SparseIntArray) obj).get(i);
            default:
                return super.h(i);
        }
    }

    @Override
    public final int j(int i) {
        byte b = this.U;
        Object obj = this.V;
        switch (b) {
            case 0:
                return ((SparseIntArray) obj).get(i);
            case 1:
                return ((SparseIntArray) obj).get(i);
            default:
                return super.j(i);
        }
    }

    @Override
    public final void p(int i, int i2, int i3) {
        switch (this.U) {
            case 2:
                if (!((p0c) this.V).f2) {
                    super.p(i, i2, i3);
                    return;
                }
                return;
            default:
                super.p(i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        switch (this.U) {
            case 2:
                if (!((p0c) this.V).f2) {
                    super.q(i, i2, i3, i4, i5, i6, z, z2);
                    return;
                }
                return;
            default:
                super.q(i, i2, i3, i4, i5, i6, z, z2);
                return;
        }
    }

    public jxb(p0c p0cVar, int i, boolean z) {
        super(i, true, z, null);
        this.U = (byte) 2;
        this.V = p0cVar;
    }
}
