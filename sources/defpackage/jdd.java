package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class jdd extends j8d implements IInterface {
    public final byte b;
    public final mdd c;

    public jdd(mdd mddVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = mddVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        mdd mddVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ddd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) ddd.a(parcel, Status.CREATOR);
                ddd.b(parcel);
                p4d.b();
                return false;
            case 102:
                Status status2 = (Status) ddd.a(parcel, Status.CREATOR);
                ddd.b(parcel);
                switch (b) {
                    case 0:
                        mddVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) ddd.a(parcel, Status.CREATOR);
                ddd.b(parcel);
                switch (b) {
                    case 1:
                        mddVar.a(status3);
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
