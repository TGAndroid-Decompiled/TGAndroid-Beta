package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
public final class rz7 extends c4 {
    public static final Parcelable.Creator<rz7> CREATOR = new rvf((byte) 3);
    public final int a;
    public final String b;
    public final CommonWalletObject c;

    public rz7(int i, String str, String str2, CommonWalletObject commonWalletObject) {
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
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.l(parcel, 3, this.b);
        q9f.k(parcel, 4, this.c, i);
        q9f.s(parcel, r);
    }
}
