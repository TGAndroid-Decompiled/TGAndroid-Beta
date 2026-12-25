package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class qvd extends oqd implements IInterface {
    public final byte b;
    public final tvd c;

    public qvd(tvd tvdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = tvdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        tvd tvdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) kvd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) kvd.a(parcel, Status.CREATOR);
                kvd.b(parcel);
                pod.b();
                return false;
            case 102:
                Status status2 = (Status) kvd.a(parcel, Status.CREATOR);
                kvd.b(parcel);
                switch (b) {
                    case 0:
                        tvdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) kvd.a(parcel, Status.CREATOR);
                kvd.b(parcel);
                switch (b) {
                    case 1:
                        tvdVar.a(status3);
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
