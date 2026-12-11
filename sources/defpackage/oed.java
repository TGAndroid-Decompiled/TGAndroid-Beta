package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class oed extends scd implements IInterface {
    public final byte b;

    public oed(byte b) {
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

    public void T(Status status, km7 km7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(rgd rgdVar);

    public void V(Status status, mm7 mm7Var) {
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
                                Status status = (Status) tfd.a(parcel, Status.CREATOR);
                                tfd.d(parcel);
                                t8d.b();
                            }
                        } else {
                            Status status2 = (Status) tfd.a(parcel, Status.CREATOR);
                            lm7 lm7Var = (lm7) tfd.a(parcel, lm7.CREATOR);
                            tfd.d(parcel);
                            t8d.b();
                        }
                        return false;
                    }
                    tfd.d(parcel);
                    V((Status) tfd.a(parcel, Status.CREATOR), (mm7) tfd.a(parcel, mm7.CREATOR));
                    return true;
                }
                tfd.d(parcel);
                T((Status) tfd.a(parcel, Status.CREATOR), (km7) tfd.a(parcel, km7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        av2 av2Var = (av2) tfd.a(parcel, av2.CREATOR);
                        ped pedVar = (ped) tfd.a(parcel, ped.CREATOR);
                        tfd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) tfd.a(parcel, Status.CREATOR);
                        tfd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) tfd.a(parcel, Status.CREATOR);
                        tfd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) tfd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) tfd.a(parcel, GoogleSignInAccount.CREATOR);
                        tfd.d(parcel);
                        break;
                    case 8:
                        tfd.d(parcel);
                        U((rgd) tfd.a(parcel, rgd.CREATOR));
                        break;
                    case 9:
                        jgd jgdVar = (jgd) tfd.a(parcel, jgd.CREATOR);
                        tfd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
