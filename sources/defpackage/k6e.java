package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k6e extends c4 {
    public static final Parcelable.Creator<k6e> CREATOR = new obe((byte) 2);
    public final bof a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final h94[] h;
    public final boolean n;
    public final qpe r;

    public k6e(bof bofVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, h94[] h94VarArr) {
        this.a = bofVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = h94VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k6e) {
            k6e k6eVar = (k6e) obj;
            if (k3f.a(this.a, k6eVar.a) && Arrays.equals(this.b, k6eVar.b) && Arrays.equals(this.c, k6eVar.c) && Arrays.equals(this.d, k6eVar.d) && k3f.a(this.r, k6eVar.r) && k3f.a(null, null) && k3f.a(null, null) && Arrays.equals(this.e, k6eVar.e) && Arrays.deepEquals(this.f, k6eVar.f) && Arrays.equals(this.h, k6eVar.h) && this.n == k6eVar.n) {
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
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.c(parcel, 3, this.b);
        q6f.g(parcel, 4, this.c);
        q6f.m(parcel, 5, this.d);
        q6f.g(parcel, 6, this.e);
        q6f.d(parcel, 7, this.f);
        q6f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        q6f.o(parcel, 9, this.h, i);
        q6f.s(parcel, r);
    }

    public k6e(bof bofVar, qpe qpeVar) {
        this.a = bofVar;
        this.r = qpeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
