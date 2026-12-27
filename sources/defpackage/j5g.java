package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j5g extends c4 {
    public static final Parcelable.Creator<j5g> CREATOR = new mag((byte) 2);
    public final xmh a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final ie4[] h;
    public final boolean n;
    public final nog r;

    public j5g(xmh xmhVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, ie4[] ie4VarArr) {
        this.a = xmhVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = ie4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j5g) {
            j5g j5gVar = (j5g) obj;
            if (a3h.a(this.a, j5gVar.a) && Arrays.equals(this.b, j5gVar.b) && Arrays.equals(this.c, j5gVar.c) && Arrays.equals(this.d, j5gVar.d) && a3h.a(this.r, j5gVar.r) && a3h.a(null, null) && a3h.a(null, null) && Arrays.equals(this.e, j5gVar.e) && Arrays.deepEquals(this.f, j5gVar.f) && Arrays.equals(this.h, j5gVar.h) && this.n == j5gVar.n) {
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
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.c(parcel, 3, this.b);
        g6h.g(parcel, 4, this.c);
        g6h.m(parcel, 5, this.d);
        g6h.g(parcel, 6, this.e);
        g6h.d(parcel, 7, this.f);
        g6h.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        g6h.o(parcel, 9, this.h, i);
        g6h.s(parcel, r);
    }

    public j5g(xmh xmhVar, nog nogVar) {
        this.a = xmhVar;
        this.r = nogVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
