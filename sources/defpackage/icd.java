package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class icd extends mad implements IInterface {
    public final byte b;

    public icd(byte b) {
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

    public void T(Status status, al7 al7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(led ledVar);

    public void V(Status status, cl7 cl7Var) {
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
                                Status status = (Status) ndd.a(parcel, Status.CREATOR);
                                ndd.d(parcel);
                                h7d.b();
                            }
                        } else {
                            Status status2 = (Status) ndd.a(parcel, Status.CREATOR);
                            bl7 bl7Var = (bl7) ndd.a(parcel, bl7.CREATOR);
                            ndd.d(parcel);
                            h7d.b();
                        }
                        return false;
                    }
                    ndd.d(parcel);
                    V((Status) ndd.a(parcel, Status.CREATOR), (cl7) ndd.a(parcel, cl7.CREATOR));
                    return true;
                }
                ndd.d(parcel);
                T((Status) ndd.a(parcel, Status.CREATOR), (al7) ndd.a(parcel, al7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        ru2 ru2Var = (ru2) ndd.a(parcel, ru2.CREATOR);
                        jcd jcdVar = (jcd) ndd.a(parcel, jcd.CREATOR);
                        ndd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) ndd.a(parcel, Status.CREATOR);
                        ndd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) ndd.a(parcel, Status.CREATOR);
                        ndd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) ndd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ndd.a(parcel, GoogleSignInAccount.CREATOR);
                        ndd.d(parcel);
                        break;
                    case 8:
                        ndd.d(parcel);
                        U((led) ndd.a(parcel, led.CREATOR));
                        break;
                    case 9:
                        ded dedVar = (ded) ndd.a(parcel, ded.CREATOR);
                        ndd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
