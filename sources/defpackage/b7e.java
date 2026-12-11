package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b7e extends c4 {
    public static final Parcelable.Creator<b7e> CREATOR = new fce((byte) 2);
    public final sof a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final o94[] h;
    public final boolean n;
    public final gqe r;

    public b7e(sof sofVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, o94[] o94VarArr) {
        this.a = sofVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = o94VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b7e) {
            b7e b7eVar = (b7e) obj;
            if (d4f.a(this.a, b7eVar.a) && Arrays.equals(this.b, b7eVar.b) && Arrays.equals(this.c, b7eVar.c) && Arrays.equals(this.d, b7eVar.d) && d4f.a(this.r, b7eVar.r) && d4f.a(null, null) && d4f.a(null, null) && Arrays.equals(this.e, b7eVar.e) && Arrays.deepEquals(this.f, b7eVar.f) && Arrays.equals(this.h, b7eVar.h) && this.n == b7eVar.n) {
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
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.c(parcel, 3, this.b);
        i7f.g(parcel, 4, this.c);
        i7f.m(parcel, 5, this.d);
        i7f.g(parcel, 6, this.e);
        i7f.d(parcel, 7, this.f);
        i7f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        i7f.o(parcel, 9, this.h, i);
        i7f.s(parcel, r);
    }

    public b7e(sof sofVar, gqe gqeVar) {
        this.a = sofVar;
        this.r = gqeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
