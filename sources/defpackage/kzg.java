package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kzg extends c4 {
    public static final Parcelable.Creator<kzg> CREATOR = new o4h((byte) 2);
    public final zgi a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final ua4[] h;
    public final boolean n;
    public final oih r;

    public kzg(zgi zgiVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, ua4[] ua4VarArr) {
        this.a = zgiVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = ua4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kzg) {
            kzg kzgVar = (kzg) obj;
            if (kxh.a(this.a, kzgVar.a) && Arrays.equals(this.b, kzgVar.b) && Arrays.equals(this.c, kzgVar.c) && Arrays.equals(this.d, kzgVar.d) && kxh.a(this.r, kzgVar.r) && kxh.a(null, null) && kxh.a(null, null) && Arrays.equals(this.e, kzgVar.e) && Arrays.deepEquals(this.f, kzgVar.f) && Arrays.equals(this.h, kzgVar.h) && this.n == kzgVar.n) {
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
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.c(parcel, 3, this.b);
        n0i.g(parcel, 4, this.c);
        n0i.m(parcel, 5, this.d);
        n0i.g(parcel, 6, this.e);
        n0i.d(parcel, 7, this.f);
        n0i.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        n0i.o(parcel, 9, this.h, i);
        n0i.s(parcel, r);
    }

    public kzg(zgi zgiVar, oih oihVar) {
        this.a = zgiVar;
        this.r = oihVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
