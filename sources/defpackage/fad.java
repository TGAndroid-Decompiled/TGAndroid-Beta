package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class fad extends j8d implements IInterface {
    public final byte b;

    public fad(byte b) {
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

    public void T(Status status, gj7 gj7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(icd icdVar);

    public void V(Status status, ij7 ij7Var) {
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
                                Status status = (Status) kbd.a(parcel, Status.CREATOR);
                                kbd.d(parcel);
                                p4d.b();
                            }
                        } else {
                            Status status2 = (Status) kbd.a(parcel, Status.CREATOR);
                            hj7 hj7Var = (hj7) kbd.a(parcel, hj7.CREATOR);
                            kbd.d(parcel);
                            p4d.b();
                        }
                        return false;
                    }
                    kbd.d(parcel);
                    V((Status) kbd.a(parcel, Status.CREATOR), (ij7) kbd.a(parcel, ij7.CREATOR));
                    return true;
                }
                kbd.d(parcel);
                T((Status) kbd.a(parcel, Status.CREATOR), (gj7) kbd.a(parcel, gj7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        gt2 gt2Var = (gt2) kbd.a(parcel, gt2.CREATOR);
                        gad gadVar = (gad) kbd.a(parcel, gad.CREATOR);
                        kbd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) kbd.a(parcel, Status.CREATOR);
                        kbd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) kbd.a(parcel, Status.CREATOR);
                        kbd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) kbd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) kbd.a(parcel, GoogleSignInAccount.CREATOR);
                        kbd.d(parcel);
                        break;
                    case 8:
                        kbd.d(parcel);
                        U((icd) kbd.a(parcel, icd.CREATOR));
                        break;
                    case 9:
                        acd acdVar = (acd) kbd.a(parcel, acd.CREATOR);
                        kbd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
