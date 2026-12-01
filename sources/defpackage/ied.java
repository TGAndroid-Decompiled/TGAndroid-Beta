package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class ied extends j9d implements IInterface {
    public final byte b;
    public final led c;

    public ied(led ledVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = ledVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        led ledVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ced.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) ced.a(parcel, Status.CREATOR);
                ced.b(parcel);
                p5d.b();
                return false;
            case 102:
                Status status2 = (Status) ced.a(parcel, Status.CREATOR);
                ced.b(parcel);
                switch (b) {
                    case 0:
                        ledVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) ced.a(parcel, Status.CREATOR);
                ced.b(parcel);
                switch (b) {
                    case 1:
                        ledVar.a(status3);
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
