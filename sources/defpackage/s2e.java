package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s2e extends c4 {
    public static final Parcelable.Creator<s2e> CREATOR = new w7e((byte) 2);
    public final kkf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final r74[] h;
    public final boolean n;
    public final zle r;

    public s2e(kkf kkfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, r74[] r74VarArr) {
        this.a = kkfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = r74VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s2e) {
            s2e s2eVar = (s2e) obj;
            if (nze.a(this.a, s2eVar.a) && Arrays.equals(this.b, s2eVar.b) && Arrays.equals(this.c, s2eVar.c) && Arrays.equals(this.d, s2eVar.d) && nze.a(this.r, s2eVar.r) && nze.a(null, null) && nze.a(null, null) && Arrays.equals(this.e, s2eVar.e) && Arrays.deepEquals(this.f, s2eVar.f) && Arrays.equals(this.h, s2eVar.h) && this.n == s2eVar.n) {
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
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.c(parcel, 3, this.b);
        u2f.g(parcel, 4, this.c);
        u2f.m(parcel, 5, this.d);
        u2f.g(parcel, 6, this.e);
        u2f.d(parcel, 7, this.f);
        u2f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        u2f.o(parcel, 9, this.h, i);
        u2f.s(parcel, r);
    }

    public s2e(kkf kkfVar, zle zleVar) {
        this.a = kkfVar;
        this.r = zleVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
