package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class mgd extends c4 {
    public static final Parcelable.Creator<mgd> CREATOR = new eed((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public mgd(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 2, this.b, i);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u6f.k(parcel, 4, this.d, i);
        u6f.s(parcel, r);
    }
}
