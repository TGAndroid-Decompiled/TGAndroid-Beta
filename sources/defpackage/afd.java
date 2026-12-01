package defpackage;

import android.content.Context;
public final class afd implements bnd, cu3, wr2, gpf {
    @Override
    public final Object X(dn2 dn2Var) {
        return new qe9(dn2Var.c(mge.class));
    }

    @Override
    public final int a(Context context, String str, boolean z) {
        return eu3.d(context, str, z);
    }

    @Override
    public final int b(Context context, String str) {
        return eu3.a(context, str);
    }

    @Override
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
