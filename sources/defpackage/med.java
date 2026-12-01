package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class med extends n9d implements IInterface {
    public final byte b;
    public final ped c;

    public med(ped pedVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = pedVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        ped pedVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ged.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) ged.a(parcel, Status.CREATOR);
                ged.b(parcel);
                u5d.b();
                return false;
            case 102:
                Status status2 = (Status) ged.a(parcel, Status.CREATOR);
                ged.b(parcel);
                switch (b) {
                    case 0:
                        pedVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) ged.a(parcel, Status.CREATOR);
                ged.b(parcel);
                switch (b) {
                    case 1:
                        pedVar.a(status3);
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
