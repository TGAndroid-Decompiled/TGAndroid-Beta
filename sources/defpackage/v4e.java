package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v4e extends c4 {
    public static final Parcelable.Creator<v4e> CREATOR = new z9e((byte) 2);
    public final nmf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final h94[] h;
    public final boolean n;
    public final boe r;

    public v4e(nmf nmfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, h94[] h94VarArr) {
        this.a = nmfVar;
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
        if (obj instanceof v4e) {
            v4e v4eVar = (v4e) obj;
            if (q1f.a(this.a, v4eVar.a) && Arrays.equals(this.b, v4eVar.b) && Arrays.equals(this.c, v4eVar.c) && Arrays.equals(this.d, v4eVar.d) && q1f.a(this.r, v4eVar.r) && q1f.a(null, null) && q1f.a(null, null) && Arrays.equals(this.e, v4eVar.e) && Arrays.deepEquals(this.f, v4eVar.f) && Arrays.equals(this.h, v4eVar.h) && this.n == v4eVar.n) {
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
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.c(parcel, 3, this.b);
        w4f.g(parcel, 4, this.c);
        w4f.m(parcel, 5, this.d);
        w4f.g(parcel, 6, this.e);
        w4f.d(parcel, 7, this.f);
        w4f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        w4f.o(parcel, 9, this.h, i);
        w4f.s(parcel, r);
    }

    public v4e(nmf nmfVar, boe boeVar) {
        this.a = nmfVar;
        this.r = boeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
