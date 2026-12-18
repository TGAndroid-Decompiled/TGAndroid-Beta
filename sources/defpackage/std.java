package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class std extends c4 {
    public static final Parcelable.Creator<std> CREATOR = new ird((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public std(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 2, this.b, i);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        hkf.k(parcel, 4, this.d, i);
        hkf.s(parcel, r);
    }
}
