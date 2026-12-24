package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class dof extends c4 {
    public static final Parcelable.Creator<dof> CREATOR = new fjf((byte) 13);
    public final PendingIntent a;

    public dof(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.s(parcel, r);
    }
}
