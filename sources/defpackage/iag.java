package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class iag extends h5g implements IInterface {
    public final byte b;
    public final lag c;

    public iag(lag lagVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = lagVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        lag lagVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) cag.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) cag.a(parcel, Status.CREATOR);
                cag.b(parcel);
                i3g.b();
                return false;
            case 102:
                Status status2 = (Status) cag.a(parcel, Status.CREATOR);
                cag.b(parcel);
                switch (b) {
                    case 0:
                        lagVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) cag.a(parcel, Status.CREATOR);
                cag.b(parcel);
                switch (b) {
                    case 1:
                        lagVar.a(status3);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
