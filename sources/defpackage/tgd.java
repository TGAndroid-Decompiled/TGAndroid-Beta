package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class tgd extends xed implements IInterface {
    public final byte b;

    public tgd(byte b) {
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

    public void T(Status status, nn7 nn7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(wid widVar);

    public void V(Status status, pn7 pn7Var) {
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
                                Status status = (Status) yhd.a(parcel, Status.CREATOR);
                                yhd.d(parcel);
                                bbd.b();
                            }
                        } else {
                            Status status2 = (Status) yhd.a(parcel, Status.CREATOR);
                            on7 on7Var = (on7) yhd.a(parcel, on7.CREATOR);
                            yhd.d(parcel);
                            bbd.b();
                        }
                        return false;
                    }
                    yhd.d(parcel);
                    V((Status) yhd.a(parcel, Status.CREATOR), (pn7) yhd.a(parcel, pn7.CREATOR));
                    return true;
                }
                yhd.d(parcel);
                T((Status) yhd.a(parcel, Status.CREATOR), (nn7) yhd.a(parcel, nn7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        mv2 mv2Var = (mv2) yhd.a(parcel, mv2.CREATOR);
                        ugd ugdVar = (ugd) yhd.a(parcel, ugd.CREATOR);
                        yhd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) yhd.a(parcel, Status.CREATOR);
                        yhd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) yhd.a(parcel, Status.CREATOR);
                        yhd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) yhd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) yhd.a(parcel, GoogleSignInAccount.CREATOR);
                        yhd.d(parcel);
                        break;
                    case 8:
                        yhd.d(parcel);
                        U((wid) yhd.a(parcel, wid.CREATOR));
                        break;
                    case 9:
                        oid oidVar = (oid) yhd.a(parcel, oid.CREATOR);
                        yhd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
