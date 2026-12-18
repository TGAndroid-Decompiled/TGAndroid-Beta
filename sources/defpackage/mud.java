package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class mud extends jpd implements IInterface {
    public final byte b;
    public final pud c;

    public mud(pud pudVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = pudVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        pud pudVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) gud.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) gud.a(parcel, Status.CREATOR);
                gud.b(parcel);
                hpd.a();
                return false;
            case 102:
                Status status2 = (Status) gud.a(parcel, Status.CREATOR);
                gud.b(parcel);
                switch (b) {
                    case 0:
                        pudVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) gud.a(parcel, Status.CREATOR);
                gud.b(parcel);
                switch (b) {
                    case 1:
                        pudVar.a(status3);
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
