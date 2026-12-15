package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class ggd extends ked implements IInterface {
    public final byte b;

    public ggd(byte b) {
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

    public void T(Status status, hn7 hn7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(jid jidVar);

    public void V(Status status, jn7 jn7Var) {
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
                                Status status = (Status) lhd.a(parcel, Status.CREATOR);
                                lhd.d(parcel);
                                oad.b();
                            }
                        } else {
                            Status status2 = (Status) lhd.a(parcel, Status.CREATOR);
                            in7 in7Var = (in7) lhd.a(parcel, in7.CREATOR);
                            lhd.d(parcel);
                            oad.b();
                        }
                        return false;
                    }
                    lhd.d(parcel);
                    V((Status) lhd.a(parcel, Status.CREATOR), (jn7) lhd.a(parcel, jn7.CREATOR));
                    return true;
                }
                lhd.d(parcel);
                T((Status) lhd.a(parcel, Status.CREATOR), (hn7) lhd.a(parcel, hn7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        mv2 mv2Var = (mv2) lhd.a(parcel, mv2.CREATOR);
                        hgd hgdVar = (hgd) lhd.a(parcel, hgd.CREATOR);
                        lhd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) lhd.a(parcel, Status.CREATOR);
                        lhd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) lhd.a(parcel, Status.CREATOR);
                        lhd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) lhd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) lhd.a(parcel, GoogleSignInAccount.CREATOR);
                        lhd.d(parcel);
                        break;
                    case 8:
                        lhd.d(parcel);
                        U((jid) lhd.a(parcel, jid.CREATOR));
                        break;
                    case 9:
                        bid bidVar = (bid) lhd.a(parcel, bid.CREATOR);
                        lhd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
