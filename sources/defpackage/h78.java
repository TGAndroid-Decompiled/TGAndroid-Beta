package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
public final class h78 extends c4 {
    public static final Parcelable.Creator<h78> CREATOR = new j8g((byte) 3);
    public final int a;
    public final String b;
    public final CommonWalletObject c;

    public h78(int i, String str, String str2, CommonWalletObject commonWalletObject) {
        this.a = i;
        this.b = str2;
        if (i < 3) {
            CommonWalletObject commonWalletObject2 = new CommonWalletObject();
            commonWalletObject2.a = str;
            this.c = commonWalletObject2;
            return;
        }
        this.c = commonWalletObject;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.l(parcel, 3, this.b);
        umf.k(parcel, 4, this.c, i);
        umf.s(parcel, r);
    }
}
