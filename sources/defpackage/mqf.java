package defpackage;

import android.content.Context;
public final class mqf implements l23, fqg, tu3, ar2, esi {
    @Override
    public final int a(Context context, String str, boolean z) {
        return vu3.d(context, str, z);
    }

    @Override
    public final int b(Context context, String str) {
        return vu3.a(context, str);
    }

    @Override
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        return new ke9(hm2Var.d(ojh.class));
    }
}
