package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class ujd extends ted implements IInterface {
    public final byte b;
    public final xjd c;

    public ujd(xjd xjdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = xjdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        xjd xjdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ojd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) ojd.a(parcel, Status.CREATOR);
                ojd.b(parcel);
                xad.b();
                return false;
            case 102:
                Status status2 = (Status) ojd.a(parcel, Status.CREATOR);
                ojd.b(parcel);
                switch (b) {
                    case 0:
                        xjdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) ojd.a(parcel, Status.CREATOR);
                ojd.b(parcel);
                switch (b) {
                    case 1:
                        xjdVar.a(status3);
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
