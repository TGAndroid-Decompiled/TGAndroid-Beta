package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class veg implements Parcelable.Creator {
    public final byte a;

    public veg(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.veg.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new fre[i];
            case 1:
                return new jk7[i];
            case 2:
                return new ueg[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new hfg[i];
            case 5:
                return new kk7[i];
            case 6:
                return new tp[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new p6g[i];
            case 10:
                return new pgg[i];
            case 11:
                return new rgg[i];
            case 12:
                return new xgg[i];
            case 13:
                return new pj7[i];
            case 14:
                return new ehg[i];
            case 15:
                return new ghg[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new bj0[i];
            case 18:
                return new cj0[i];
            case 19:
                return new xi0[i];
            case 20:
                return new yi0[i];
            case 21:
                return new zi0[i];
            case 22:
                return new aj0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new qna[i];
            case 25:
                return new Transport[i];
            case 26:
                return new xz[i];
            case 27:
                return new ca[i];
            case 28:
                return new le1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
