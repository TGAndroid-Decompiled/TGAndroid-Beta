package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mv2 extends c4 {
    public static final Parcelable.Creator<mv2> CREATOR = new t0f((byte) 24);
    public final wx9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public mv2(wx9 wx9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = wx9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        vcf.g(parcel, 4, this.d);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        vcf.g(parcel, 6, this.f);
        vcf.s(parcel, r);
    }
}
