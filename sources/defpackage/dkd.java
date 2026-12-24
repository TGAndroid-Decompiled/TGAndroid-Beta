package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class dkd extends hid implements IInterface {
    public final byte b;

    public dkd(byte b) {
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

    public void T(Status status, po7 po7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(gmd gmdVar);

    public void V(Status status, ro7 ro7Var) {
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
                                Status status = (Status) ild.a(parcel, Status.CREATOR);
                                ild.d(parcel);
                                hed.b();
                            }
                        } else {
                            Status status2 = (Status) ild.a(parcel, Status.CREATOR);
                            qo7 qo7Var = (qo7) ild.a(parcel, qo7.CREATOR);
                            ild.d(parcel);
                            hed.b();
                        }
                        return false;
                    }
                    ild.d(parcel);
                    V((Status) ild.a(parcel, Status.CREATOR), (ro7) ild.a(parcel, ro7.CREATOR));
                    return true;
                }
                ild.d(parcel);
                T((Status) ild.a(parcel, Status.CREATOR), (po7) ild.a(parcel, po7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        kv2 kv2Var = (kv2) ild.a(parcel, kv2.CREATOR);
                        ekd ekdVar = (ekd) ild.a(parcel, ekd.CREATOR);
                        ild.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) ild.a(parcel, Status.CREATOR);
                        ild.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) ild.a(parcel, Status.CREATOR);
                        ild.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) ild.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ild.a(parcel, GoogleSignInAccount.CREATOR);
                        ild.d(parcel);
                        break;
                    case 8:
                        ild.d(parcel);
                        U((gmd) ild.a(parcel, gmd.CREATOR));
                        break;
                    case 9:
                        yld yldVar = (yld) ild.a(parcel, yld.CREATOR);
                        ild.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
