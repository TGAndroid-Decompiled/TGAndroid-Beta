package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d9e extends c4 {
    public static final Parcelable.Creator<d9e> CREATOR = new hee((byte) 2);
    public final vqf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final ea4[] h;
    public final boolean n;
    public final jse r;

    public d9e(vqf vqfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, ea4[] ea4VarArr) {
        this.a = vqfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = ea4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d9e) {
            d9e d9eVar = (d9e) obj;
            if (h6f.a(this.a, d9eVar.a) && Arrays.equals(this.b, d9eVar.b) && Arrays.equals(this.c, d9eVar.c) && Arrays.equals(this.d, d9eVar.d) && h6f.a(this.r, d9eVar.r) && h6f.a(null, null) && h6f.a(null, null) && Arrays.equals(this.e, d9eVar.e) && Arrays.deepEquals(this.f, d9eVar.f) && Arrays.equals(this.h, d9eVar.h) && this.n == d9eVar.n) {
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
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 2, this.a, i);
        m9f.c(parcel, 3, this.b);
        m9f.g(parcel, 4, this.c);
        m9f.m(parcel, 5, this.d);
        m9f.g(parcel, 6, this.e);
        m9f.d(parcel, 7, this.f);
        m9f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        m9f.o(parcel, 9, this.h, i);
        m9f.s(parcel, r);
    }

    public d9e(vqf vqfVar, jse jseVar) {
        this.a = vqfVar;
        this.r = jseVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
