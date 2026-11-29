package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class dcd extends d7d implements IInterface {
    public final byte b;
    public final gcd c;

    public dcd(gcd gcdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = gcdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        gcd gcdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) xbd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) xbd.a(parcel, Status.CREATOR);
                xbd.b(parcel);
                w3d.b();
                return false;
            case 102:
                Status status2 = (Status) xbd.a(parcel, Status.CREATOR);
                xbd.b(parcel);
                switch (b) {
                    case 0:
                        gcdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) xbd.a(parcel, Status.CREATOR);
                xbd.b(parcel);
                switch (b) {
                    case 1:
                        gcdVar.a(status3);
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
