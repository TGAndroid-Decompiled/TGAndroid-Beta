package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class msd implements Parcelable.Creator {
    public final byte a;

    public msd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new k3c[i];
            case 1:
                return new du7[i];
            case 2:
                return new lsd[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new ysd[i];
            case 5:
                return new eu7[i];
            case 6:
                return new gq[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new ckd[i];
            case 10:
                return new fud[i];
            case 11:
                return new hud[i];
            case 12:
                return new nud[i];
            case 13:
                return new jt7[i];
            case 14:
                return new wud[i];
            case 15:
                return new yud[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new dk0[i];
            case 18:
                return new ek0[i];
            case 19:
                return new zj0[i];
            case 20:
                return new ak0[i];
            case 21:
                return new bk0[i];
            case 22:
                return new ck0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new u2b[i];
            case 25:
                return new Transport[i];
            case 26:
                return new s00[i];
            case 27:
                return new ca[i];
            case 28:
                return new mg1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
