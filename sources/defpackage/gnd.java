package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class gnd extends hid implements IInterface {
    public final byte b;
    public final jnd c;

    public gnd(jnd jndVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = jndVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        jnd jndVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) and.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) and.a(parcel, Status.CREATOR);
                and.b(parcel);
                hed.b();
                return false;
            case 102:
                Status status2 = (Status) and.a(parcel, Status.CREATOR);
                and.b(parcel);
                switch (b) {
                    case 0:
                        jndVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) and.a(parcel, Status.CREATOR);
                and.b(parcel);
                switch (b) {
                    case 1:
                        jndVar.a(status3);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
