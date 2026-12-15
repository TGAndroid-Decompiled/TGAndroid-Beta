package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nmd extends c4 {
    public static final Parcelable.Creator<nmd> CREATOR = new dkd((byte) 19);
    public final wpe a;
    public final wpe b;
    public final wpe c;
    public final int d;

    public nmd(wpe wpeVar, wpe wpeVar2, wpe wpeVar3, int i) {
        this.a = wpeVar;
        this.b = wpeVar2;
        this.c = wpeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nmd) {
            nmd nmdVar = (nmd) obj;
            if (x5f.a(this.a, nmdVar.a) && x5f.a(this.b, nmdVar.b) && x5f.a(this.c, nmdVar.c) && this.d == nmdVar.d) {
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
        wpe wpeVar = this.a;
        if (wpeVar == null) {
            p = null;
        } else {
            p = wpeVar.p();
        }
        String b = i3e.b(p);
        wpe wpeVar2 = this.b;
        if (wpeVar2 == null) {
            p2 = null;
        } else {
            p2 = wpeVar2.p();
        }
        String b2 = i3e.b(p2);
        wpe wpeVar3 = this.c;
        if (wpeVar3 != null) {
            bArr = wpeVar3.p();
        }
        String b3 = i3e.b(bArr);
        StringBuilder l = c4c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ms9.k(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = c9f.r(parcel, 20293);
        byte[] bArr = null;
        wpe wpeVar = this.a;
        if (wpeVar == null) {
            p = null;
        } else {
            p = wpeVar.p();
        }
        c9f.c(parcel, 1, p);
        wpe wpeVar2 = this.b;
        if (wpeVar2 == null) {
            p2 = null;
        } else {
            p2 = wpeVar2.p();
        }
        c9f.c(parcel, 2, p2);
        wpe wpeVar3 = this.c;
        if (wpeVar3 != null) {
            bArr = wpeVar3.p();
        }
        c9f.c(parcel, 3, bArr);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9f.s(parcel, r);
    }
}
