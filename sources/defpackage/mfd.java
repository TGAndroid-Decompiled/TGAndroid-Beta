package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class mfd extends mad implements IInterface {
    public final byte b;
    public final pfd c;

    public mfd(pfd pfdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = pfdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        pfd pfdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) gfd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) gfd.a(parcel, Status.CREATOR);
                gfd.b(parcel);
                h7d.b();
                return false;
            case 102:
                Status status2 = (Status) gfd.a(parcel, Status.CREATOR);
                gfd.b(parcel);
                switch (b) {
                    case 0:
                        pfdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) gfd.a(parcel, Status.CREATOR);
                gfd.b(parcel);
                switch (b) {
                    case 1:
                        pfdVar.a(status3);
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
