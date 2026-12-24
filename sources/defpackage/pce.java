package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pce extends c4 {
    public static final Parcelable.Creator<pce> CREATOR = new uhe((byte) 2);
    public final huf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final ca4[] h;
    public final boolean n;
    public final vve r;

    public pce(huf hufVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, ca4[] ca4VarArr) {
        this.a = hufVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = ca4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pce) {
            pce pceVar = (pce) obj;
            if (o9f.a(this.a, pceVar.a) && Arrays.equals(this.b, pceVar.b) && Arrays.equals(this.c, pceVar.c) && Arrays.equals(this.d, pceVar.d) && o9f.a(this.r, pceVar.r) && o9f.a(null, null) && o9f.a(null, null) && Arrays.equals(this.e, pceVar.e) && Arrays.deepEquals(this.f, pceVar.f) && Arrays.equals(this.h, pceVar.h) && this.n == pceVar.n) {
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
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 2, this.a, i);
        ucf.c(parcel, 3, this.b);
        ucf.g(parcel, 4, this.c);
        ucf.m(parcel, 5, this.d);
        ucf.g(parcel, 6, this.e);
        ucf.d(parcel, 7, this.f);
        ucf.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        ucf.o(parcel, 9, this.h, i);
        ucf.s(parcel, r);
    }

    public pce(huf hufVar, vve vveVar) {
        this.a = hufVar;
        this.r = vveVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
