package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ibf extends c4 {
    public static final Parcelable.Creator<ibf> CREATOR = new t0f((byte) 26);
    public final String a;
    public final tvf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        zif[] zifVarArr = (zif[]) arrayList.toArray(new zif[arrayList.size()]);
    }

    public ibf(java.lang.String r8, defpackage.tvf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibf.<init>(java.lang.String, tvf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.k(parcel, 3, this.b, i);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        vcf.c(parcel, 5, this.d);
        vcf.s(parcel, r);
    }
}
