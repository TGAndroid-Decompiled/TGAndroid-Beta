package defpackage;
public final class un8 implements f38 {
    public final int a;
    public final kyc b;
    public final f38[] c;

    public un8(int i, kyc kycVar, f38[] f38VarArr) {
        this.a = i;
        this.b = kycVar;
        this.c = f38VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                kyc kycVar = this.b;
                if (kycVar != null) {
                    kycVar.a(iArr);
                }
                j38.e().n(this.c[0], i3);
            }
        }
    }
}
