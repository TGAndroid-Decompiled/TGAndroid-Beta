package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class qbd extends r6d implements IInterface {
    public final byte b;
    public final tbd c;

    public qbd(tbd tbdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = tbdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        tbd tbdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) kbd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) kbd.a(parcel, Status.CREATOR);
                kbd.b(parcel);
                m6d.a();
                return false;
            case 102:
                Status status2 = (Status) kbd.a(parcel, Status.CREATOR);
                kbd.b(parcel);
                switch (b) {
                    case 0:
                        tbdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) kbd.a(parcel, Status.CREATOR);
                kbd.b(parcel);
                switch (b) {
                    case 1:
                        tbdVar.a(status3);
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
