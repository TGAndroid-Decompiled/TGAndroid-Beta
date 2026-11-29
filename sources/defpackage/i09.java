package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i09 extends c4 {
    public static final Parcelable.Creator<i09> CREATOR = new vcd((byte) 24);
    public final String a;
    public final String b;
    public final qie c;
    public final b60 d;
    public final a60 e;
    public final c60 f;
    public final y50 h;
    public final String n;

    public i09(String str, String str2, byte[] bArr, b60 b60Var, a60 a60Var, c60 c60Var, y50 y50Var, String str3) {
        qie o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = qie.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((b60Var != null && a60Var == null && c60Var == null) || ((b60Var == null && a60Var != null && c60Var == null) || (b60Var == null && a60Var == null && c60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        hze.a("Must provide a response object.", z);
        if (c60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        hze.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = b60Var;
        this.e = a60Var;
        this.f = c60Var;
        this.h = y50Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i09) {
            i09 i09Var = (i09) obj;
            if (fye.a(this.a, i09Var.a) && fye.a(this.b, i09Var.b) && fye.a(this.c, i09Var.c) && fye.a(this.d, i09Var.d) && fye.a(this.e, i09Var.e) && fye.a(this.f, i09Var.f) && fye.a(this.h, i09Var.h) && fye.a(this.n, i09Var.n)) {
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
        qie qieVar = this.c;
        if (qieVar == null) {
            p = null;
        } else {
            p = qieVar.p();
        }
        String b = awd.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = yqb.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        ow6.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        ow6.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        nqe nqeVar = (nqe) ype.b.a.a;
        nqe.a.a();
        throw null;
    }
}
