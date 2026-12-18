package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class frd extends jpd implements IInterface {
    public final byte b;

    public frd(byte b) {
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

    public void T(Status status, et7 et7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(jtd jtdVar);

    public void V(Status status, gt7 gt7Var) {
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
                                Status status = (Status) lsd.a(parcel, Status.CREATOR);
                                lsd.d(parcel);
                                hpd.a();
                            }
                        } else {
                            Status status2 = (Status) lsd.a(parcel, Status.CREATOR);
                            ft7 ft7Var = (ft7) lsd.a(parcel, ft7.CREATOR);
                            lsd.d(parcel);
                            hpd.a();
                        }
                        return false;
                    }
                    lsd.d(parcel);
                    V((Status) lsd.a(parcel, Status.CREATOR), (gt7) lsd.a(parcel, gt7.CREATOR));
                    return true;
                }
                lsd.d(parcel);
                T((Status) lsd.a(parcel, Status.CREATOR), (et7) lsd.a(parcel, et7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        sw2 sw2Var = (sw2) lsd.a(parcel, sw2.CREATOR);
                        hrd hrdVar = (hrd) lsd.a(parcel, hrd.CREATOR);
                        lsd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) lsd.a(parcel, Status.CREATOR);
                        lsd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) lsd.a(parcel, Status.CREATOR);
                        lsd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) lsd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) lsd.a(parcel, GoogleSignInAccount.CREATOR);
                        lsd.d(parcel);
                        break;
                    case 8:
                        lsd.d(parcel);
                        U((jtd) lsd.a(parcel, jtd.CREATOR));
                        break;
                    case 9:
                        btd btdVar = (btd) lsd.a(parcel, btd.CREATOR);
                        lsd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
