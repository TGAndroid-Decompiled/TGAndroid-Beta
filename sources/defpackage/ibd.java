package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class ibd extends m9d implements IInterface {
    public final byte b;

    public ibd(byte b) {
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

    public void T(Status status, hk7 hk7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(ldd lddVar);

    public void V(Status status, jk7 jk7Var) {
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
                                Status status = (Status) ncd.a(parcel, Status.CREATOR);
                                ncd.d(parcel);
                                s5d.b();
                            }
                        } else {
                            Status status2 = (Status) ncd.a(parcel, Status.CREATOR);
                            ik7 ik7Var = (ik7) ncd.a(parcel, ik7.CREATOR);
                            ncd.d(parcel);
                            s5d.b();
                        }
                        return false;
                    }
                    ncd.d(parcel);
                    V((Status) ncd.a(parcel, Status.CREATOR), (jk7) ncd.a(parcel, jk7.CREATOR));
                    return true;
                }
                ncd.d(parcel);
                T((Status) ncd.a(parcel, Status.CREATOR), (hk7) ncd.a(parcel, hk7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        zt2 zt2Var = (zt2) ncd.a(parcel, zt2.CREATOR);
                        jbd jbdVar = (jbd) ncd.a(parcel, jbd.CREATOR);
                        ncd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) ncd.a(parcel, Status.CREATOR);
                        ncd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) ncd.a(parcel, Status.CREATOR);
                        ncd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) ncd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ncd.a(parcel, GoogleSignInAccount.CREATOR);
                        ncd.d(parcel);
                        break;
                    case 8:
                        ncd.d(parcel);
                        U((ldd) ncd.a(parcel, ldd.CREATOR));
                        break;
                    case 9:
                        ddd dddVar = (ddd) ncd.a(parcel, ddd.CREATOR);
                        ncd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
