package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class h9e extends c4 {
    public static final Parcelable.Creator<h9e> CREATOR = new lee((byte) 2);
    public final zqf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final fa4[] h;
    public final boolean n;
    public final nse r;

    public h9e(zqf zqfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, fa4[] fa4VarArr) {
        this.a = zqfVar;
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
        if (obj instanceof h9e) {
            h9e h9eVar = (h9e) obj;
            if (l6f.a(this.a, h9eVar.a) && Arrays.equals(this.b, h9eVar.b) && Arrays.equals(this.c, h9eVar.c) && Arrays.equals(this.d, h9eVar.d) && l6f.a(this.r, h9eVar.r) && l6f.a(null, null) && l6f.a(null, null) && Arrays.equals(this.e, h9eVar.e) && Arrays.deepEquals(this.f, h9eVar.f) && Arrays.equals(this.h, h9eVar.h) && this.n == h9eVar.n) {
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
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.c(parcel, 3, this.b);
        q9f.g(parcel, 4, this.c);
        q9f.m(parcel, 5, this.d);
        q9f.g(parcel, 6, this.e);
        q9f.d(parcel, 7, this.f);
        q9f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        q9f.o(parcel, 9, this.h, i);
        q9f.s(parcel, r);
    }

    public h9e(zqf zqfVar, nse nseVar) {
        this.a = zqfVar;
        this.r = nseVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
