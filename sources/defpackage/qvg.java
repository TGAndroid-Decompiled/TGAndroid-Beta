package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qvg extends c4 {
    public static final Parcelable.Creator<qvg> CREATOR = new u0h((byte) 2);
    public final fdi a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final ta4[] h;
    public final boolean n;
    public final ueh r;

    public qvg(fdi fdiVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, ta4[] ta4VarArr) {
        this.a = fdiVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = ta4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qvg) {
            qvg qvgVar = (qvg) obj;
            if (tth.a(this.a, qvgVar.a) && Arrays.equals(this.b, qvgVar.b) && Arrays.equals(this.c, qvgVar.c) && Arrays.equals(this.d, qvgVar.d) && tth.a(this.r, qvgVar.r) && tth.a(null, null) && tth.a(null, null) && Arrays.equals(this.e, qvgVar.e) && Arrays.deepEquals(this.f, qvgVar.f) && Arrays.equals(this.h, qvgVar.h) && this.n == qvgVar.n) {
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
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.c(parcel, 3, this.b);
        wwh.g(parcel, 4, this.c);
        wwh.m(parcel, 5, this.d);
        wwh.g(parcel, 6, this.e);
        wwh.d(parcel, 7, this.f);
        wwh.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        wwh.o(parcel, 9, this.h, i);
        wwh.s(parcel, r);
    }

    public qvg(fdi fdiVar, ueh uehVar) {
        this.a = fdiVar;
        this.r = uehVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
