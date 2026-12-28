package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class l3g implements Parcelable.Creator {
    public final byte a;

    public l3g(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l3g.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new hfe[i];
            case 1:
                return new kn7[i];
            case 2:
                return new k3g[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new x3g[i];
            case 5:
                return new ln7[i];
            case 6:
                return new rp[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new avf[i];
            case 10:
                return new e5g[i];
            case 11:
                return new g5g[i];
            case 12:
                return new m5g[i];
            case 13:
                return new qm7[i];
            case 14:
                return new v5g[i];
            case 15:
                return new x5g[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new hj0[i];
            case 18:
                return new ij0[i];
            case 19:
                return new dj0[i];
            case 20:
                return new ej0[i];
            case 21:
                return new fj0[i];
            case 22:
                return new gj0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new osa[i];
            case 25:
                return new Transport[i];
            case 26:
                return new b00[i];
            case 27:
                return new aa[i];
            case 28:
                return new ze1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
