package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class ttd extends xrd implements IInterface {
    public final byte b;

    public ttd(byte b) {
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

    public void T(Status status, qu7 qu7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(wvd wvdVar);

    public void V(Status status, su7 su7Var) {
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
                                Status status = (Status) yud.a(parcel, Status.CREATOR);
                                yud.d(parcel);
                                uod.b();
                            }
                        } else {
                            Status status2 = (Status) yud.a(parcel, Status.CREATOR);
                            ru7 ru7Var = (ru7) yud.a(parcel, ru7.CREATOR);
                            yud.d(parcel);
                            uod.b();
                        }
                        return false;
                    }
                    yud.d(parcel);
                    V((Status) yud.a(parcel, Status.CREATOR), (su7) yud.a(parcel, su7.CREATOR));
                    return true;
                }
                yud.d(parcel);
                T((Status) yud.a(parcel, Status.CREATOR), (qu7) yud.a(parcel, qu7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        vx2 vx2Var = (vx2) yud.a(parcel, vx2.CREATOR);
                        utd utdVar = (utd) yud.a(parcel, utd.CREATOR);
                        yud.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) yud.a(parcel, Status.CREATOR);
                        yud.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) yud.a(parcel, Status.CREATOR);
                        yud.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) yud.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) yud.a(parcel, GoogleSignInAccount.CREATOR);
                        yud.d(parcel);
                        break;
                    case 8:
                        yud.d(parcel);
                        U((wvd) yud.a(parcel, wvd.CREATOR));
                        break;
                    case 9:
                        ovd ovdVar = (ovd) yud.a(parcel, ovd.CREATOR);
                        yud.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
