package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class hcd extends lad implements IInterface {
    public final byte b;

    public hcd(byte b) {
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

    public void T(Status status, zk7 zk7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(ked kedVar);

    public void V(Status status, bl7 bl7Var) {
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
                                Status status = (Status) mdd.a(parcel, Status.CREATOR);
                                mdd.d(parcel);
                                g7d.b();
                            }
                        } else {
                            Status status2 = (Status) mdd.a(parcel, Status.CREATOR);
                            al7 al7Var = (al7) mdd.a(parcel, al7.CREATOR);
                            mdd.d(parcel);
                            g7d.b();
                        }
                        return false;
                    }
                    mdd.d(parcel);
                    V((Status) mdd.a(parcel, Status.CREATOR), (bl7) mdd.a(parcel, bl7.CREATOR));
                    return true;
                }
                mdd.d(parcel);
                T((Status) mdd.a(parcel, Status.CREATOR), (zk7) mdd.a(parcel, zk7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        ru2 ru2Var = (ru2) mdd.a(parcel, ru2.CREATOR);
                        icd icdVar = (icd) mdd.a(parcel, icd.CREATOR);
                        mdd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) mdd.a(parcel, Status.CREATOR);
                        mdd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) mdd.a(parcel, Status.CREATOR);
                        mdd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) mdd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) mdd.a(parcel, GoogleSignInAccount.CREATOR);
                        mdd.d(parcel);
                        break;
                    case 8:
                        mdd.d(parcel);
                        U((ked) mdd.a(parcel, ked.CREATOR));
                        break;
                    case 9:
                        ced cedVar = (ced) mdd.a(parcel, ced.CREATOR);
                        mdd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
