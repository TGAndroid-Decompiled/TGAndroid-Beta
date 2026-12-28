package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class j3g extends n1g implements IInterface {
    public final byte b;

    public j3g(byte b) {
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

    public void T(Status status, jn7 jn7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(m5g m5gVar);

    public void V(Status status, ln7 ln7Var) {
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
                                Status status = (Status) o4g.a(parcel, Status.CREATOR);
                                o4g.d(parcel);
                                i1g.a();
                            }
                        } else {
                            Status status2 = (Status) o4g.a(parcel, Status.CREATOR);
                            kn7 kn7Var = (kn7) o4g.a(parcel, kn7.CREATOR);
                            o4g.d(parcel);
                            i1g.a();
                        }
                        return false;
                    }
                    o4g.d(parcel);
                    V((Status) o4g.a(parcel, Status.CREATOR), (ln7) o4g.a(parcel, ln7.CREATOR));
                    return true;
                }
                o4g.d(parcel);
                T((Status) o4g.a(parcel, Status.CREATOR), (jn7) o4g.a(parcel, jn7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        vu2 vu2Var = (vu2) o4g.a(parcel, vu2.CREATOR);
                        k3g k3gVar = (k3g) o4g.a(parcel, k3g.CREATOR);
                        o4g.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) o4g.a(parcel, Status.CREATOR);
                        o4g.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) o4g.a(parcel, Status.CREATOR);
                        o4g.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) o4g.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) o4g.a(parcel, GoogleSignInAccount.CREATOR);
                        o4g.d(parcel);
                        break;
                    case 8:
                        o4g.d(parcel);
                        U((m5g) o4g.a(parcel, m5g.CREATOR));
                        break;
                    case 9:
                        e5g e5gVar = (e5g) o4g.a(parcel, e5g.CREATOR);
                        o4g.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
