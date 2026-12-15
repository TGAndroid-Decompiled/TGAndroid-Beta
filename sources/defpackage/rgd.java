package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class rgd implements Parcelable.Creator {
    public final byte a;

    public rgd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mub[i];
            case 1:
                return new ln7[i];
            case 2:
                return new qgd[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new dhd[i];
            case 5:
                return new mn7[i];
            case 6:
                return new fp[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new l8d[i];
            case 10:
                return new kid[i];
            case 11:
                return new mid[i];
            case 12:
                return new sid[i];
            case 13:
                return new rm7[i];
            case 14:
                return new bjd[i];
            case 15:
                return new djd[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new ri0[i];
            case 18:
                return new si0[i];
            case 19:
                return new ni0[i];
            case 20:
                return new oi0[i];
            case 21:
                return new pi0[i];
            case 22:
                return new qi0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new jua[i];
            case 25:
                return new Transport[i];
            case 26:
                return new lz[i];
            case 27:
                return new ca[i];
            case 28:
                return new xe1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
