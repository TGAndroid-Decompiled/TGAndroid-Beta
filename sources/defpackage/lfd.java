package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class lfd extends lad implements IInterface {
    public final byte b;
    public final ofd c;

    public lfd(ofd ofdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = ofdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        ofd ofdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ffd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) ffd.a(parcel, Status.CREATOR);
                ffd.b(parcel);
                h7d.b();
                return false;
            case 102:
                Status status2 = (Status) ffd.a(parcel, Status.CREATOR);
                ffd.b(parcel);
                switch (b) {
                    case 0:
                        ofdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) ffd.a(parcel, Status.CREATOR);
                ffd.b(parcel);
                switch (b) {
                    case 1:
                        ofdVar.a(status3);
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
