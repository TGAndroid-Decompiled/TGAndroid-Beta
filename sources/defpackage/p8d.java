package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class p8d implements Parcelable.Creator {
    public final byte a;

    public p8d(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p8d.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xmb[i];
            case 1:
                return new ei7[i];
            case 2:
                return new o8d[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new b9d[i];
            case 5:
                return new fi7[i];
            case 6:
                return new eo[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new h0d[i];
            case 10:
                return new iad[i];
            case 11:
                return new kad[i];
            case 12:
                return new qad[i];
            case 13:
                return new jh7[i];
            case 14:
                return new xad[i];
            case 15:
                return new zad[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new ih0[i];
            case 18:
                return new jh0[i];
            case 19:
                return new eh0[i];
            case 20:
                return new fh0[i];
            case 21:
                return new gh0[i];
            case 22:
                return new hh0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new kna[i];
            case 25:
                return new Transport[i];
            case 26:
                return new ay[i];
            case 27:
                return new y9[i];
            case 28:
                return new ld1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
