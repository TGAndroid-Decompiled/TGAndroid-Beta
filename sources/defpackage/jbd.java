package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class jbd extends n9d implements IInterface {
    public final byte b;

    public jbd(byte b) {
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

    public void T(Status status, hk7 hk7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(mdd mddVar);

    public void V(Status status, jk7 jk7Var) {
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
                                Status status = (Status) ocd.a(parcel, Status.CREATOR);
                                ocd.d(parcel);
                                u5d.b();
                            }
                        } else {
                            Status status2 = (Status) ocd.a(parcel, Status.CREATOR);
                            ik7 ik7Var = (ik7) ocd.a(parcel, ik7.CREATOR);
                            ocd.d(parcel);
                            u5d.b();
                        }
                        return false;
                    }
                    ocd.d(parcel);
                    V((Status) ocd.a(parcel, Status.CREATOR), (jk7) ocd.a(parcel, jk7.CREATOR));
                    return true;
                }
                ocd.d(parcel);
                T((Status) ocd.a(parcel, Status.CREATOR), (hk7) ocd.a(parcel, hk7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        zt2 zt2Var = (zt2) ocd.a(parcel, zt2.CREATOR);
                        kbd kbdVar = (kbd) ocd.a(parcel, kbd.CREATOR);
                        ocd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) ocd.a(parcel, Status.CREATOR);
                        ocd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) ocd.a(parcel, Status.CREATOR);
                        ocd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) ocd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ocd.a(parcel, GoogleSignInAccount.CREATOR);
                        ocd.d(parcel);
                        break;
                    case 8:
                        ocd.d(parcel);
                        U((mdd) ocd.a(parcel, mdd.CREATOR));
                        break;
                    case 9:
                        edd eddVar = (edd) ocd.a(parcel, edd.CREATOR);
                        ocd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
