package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class f7g implements Parcelable.Creator {
    public final byte a;

    public f7g(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7g.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new die[i];
            case 1:
                return new po7[i];
            case 2:
                return new e7g[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new r7g[i];
            case 5:
                return new qo7[i];
            case 6:
                return new rp[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new xyf[i];
            case 10:
                return new y8g[i];
            case 11:
                return new a9g[i];
            case 12:
                return new g9g[i];
            case 13:
                return new vn7[i];
            case 14:
                return new p9g[i];
            case 15:
                return new r9g[i];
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
                return new hua[i];
            case 25:
                return new Transport[i];
            case 26:
                return new b00[i];
            case 27:
                return new aa[i];
            case 28:
                return new af1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
