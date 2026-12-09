package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class ved extends zcd implements IInterface {
    public final byte b;

    public ved(byte b) {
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

    public void T(Status status, xm7 xm7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(ygd ygdVar);

    public void V(Status status, zm7 zm7Var) {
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
                                Status status = (Status) agd.a(parcel, Status.CREATOR);
                                agd.d(parcel);
                                c9d.b();
                            }
                        } else {
                            Status status2 = (Status) agd.a(parcel, Status.CREATOR);
                            ym7 ym7Var = (ym7) agd.a(parcel, ym7.CREATOR);
                            agd.d(parcel);
                            c9d.b();
                        }
                        return false;
                    }
                    agd.d(parcel);
                    V((Status) agd.a(parcel, Status.CREATOR), (zm7) agd.a(parcel, zm7.CREATOR));
                    return true;
                }
                agd.d(parcel);
                T((Status) agd.a(parcel, Status.CREATOR), (xm7) agd.a(parcel, xm7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        bv2 bv2Var = (bv2) agd.a(parcel, bv2.CREATOR);
                        wed wedVar = (wed) agd.a(parcel, wed.CREATOR);
                        agd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) agd.a(parcel, Status.CREATOR);
                        agd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) agd.a(parcel, Status.CREATOR);
                        agd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) agd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) agd.a(parcel, GoogleSignInAccount.CREATOR);
                        agd.d(parcel);
                        break;
                    case 8:
                        agd.d(parcel);
                        U((ygd) agd.a(parcel, ygd.CREATOR));
                        break;
                    case 9:
                        qgd qgdVar = (qgd) agd.a(parcel, qgd.CREATOR);
                        agd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
