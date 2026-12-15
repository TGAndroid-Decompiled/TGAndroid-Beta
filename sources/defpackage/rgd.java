package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class rgd extends ved implements IInterface {
    public final byte b;

    public rgd(byte b) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 1);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 1);
                return;
            default:
                return;
        }
    }

    public void T(Status status, ln7 ln7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(uid uidVar);

    public void V(Status status, nn7 nn7Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                Status status = (Status) whd.a(parcel, Status.CREATOR);
                                whd.d(parcel);
                                zad.b();
                            }
                        } else {
                            Status status2 = (Status) whd.a(parcel, Status.CREATOR);
                            mn7 mn7Var = (mn7) whd.a(parcel, mn7.CREATOR);
                            whd.d(parcel);
                            zad.b();
                        }
                        return false;
                    }
                    whd.d(parcel);
                    V((Status) whd.a(parcel, Status.CREATOR), (nn7) whd.a(parcel, nn7.CREATOR));
                    return true;
                }
                whd.d(parcel);
                T((Status) whd.a(parcel, Status.CREATOR), (ln7) whd.a(parcel, ln7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        mv2 mv2Var = (mv2) whd.a(parcel, mv2.CREATOR);
                        sgd sgdVar = (sgd) whd.a(parcel, sgd.CREATOR);
                        whd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) whd.a(parcel, Status.CREATOR);
                        whd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) whd.a(parcel, Status.CREATOR);
                        whd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) whd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) whd.a(parcel, GoogleSignInAccount.CREATOR);
                        whd.d(parcel);
                        break;
                    case 8:
                        whd.d(parcel);
                        U((uid) whd.a(parcel, uid.CREATOR));
                        break;
                    case 9:
                        mid midVar = (mid) whd.a(parcel, mid.CREATOR);
                        whd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
