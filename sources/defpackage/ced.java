package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class ced extends gcd implements IInterface {
    public final byte b;

    public ced(byte b) {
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

    public void T(Status status, rl7 rl7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(fgd fgdVar);

    public void V(Status status, tl7 tl7Var) {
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
                                Status status = (Status) hfd.a(parcel, Status.CREATOR);
                                hfd.d(parcel);
                                i8d.b();
                            }
                        } else {
                            Status status2 = (Status) hfd.a(parcel, Status.CREATOR);
                            sl7 sl7Var = (sl7) hfd.a(parcel, sl7.CREATOR);
                            hfd.d(parcel);
                            i8d.b();
                        }
                        return false;
                    }
                    hfd.d(parcel);
                    V((Status) hfd.a(parcel, Status.CREATOR), (tl7) hfd.a(parcel, tl7.CREATOR));
                    return true;
                }
                hfd.d(parcel);
                T((Status) hfd.a(parcel, Status.CREATOR), (rl7) hfd.a(parcel, rl7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        wu2 wu2Var = (wu2) hfd.a(parcel, wu2.CREATOR);
                        ded dedVar = (ded) hfd.a(parcel, ded.CREATOR);
                        hfd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) hfd.a(parcel, Status.CREATOR);
                        hfd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) hfd.a(parcel, Status.CREATOR);
                        hfd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) hfd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) hfd.a(parcel, GoogleSignInAccount.CREATOR);
                        hfd.d(parcel);
                        break;
                    case 8:
                        hfd.d(parcel);
                        U((fgd) hfd.a(parcel, fgd.CREATOR));
                        break;
                    case 9:
                        xfd xfdVar = (xfd) hfd.a(parcel, xfd.CREATOR);
                        hfd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
