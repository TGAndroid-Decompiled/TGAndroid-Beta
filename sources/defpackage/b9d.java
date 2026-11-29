package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class b9d implements Parcelable.Creator {
    public final byte a;

    public b9d(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9d.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jnb[i];
            case 1:
                return new aj7[i];
            case 2:
                return new a9d[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new n9d[i];
            case 5:
                return new bj7[i];
            case 6:
                return new fp[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new s0d[i];
            case 10:
                return new uad[i];
            case 11:
                return new wad[i];
            case 12:
                return new cbd[i];
            case 13:
                return new fi7[i];
            case 14:
                return new jbd[i];
            case 15:
                return new lbd[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new ii0[i];
            case 18:
                return new ji0[i];
            case 19:
                return new ei0[i];
            case 20:
                return new fi0[i];
            case 21:
                return new gi0[i];
            case 22:
                return new hi0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new tna[i];
            case 25:
                return new Transport[i];
            case 26:
                return new bz[i];
            case 27:
                return new z9[i];
            case 28:
                return new ke1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
