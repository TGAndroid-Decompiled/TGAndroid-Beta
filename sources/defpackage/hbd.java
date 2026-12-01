package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class hbd implements Parcelable.Creator {
    public final byte a;

    public hbd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hbd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ipb[i];
            case 1:
                return new hk7[i];
            case 2:
                return new gbd[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new tbd[i];
            case 5:
                return new ik7[i];
            case 6:
                return new eo[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new z2d[i];
            case 10:
                return new add[i];
            case 11:
                return new cdd[i];
            case 12:
                return new idd[i];
            case 13:
                return new mj7[i];
            case 14:
                return new pdd[i];
            case 15:
                return new rdd[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new sh0[i];
            case 18:
                return new th0[i];
            case 19:
                return new oh0[i];
            case 20:
                return new ph0[i];
            case 21:
                return new qh0[i];
            case 22:
                return new rh0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new vpa[i];
            case 25:
                return new Transport[i];
            case 26:
                return new ny[i];
            case 27:
                return new y9[i];
            case 28:
                return new xd1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
