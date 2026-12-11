package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class qed implements Parcelable.Creator {
    public final byte a;

    public qed(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qed.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new rsb[i];
            case 1:
                return new lm7[i];
            case 2:
                return new ped[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new cfd[i];
            case 5:
                return new mm7[i];
            case 6:
                return new ep[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new h6d[i];
            case 10:
                return new jgd[i];
            case 11:
                return new lgd[i];
            case 12:
                return new rgd[i];
            case 13:
                return new rl7[i];
            case 14:
                return new ygd[i];
            case 15:
                return new ahd[i];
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
                return new xsa[i];
            case 25:
                return new Transport[i];
            case 26:
                return new kz[i];
            case 27:
                return new ba[i];
            case 28:
                return new te1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
