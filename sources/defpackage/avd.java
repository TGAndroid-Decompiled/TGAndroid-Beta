package defpackage;

import android.content.Context;
public final class avd implements t2e, hy3, ju2, z4g {
    @Override
    public final int a(Context context, String str, boolean z) {
        return jy3.d(context, str, z);
    }

    @Override
    public final int b(Context context, String str) {
        return jy3.a(context, str);
    }

    @Override
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        return new vp9(pp2Var.e(ewe.class));
    }
}
