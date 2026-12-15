package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class pgd extends ted implements IInterface {
    public final byte b;

    public pgd(byte b) {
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

    public void T(Status status, kn7 kn7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(sid sidVar);

    public void V(Status status, mn7 mn7Var) {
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
                                Status status = (Status) uhd.a(parcel, Status.CREATOR);
                                uhd.d(parcel);
                                xad.b();
                            }
                        } else {
                            Status status2 = (Status) uhd.a(parcel, Status.CREATOR);
                            ln7 ln7Var = (ln7) uhd.a(parcel, ln7.CREATOR);
                            uhd.d(parcel);
                            xad.b();
                        }
                        return false;
                    }
                    uhd.d(parcel);
                    V((Status) uhd.a(parcel, Status.CREATOR), (mn7) uhd.a(parcel, mn7.CREATOR));
                    return true;
                }
                uhd.d(parcel);
                T((Status) uhd.a(parcel, Status.CREATOR), (kn7) uhd.a(parcel, kn7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        mv2 mv2Var = (mv2) uhd.a(parcel, mv2.CREATOR);
                        qgd qgdVar = (qgd) uhd.a(parcel, qgd.CREATOR);
                        uhd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) uhd.a(parcel, Status.CREATOR);
                        uhd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) uhd.a(parcel, Status.CREATOR);
                        uhd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) uhd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) uhd.a(parcel, GoogleSignInAccount.CREATOR);
                        uhd.d(parcel);
                        break;
                    case 8:
                        uhd.d(parcel);
                        U((sid) uhd.a(parcel, sid.CREATOR));
                        break;
                    case 9:
                        kid kidVar = (kid) uhd.a(parcel, kid.CREATOR);
                        uhd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
