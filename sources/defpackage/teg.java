package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class teg extends xcg implements IInterface {
    public final byte b;

    public teg(byte b) {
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

    public void T(Status status, ik7 ik7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(xgg xggVar);

    public void V(Status status, kk7 kk7Var) {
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
                                Status status = (Status) yfg.a(parcel, Status.CREATOR);
                                yfg.d(parcel);
                                scg.a();
                            }
                        } else {
                            Status status2 = (Status) yfg.a(parcel, Status.CREATOR);
                            jk7 jk7Var = (jk7) yfg.a(parcel, jk7.CREATOR);
                            yfg.d(parcel);
                            scg.a();
                        }
                        return false;
                    }
                    yfg.d(parcel);
                    V((Status) yfg.a(parcel, Status.CREATOR), (kk7) yfg.a(parcel, kk7.CREATOR));
                    return true;
                }
                yfg.d(parcel);
                T((Status) yfg.a(parcel, Status.CREATOR), (ik7) yfg.a(parcel, ik7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        gt2 gt2Var = (gt2) yfg.a(parcel, gt2.CREATOR);
                        ueg uegVar = (ueg) yfg.a(parcel, ueg.CREATOR);
                        yfg.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) yfg.a(parcel, Status.CREATOR);
                        yfg.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) yfg.a(parcel, Status.CREATOR);
                        yfg.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) yfg.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) yfg.a(parcel, GoogleSignInAccount.CREATOR);
                        yfg.d(parcel);
                        break;
                    case 8:
                        yfg.d(parcel);
                        U((xgg) yfg.a(parcel, xgg.CREATOR));
                        break;
                    case 9:
                        pgg pggVar = (pgg) yfg.a(parcel, pgg.CREATOR);
                        yfg.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
