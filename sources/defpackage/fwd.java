package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class fwd extends c4 {
    public static final Parcelable.Creator<fwd> CREATOR = new vtd((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public fwd(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 2, this.b, i);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        umf.k(parcel, 4, this.d, i);
        umf.s(parcel, r);
    }
}
