package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class v5g extends c4 {
    public static final Parcelable.Creator<v5g> CREATOR = new l3g((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public v5g(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 2, this.b, i);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        wwh.k(parcel, 4, this.d, i);
        wwh.s(parcel, r);
    }
}
