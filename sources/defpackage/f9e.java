package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f9e extends c4 {
    public static final Parcelable.Creator<f9e> CREATOR = new jee((byte) 2);
    public final xqf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final fa4[] h;
    public final boolean n;
    public final lse r;

    public f9e(xqf xqfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, fa4[] fa4VarArr) {
        this.a = xqfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = fa4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f9e) {
            f9e f9eVar = (f9e) obj;
            if (j6f.a(this.a, f9eVar.a) && Arrays.equals(this.b, f9eVar.b) && Arrays.equals(this.c, f9eVar.c) && Arrays.equals(this.d, f9eVar.d) && j6f.a(this.r, f9eVar.r) && j6f.a(null, null) && j6f.a(null, null) && Arrays.equals(this.e, f9eVar.e) && Arrays.deepEquals(this.f, f9eVar.f) && Arrays.equals(this.h, f9eVar.h) && this.n == f9eVar.n) {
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
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        o9f.c(parcel, 3, this.b);
        o9f.g(parcel, 4, this.c);
        o9f.m(parcel, 5, this.d);
        o9f.g(parcel, 6, this.e);
        o9f.d(parcel, 7, this.f);
        o9f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        o9f.o(parcel, 9, this.h, i);
        o9f.s(parcel, r);
    }

    public f9e(xqf xqfVar, lse lseVar) {
        this.a = xqfVar;
        this.r = lseVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
