package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lgd extends c4 {
    public static final Parcelable.Creator<lgd> CREATOR = new bed((byte) 19);
    public final wje a;
    public final wje b;
    public final wje c;
    public final int d;

    public lgd(wje wjeVar, wje wjeVar2, wje wjeVar3, int i) {
        this.a = wjeVar;
        this.b = wjeVar2;
        this.c = wjeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lgd) {
            lgd lgdVar = (lgd) obj;
            if (nze.a(this.a, lgdVar.a) && nze.a(this.b, lgdVar.b) && nze.a(this.c, lgdVar.c) && this.d == lgdVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        byte[] p;
        byte[] p2;
        byte[] bArr = null;
        wje wjeVar = this.a;
        if (wjeVar == null) {
            p = null;
        } else {
            p = wjeVar.p();
        }
        String b = hxd.b(p);
        wje wjeVar2 = this.b;
        if (wjeVar2 == null) {
            p2 = null;
        } else {
            p2 = wjeVar2.p();
        }
        String b2 = hxd.b(p2);
        wje wjeVar3 = this.c;
        if (wjeVar3 != null) {
            bArr = wjeVar3.p();
        }
        String b3 = hxd.b(bArr);
        StringBuilder m = irb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return jl9.k(m, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = u2f.r(parcel, 20293);
        byte[] bArr = null;
        wje wjeVar = this.a;
        if (wjeVar == null) {
            p = null;
        } else {
            p = wjeVar.p();
        }
        u2f.c(parcel, 1, p);
        wje wjeVar2 = this.b;
        if (wjeVar2 == null) {
            p2 = null;
        } else {
            p2 = wjeVar2.p();
        }
        u2f.c(parcel, 2, p2);
        wje wjeVar3 = this.c;
        if (wjeVar3 != null) {
            bArr = wjeVar3.p();
        }
        u2f.c(parcel, 3, bArr);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u2f.s(parcel, r);
    }
}
