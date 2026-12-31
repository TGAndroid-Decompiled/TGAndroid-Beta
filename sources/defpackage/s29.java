package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s29 extends e4 {
    public static final Parcelable.Creator<s29> CREATOR = new pig((byte) 24);
    public final String a;
    public final String b;
    public final znh c;
    public final y60 d;
    public final x60 e;
    public final z60 f;
    public final v60 h;
    public final String n;

    public s29(String str, String str2, byte[] bArr, y60 y60Var, x60 x60Var, z60 z60Var, v60 v60Var, String str3) {
        znh o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = znh.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((y60Var != null && x60Var == null && z60Var == null) || ((y60Var == null && x60Var != null && z60Var == null) || (y60Var == null && x60Var == null && z60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        z6i.a("Must provide a response object.", z);
        if (z60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        z6i.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = y60Var;
        this.e = x60Var;
        this.f = z60Var;
        this.h = v60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s29) {
            s29 s29Var = (s29) obj;
            if (t5i.a(this.a, s29Var.a) && t5i.a(this.b, s29Var.b) && t5i.a(this.c, s29Var.c) && t5i.a(this.d, s29Var.d) && t5i.a(this.e, s29Var.e) && t5i.a(this.f, s29Var.f) && t5i.a(this.h, s29Var.h) && t5i.a(this.n, s29Var.n)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        byte[] p;
        znh znhVar = this.c;
        if (znhVar == null) {
            p = null;
        } else {
            p = znhVar.p();
        }
        String b = u2h.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder o = loa.o("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        dd8.r(o, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        dd8.r(o, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        o.append(valueOf4);
        o.append(", \n authenticatorAttachment='");
        o.append(this.n);
        o.append("'}");
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        wvh wvhVar = (wvh) hvh.b.a.a;
        wvh.a.b();
        throw null;
    }
}
