package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class sed extends c4 {
    public static final Parcelable.Creator<sed> CREATOR = new kcd((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public sed(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 2, this.b, i);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        w4f.k(parcel, 4, this.d, i);
        w4f.s(parcel, r);
    }
}
