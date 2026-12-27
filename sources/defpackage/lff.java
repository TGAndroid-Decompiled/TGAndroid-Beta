package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class lff extends c4 {
    public static final Parcelable.Creator<lff> CREATOR = new bdf((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public lff(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.k(parcel, 2, this.b, i);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        g6h.k(parcel, 4, this.d, i);
        g6h.s(parcel, r);
    }
}
