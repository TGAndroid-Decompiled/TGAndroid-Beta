package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class o06 extends c4 {
    public static final Parcelable.Creator<o06> CREATOR = new fjf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.h(parcel, 2, this.a);
        vcf.l(parcel, 4, this.b);
        vcf.l(parcel, 5, this.c);
        vcf.h(parcel, 6, this.d);
        boolean z = this.e;
        vcf.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        vcf.l(parcel, 8, this.f);
        vcf.s(parcel, r);
    }
}
