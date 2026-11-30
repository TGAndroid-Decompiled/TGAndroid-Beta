package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class pcd extends c4 {
    public static final Parcelable.Creator<pcd> CREATOR = new had((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public pcd(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 2, this.b, i);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.k(parcel, 4, this.d, i);
        u2f.s(parcel, r);
    }
}
