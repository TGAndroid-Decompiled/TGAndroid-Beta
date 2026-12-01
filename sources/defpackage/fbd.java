package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class fbd extends j9d implements IInterface {
    public final byte b;

    public fbd(byte b) {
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

    public void T(Status status, gk7 gk7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(idd iddVar);

    public void V(Status status, ik7 ik7Var) {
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
                                Status status = (Status) kcd.a(parcel, Status.CREATOR);
                                kcd.d(parcel);
                                p5d.b();
                            }
                        } else {
                            Status status2 = (Status) kcd.a(parcel, Status.CREATOR);
                            hk7 hk7Var = (hk7) kcd.a(parcel, hk7.CREATOR);
                            kcd.d(parcel);
                            p5d.b();
                        }
                        return false;
                    }
                    kcd.d(parcel);
                    V((Status) kcd.a(parcel, Status.CREATOR), (ik7) kcd.a(parcel, ik7.CREATOR));
                    return true;
                }
                kcd.d(parcel);
                T((Status) kcd.a(parcel, Status.CREATOR), (gk7) kcd.a(parcel, gk7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        zt2 zt2Var = (zt2) kcd.a(parcel, zt2.CREATOR);
                        gbd gbdVar = (gbd) kcd.a(parcel, gbd.CREATOR);
                        kcd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) kcd.a(parcel, Status.CREATOR);
                        kcd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) kcd.a(parcel, Status.CREATOR);
                        kcd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) kcd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) kcd.a(parcel, GoogleSignInAccount.CREATOR);
                        kcd.d(parcel);
                        break;
                    case 8:
                        kcd.d(parcel);
                        U((idd) kcd.a(parcel, idd.CREATOR));
                        break;
                    case 9:
                        add addVar = (add) kcd.a(parcel, add.CREATOR);
                        kcd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
