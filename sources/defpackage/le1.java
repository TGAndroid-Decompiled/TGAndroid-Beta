package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class le1 extends c4 {
    public static final Parcelable.Creator<le1> CREATOR = new u8e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.l(parcel, 2, this.b);
        vcf.l(parcel, 3, this.c);
        int i2 = this.d;
        vcf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        vcf.k(parcel, 5, this.e, i);
        vcf.s(parcel, r);
    }
}
