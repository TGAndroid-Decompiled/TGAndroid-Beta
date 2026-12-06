package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class ghd extends gcd implements IInterface {
    public final byte b;
    public final jhd c;

    public ghd(jhd jhdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = jhdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        jhd jhdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ahd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) ahd.a(parcel, Status.CREATOR);
                ahd.b(parcel);
                i8d.b();
                return false;
            case 102:
                Status status2 = (Status) ahd.a(parcel, Status.CREATOR);
                ahd.b(parcel);
                switch (b) {
                    case 0:
                        jhdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) ahd.a(parcel, Status.CREATOR);
                ahd.b(parcel);
                switch (b) {
                    case 1:
                        jhdVar.a(status3);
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
