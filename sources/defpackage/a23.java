package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class a23 extends c4 {
    public static final Parcelable.Creator<a23> CREATOR = new s31((byte) 10);
    public final PendingIntent a;
    public final g23 b;

    public a23(PendingIntent pendingIntent, g23 g23Var) {
        this.a = pendingIntent;
        this.b = g23Var;
        if (pendingIntent == null && g23Var == null) {
            ue6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 1, this.a, i);
        x3f.k(parcel, 2, this.b, i);
        x3f.s(parcel, r);
    }
}
