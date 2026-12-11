package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class rhd extends scd implements IInterface {
    public final byte b;
    public final uhd c;

    public rhd(uhd uhdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = uhdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        uhd uhdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) lhd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) lhd.a(parcel, Status.CREATOR);
                lhd.b(parcel);
                t8d.b();
                return false;
            case 102:
                Status status2 = (Status) lhd.a(parcel, Status.CREATOR);
                lhd.b(parcel);
                switch (b) {
                    case 0:
                        uhdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) lhd.a(parcel, Status.CREATOR);
                lhd.b(parcel);
                switch (b) {
                    case 1:
                        uhdVar.a(status3);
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
