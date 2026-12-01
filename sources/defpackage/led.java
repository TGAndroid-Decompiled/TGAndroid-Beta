package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class led extends m9d implements IInterface {
    public final byte b;
    public final oed c;

    public led(oed oedVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = oedVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        oed oedVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) fed.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) fed.a(parcel, Status.CREATOR);
                fed.b(parcel);
                s5d.b();
                return false;
            case 102:
                Status status2 = (Status) fed.a(parcel, Status.CREATOR);
                fed.b(parcel);
                switch (b) {
                    case 0:
                        oedVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) fed.a(parcel, Status.CREATOR);
                fed.b(parcel);
                switch (b) {
                    case 1:
                        oedVar.a(status3);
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
