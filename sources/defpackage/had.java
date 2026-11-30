package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class had implements Parcelable.Creator {
    public final byte a;

    public had(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.had.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new fob[i];
            case 1:
                return new hj7[i];
            case 2:
                return new gad[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new tad[i];
            case 5:
                return new ij7[i];
            case 6:
                return new fo[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new z1d[i];
            case 10:
                return new acd[i];
            case 11:
                return new ccd[i];
            case 12:
                return new icd[i];
            case 13:
                return new mi7[i];
            case 14:
                return new pcd[i];
            case 15:
                return new rcd[i];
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
                return new roa[i];
            case 25:
                return new Transport[i];
            case 26:
                return new ay[i];
            case 27:
                return new z9[i];
            case 28:
                return new ld1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
