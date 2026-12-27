package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
public final class c78 extends c4 {
    public static final Parcelable.Creator<c78> CREATOR = new qrh((byte) 3);
    public final int a;
    public final String b;
    public final CommonWalletObject c;

    public c78(int i, String str, String str2, CommonWalletObject commonWalletObject) {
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
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.l(parcel, 3, this.b);
        g6h.k(parcel, 4, this.c, i);
        g6h.s(parcel, r);
    }
}
