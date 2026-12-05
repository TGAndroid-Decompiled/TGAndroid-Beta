package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class ahd extends acd implements IInterface {
    public final byte b;
    public final dhd c;

    public ahd(dhd dhdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = dhdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        dhd dhdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ugd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) ugd.a(parcel, Status.CREATOR);
                ugd.b(parcel);
                b8d.b();
                return false;
            case 102:
                Status status2 = (Status) ugd.a(parcel, Status.CREATOR);
                ugd.b(parcel);
                switch (b) {
                    case 0:
                        dhdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) ugd.a(parcel, Status.CREATOR);
                ugd.b(parcel);
                switch (b) {
                    case 1:
                        dhdVar.a(status3);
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
