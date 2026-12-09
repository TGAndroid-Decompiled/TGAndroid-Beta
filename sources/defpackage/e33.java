package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class e33 extends c4 {
    public static final Parcelable.Creator<e33> CREATOR = new p41((byte) 10);
    public final PendingIntent a;
    public final k33 b;

    public e33(PendingIntent pendingIntent, k33 k33Var) {
        this.a = pendingIntent;
        this.b = k33Var;
        if (pendingIntent == null && k33Var == null) {
            jh6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.k(parcel, 2, this.b, i);
        r7f.s(parcel, r);
    }
}
