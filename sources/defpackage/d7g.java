package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class d7g extends h5g implements IInterface {
    public final byte b;

    public d7g(byte b) {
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

    public void T(Status status, oo7 oo7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(g9g g9gVar);

    public void V(Status status, qo7 qo7Var) {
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
                                Status status = (Status) i8g.a(parcel, Status.CREATOR);
                                i8g.d(parcel);
                                i3g.b();
                            }
                        } else {
                            Status status2 = (Status) i8g.a(parcel, Status.CREATOR);
                            po7 po7Var = (po7) i8g.a(parcel, po7.CREATOR);
                            i8g.d(parcel);
                            i3g.b();
                        }
                        return false;
                    }
                    i8g.d(parcel);
                    V((Status) i8g.a(parcel, Status.CREATOR), (qo7) i8g.a(parcel, qo7.CREATOR));
                    return true;
                }
                i8g.d(parcel);
                T((Status) i8g.a(parcel, Status.CREATOR), (oo7) i8g.a(parcel, oo7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        wu2 wu2Var = (wu2) i8g.a(parcel, wu2.CREATOR);
                        e7g e7gVar = (e7g) i8g.a(parcel, e7g.CREATOR);
                        i8g.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) i8g.a(parcel, Status.CREATOR);
                        i8g.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) i8g.a(parcel, Status.CREATOR);
                        i8g.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) i8g.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) i8g.a(parcel, GoogleSignInAccount.CREATOR);
                        i8g.d(parcel);
                        break;
                    case 8:
                        i8g.d(parcel);
                        U((g9g) i8g.a(parcel, g9g.CREATOR));
                        break;
                    case 9:
                        y8g y8gVar = (y8g) i8g.a(parcel, y8g.CREATOR);
                        i8g.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
