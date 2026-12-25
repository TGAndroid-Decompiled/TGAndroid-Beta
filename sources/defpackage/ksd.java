package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class ksd extends oqd implements IInterface {
    public final byte b;

    public ksd(byte b) {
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

    public void T(Status status, cu7 cu7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(nud nudVar);

    public void V(Status status, eu7 eu7Var) {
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
                                Status status = (Status) ptd.a(parcel, Status.CREATOR);
                                ptd.d(parcel);
                                pod.b();
                            }
                        } else {
                            Status status2 = (Status) ptd.a(parcel, Status.CREATOR);
                            du7 du7Var = (du7) ptd.a(parcel, du7.CREATOR);
                            ptd.d(parcel);
                            pod.b();
                        }
                        return false;
                    }
                    ptd.d(parcel);
                    V((Status) ptd.a(parcel, Status.CREATOR), (eu7) ptd.a(parcel, eu7.CREATOR));
                    return true;
                }
                ptd.d(parcel);
                T((Status) ptd.a(parcel, Status.CREATOR), (cu7) ptd.a(parcel, cu7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        tx2 tx2Var = (tx2) ptd.a(parcel, tx2.CREATOR);
                        lsd lsdVar = (lsd) ptd.a(parcel, lsd.CREATOR);
                        ptd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) ptd.a(parcel, Status.CREATOR);
                        ptd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) ptd.a(parcel, Status.CREATOR);
                        ptd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) ptd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ptd.a(parcel, GoogleSignInAccount.CREATOR);
                        ptd.d(parcel);
                        break;
                    case 8:
                        ptd.d(parcel);
                        U((nud) ptd.a(parcel, nud.CREATOR));
                        break;
                    case 9:
                        fud fudVar = (fud) ptd.a(parcel, fud.CREATOR);
                        ptd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
