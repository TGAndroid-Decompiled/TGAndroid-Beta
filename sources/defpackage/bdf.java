package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class bdf implements Parcelable.Creator {
    public final byte a;

    public bdf(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bdf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new vnd[i];
            case 1:
                return new nu7[i];
            case 2:
                return new adf[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new ndf[i];
            case 5:
                return new ou7[i];
            case 6:
                return new eq[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new s4f[i];
            case 10:
                return new uef[i];
            case 11:
                return new wef[i];
            case 12:
                return new cff[i];
            case 13:
                return new tt7[i];
            case 14:
                return new lff[i];
            case 15:
                return new nff[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new ak0[i];
            case 18:
                return new bk0[i];
            case 19:
                return new wj0[i];
            case 20:
                return new xj0[i];
            case 21:
                return new yj0[i];
            case 22:
                return new zj0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new m3b[i];
            case 25:
                return new Transport[i];
            case 26:
                return new q00[i];
            case 27:
                return new ca[i];
            case 28:
                return new ig1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
