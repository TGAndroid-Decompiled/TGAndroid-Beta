package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class td9 extends c4 {
    public static final Parcelable.Creator<td9> CREATOR = new evd((byte) 24);
    public final String a;
    public final String b;
    public final q0f c;
    public final v60 d;
    public final u60 e;
    public final w60 f;
    public final s60 h;
    public final String n;

    public td9(String str, String str2, byte[] bArr, v60 v60Var, u60 u60Var, w60 w60Var, s60 s60Var, String str3) {
        q0f o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = q0f.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((v60Var != null && u60Var == null && w60Var == null) || ((v60Var == null && u60Var != null && w60Var == null) || (v60Var == null && u60Var == null && w60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        mif.a("Must provide a response object.", z);
        if (w60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        mif.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = v60Var;
        this.e = u60Var;
        this.f = w60Var;
        this.h = s60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof td9) {
            td9 td9Var = (td9) obj;
            if (ghf.a(this.a, td9Var.a) && ghf.a(this.b, td9Var.b) && ghf.a(this.c, td9Var.c) && ghf.a(this.d, td9Var.d) && ghf.a(this.e, td9Var.e) && ghf.a(this.f, td9Var.f) && ghf.a(this.h, td9Var.h) && ghf.a(this.n, td9Var.n)) {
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
        q0f q0fVar = this.c;
        if (q0fVar == null) {
            p = null;
        } else {
            p = q0fVar.p();
        }
        String b = oee.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder j = cyb.j("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        ny6.v(j, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        ny6.v(j, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        j.append(valueOf4);
        j.append(", \n authenticatorAttachment='");
        j.append(this.n);
        j.append("'}");
        return j.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        o8f o8fVar = (o8f) z7f.b.a.a;
        o8f.a.b();
        throw null;
    }
}
