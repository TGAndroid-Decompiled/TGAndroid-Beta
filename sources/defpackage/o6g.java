package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class o6g extends n1g implements IInterface {
    public final byte b;
    public final r6g c;

    public o6g(r6g r6gVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = r6gVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        r6g r6gVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) i6g.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) i6g.a(parcel, Status.CREATOR);
                i6g.b(parcel);
                i1g.a();
                return false;
            case 102:
                Status status2 = (Status) i6g.a(parcel, Status.CREATOR);
                i6g.b(parcel);
                switch (b) {
                    case 0:
                        r6gVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) i6g.a(parcel, Status.CREATOR);
                i6g.b(parcel);
                switch (b) {
                    case 1:
                        r6gVar.a(status3);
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
