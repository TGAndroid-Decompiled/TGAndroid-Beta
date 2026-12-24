package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lf9 extends c4 {
    public static final Parcelable.Creator<lf9> CREATOR = new sxd((byte) 24);
    public final String a;
    public final String b;
    public final e3f c;
    public final v70 d;
    public final u70 e;
    public final w70 f;
    public final s70 h;
    public final String n;

    public lf9(String str, String str2, byte[] bArr, v70 v70Var, u70 u70Var, w70 w70Var, s70 s70Var, String str3) {
        e3f o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = e3f.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((v70Var != null && u70Var == null && w70Var == null) || ((v70Var == null && u70Var != null && w70Var == null) || (v70Var == null && u70Var == null && w70Var != null))) {
            z = true;
        } else {
            z = false;
        }
        zkf.a("Must provide a response object.", z);
        if (w70Var != null || (str != null && o != null)) {
            z2 = true;
        }
        zkf.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = v70Var;
        this.e = u70Var;
        this.f = w70Var;
        this.h = s70Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lf9) {
            lf9 lf9Var = (lf9) obj;
            if (tjf.a(this.a, lf9Var.a) && tjf.a(this.b, lf9Var.b) && tjf.a(this.c, lf9Var.c) && tjf.a(this.d, lf9Var.d) && tjf.a(this.e, lf9Var.e) && tjf.a(this.f, lf9Var.f) && tjf.a(this.h, lf9Var.h) && tjf.a(this.n, lf9Var.n)) {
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
        e3f e3fVar = this.c;
        if (e3fVar == null) {
            p = null;
        } else {
            p = e3fVar.p();
        }
        String b = ehe.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = xyb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        yz6.v(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        yz6.v(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        bbf bbfVar = (bbf) maf.b.a.a;
        bbf.a.a();
        throw null;
    }
}
