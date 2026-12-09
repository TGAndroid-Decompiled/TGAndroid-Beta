package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i7e extends c4 {
    public static final Parcelable.Creator<i7e> CREATOR = new mce((byte) 2);
    public final apf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final p94[] h;
    public final boolean n;
    public final oqe r;

    public i7e(apf apfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, p94[] p94VarArr) {
        this.a = apfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = p94VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i7e) {
            i7e i7eVar = (i7e) obj;
            if (m4f.a(this.a, i7eVar.a) && Arrays.equals(this.b, i7eVar.b) && Arrays.equals(this.c, i7eVar.c) && Arrays.equals(this.d, i7eVar.d) && m4f.a(this.r, i7eVar.r) && m4f.a(null, null) && m4f.a(null, null) && Arrays.equals(this.e, i7eVar.e) && Arrays.deepEquals(this.f, i7eVar.f) && Arrays.equals(this.h, i7eVar.h) && this.n == i7eVar.n) {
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
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.c(parcel, 3, this.b);
        r7f.g(parcel, 4, this.c);
        r7f.m(parcel, 5, this.d);
        r7f.g(parcel, 6, this.e);
        r7f.d(parcel, 7, this.f);
        r7f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        r7f.o(parcel, 9, this.h, i);
        r7f.s(parcel, r);
    }

    public i7e(apf apfVar, oqe oqeVar) {
        this.a = apfVar;
        this.r = oqeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
