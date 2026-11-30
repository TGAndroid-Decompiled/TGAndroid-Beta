package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class n8d extends r6d implements IInterface {
    public final byte b;

    public n8d(byte b) {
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

    public void T(Status status, di7 di7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(qad qadVar);

    public void V(Status status, fi7 fi7Var) {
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
                                Status status = (Status) s9d.a(parcel, Status.CREATOR);
                                s9d.d(parcel);
                                m6d.a();
                            }
                        } else {
                            Status status2 = (Status) s9d.a(parcel, Status.CREATOR);
                            ei7 ei7Var = (ei7) s9d.a(parcel, ei7.CREATOR);
                            s9d.d(parcel);
                            m6d.a();
                        }
                        return false;
                    }
                    s9d.d(parcel);
                    V((Status) s9d.a(parcel, Status.CREATOR), (fi7) s9d.a(parcel, fi7.CREATOR));
                    return true;
                }
                s9d.d(parcel);
                T((Status) s9d.a(parcel, Status.CREATOR), (di7) s9d.a(parcel, di7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        ft2 ft2Var = (ft2) s9d.a(parcel, ft2.CREATOR);
                        o8d o8dVar = (o8d) s9d.a(parcel, o8d.CREATOR);
                        s9d.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) s9d.a(parcel, Status.CREATOR);
                        s9d.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) s9d.a(parcel, Status.CREATOR);
                        s9d.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) s9d.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) s9d.a(parcel, GoogleSignInAccount.CREATOR);
                        s9d.d(parcel);
                        break;
                    case 8:
                        s9d.d(parcel);
                        U((qad) s9d.a(parcel, qad.CREATOR));
                        break;
                    case 9:
                        iad iadVar = (iad) s9d.a(parcel, iad.CREATOR);
                        s9d.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
