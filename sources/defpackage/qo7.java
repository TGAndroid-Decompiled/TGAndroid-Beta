package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class qo7 extends c4 {
    public static final Parcelable.Creator<qo7> CREATOR = new fkd((byte) 1);
    public final PendingIntent a;

    public qo7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.s(parcel, r);
    }
}
