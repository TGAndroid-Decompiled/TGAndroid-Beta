package defpackage;

import android.content.Context;
public final class uhd implements vpd, bv3, os2, bsf {
    @Override
    public final int a(Context context, String str, boolean z) {
        return dv3.d(context, str, z);
    }

    @Override
    public final int b(Context context, String str) {
        return dv3.a(context, str);
    }

    @Override
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        return new xg9(vn2Var.e(fje.class));
    }
}
