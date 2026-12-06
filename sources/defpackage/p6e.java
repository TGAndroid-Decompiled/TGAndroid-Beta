package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class p6e extends c4 {
    public static final Parcelable.Creator<p6e> CREATOR = new tbe((byte) 2);
    public final hof a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final l94[] h;
    public final boolean n;
    public final vpe r;

    public p6e(hof hofVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, l94[] l94VarArr) {
        this.a = hofVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = l94VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p6e) {
            p6e p6eVar = (p6e) obj;
            if (o3f.a(this.a, p6eVar.a) && Arrays.equals(this.b, p6eVar.b) && Arrays.equals(this.c, p6eVar.c) && Arrays.equals(this.d, p6eVar.d) && o3f.a(this.r, p6eVar.r) && o3f.a(null, null) && o3f.a(null, null) && Arrays.equals(this.e, p6eVar.e) && Arrays.deepEquals(this.f, p6eVar.f) && Arrays.equals(this.h, p6eVar.h) && this.n == p6eVar.n) {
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
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.c(parcel, 3, this.b);
        u6f.g(parcel, 4, this.c);
        u6f.m(parcel, 5, this.d);
        u6f.g(parcel, 6, this.e);
        u6f.d(parcel, 7, this.f);
        u6f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        u6f.o(parcel, 9, this.h, i);
        u6f.s(parcel, r);
    }

    public p6e(hof hofVar, vpe vpeVar) {
        this.a = hofVar;
        this.r = vpeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
