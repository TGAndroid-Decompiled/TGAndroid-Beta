package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class aie extends c4 {
    public static final Parcelable.Creator<aie> CREATOR = new uhe((byte) 12);
    public final ste a;
    public final ste b;

    public aie(ste steVar, ste steVar2) {
        this.a = steVar;
        this.b = steVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aie) {
            aie aieVar = (aie) obj;
            if (p9f.a(this.a, aieVar.a) && p9f.a(this.b, aieVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = vcf.r(parcel, 20293);
        byte[] bArr = null;
        ste steVar = this.a;
        if (steVar == null) {
            p = null;
        } else {
            p = steVar.p();
        }
        vcf.c(parcel, 1, p);
        ste steVar2 = this.b;
        if (steVar2 != null) {
            bArr = steVar2.p();
        }
        vcf.c(parcel, 2, bArr);
        vcf.s(parcel, r);
    }
}
