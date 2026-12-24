package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class isf extends c4 {
    public static final Parcelable.Creator<isf> CREATOR = new fjf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.m(parcel, 1, this.a);
        vcf.g(parcel, 2, this.b);
        vcf.k(parcel, 3, this.c, i);
        vcf.c(parcel, 4, this.d);
        vcf.s(parcel, r);
    }
}
