package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a09 extends c4 {
    public static final Parcelable.Creator<a09> CREATOR = new jcd((byte) 24);
    public final String a;
    public final String b;
    public final die c;
    public final b50 d;
    public final a50 e;
    public final c50 f;
    public final y40 h;
    public final String n;

    public a09(String str, String str2, byte[] bArr, b50 b50Var, a50 a50Var, c50 c50Var, y40 y40Var, String str3) {
        die o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = die.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((b50Var != null && a50Var == null && c50Var == null) || ((b50Var == null && a50Var != null && c50Var == null) || (b50Var == null && a50Var == null && c50Var != null))) {
            z = true;
        } else {
            z = false;
        }
        vye.a("Must provide a response object.", z);
        if (c50Var != null || (str != null && o != null)) {
            z2 = true;
        }
        vye.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = b50Var;
        this.e = a50Var;
        this.f = c50Var;
        this.h = y40Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a09) {
            a09 a09Var = (a09) obj;
            if (txe.a(this.a, a09Var.a) && txe.a(this.b, a09Var.b) && txe.a(this.c, a09Var.c) && txe.a(this.d, a09Var.d) && txe.a(this.e, a09Var.e) && txe.a(this.f, a09Var.f) && txe.a(this.h, a09Var.h) && txe.a(this.n, a09Var.n)) {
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
        die dieVar = this.c;
        if (dieVar == null) {
            p = null;
        } else {
            p = dieVar.p();
        }
        String b = ivd.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = mqb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        uv6.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        uv6.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        bqe bqeVar = (bqe) mpe.b.a.a;
        bqe.a.a();
        throw null;
    }
}
