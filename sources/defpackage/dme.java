package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dme extends c4 {
    public static final Parcelable.Creator<dme> CREATOR = new gre((byte) 2);
    public final r3g a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final pe4[] h;
    public final boolean n;
    public final h5f r;

    public dme(r3g r3gVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, pe4[] pe4VarArr) {
        this.a = r3gVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = pe4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dme) {
            dme dmeVar = (dme) obj;
            if (tjf.a(this.a, dmeVar.a) && Arrays.equals(this.b, dmeVar.b) && Arrays.equals(this.c, dmeVar.c) && Arrays.equals(this.d, dmeVar.d) && tjf.a(this.r, dmeVar.r) && tjf.a(null, null) && tjf.a(null, null) && Arrays.equals(this.e, dmeVar.e) && Arrays.deepEquals(this.f, dmeVar.f) && Arrays.equals(this.h, dmeVar.h) && this.n == dmeVar.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.r, null, null, this.e, this.f, this.h, Boolean.valueOf(this.n)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.a);
        sb.append(", LogEventBytes: ");
        byte[] bArr = this.b;
        if (bArr == null) {
            str = null;
        } else {
            str = new String(bArr);
        }
        sb.append(str);
        sb.append(", TestCodes: ");
        sb.append(Arrays.toString(this.c));
        sb.append(", MendelPackages: ");
        sb.append(Arrays.toString(this.d));
        sb.append(", LogEvent: ");
        sb.append(this.r);
        sb.append(", ExtensionProducer: null, VeProducer: null, ExperimentIDs: ");
        sb.append(Arrays.toString(this.e));
        sb.append(", ExperimentTokens: ");
        sb.append(Arrays.toString(this.f));
        sb.append(", ExperimentTokensParcelables: ");
        sb.append(Arrays.toString(this.h));
        sb.append(", AddPhenotypeExperimentTokens: ");
        sb.append(this.n);
        sb.append("]");
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.c(parcel, 3, this.b);
        umf.g(parcel, 4, this.c);
        umf.m(parcel, 5, this.d);
        umf.g(parcel, 6, this.e);
        umf.d(parcel, 7, this.f);
        umf.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        umf.o(parcel, 9, this.h, i);
        umf.s(parcel, r);
    }

    public dme(r3g r3gVar, h5f h5fVar) {
        this.a = r3gVar;
        this.r = h5fVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
