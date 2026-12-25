package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class uke extends c4 {
    public static final Parcelable.Creator<uke> CREATOR = new xpe((byte) 2);
    public final i2g a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final ne4[] h;
    public final boolean n;
    public final y3f r;

    public uke(i2g i2gVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, ne4[] ne4VarArr) {
        this.a = i2gVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = ne4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uke) {
            uke ukeVar = (uke) obj;
            if (lif.a(this.a, ukeVar.a) && Arrays.equals(this.b, ukeVar.b) && Arrays.equals(this.c, ukeVar.c) && Arrays.equals(this.d, ukeVar.d) && lif.a(this.r, ukeVar.r) && lif.a(null, null) && lif.a(null, null) && Arrays.equals(this.e, ukeVar.e) && Arrays.deepEquals(this.f, ukeVar.f) && Arrays.equals(this.h, ukeVar.h) && this.n == ukeVar.n) {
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
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.c(parcel, 3, this.b);
        nlf.g(parcel, 4, this.c);
        nlf.m(parcel, 5, this.d);
        nlf.g(parcel, 6, this.e);
        nlf.d(parcel, 7, this.f);
        nlf.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        nlf.o(parcel, 9, this.h, i);
        nlf.s(parcel, r);
    }

    public uke(i2g i2gVar, y3f y3fVar) {
        this.a = i2gVar;
        this.r = y3fVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
