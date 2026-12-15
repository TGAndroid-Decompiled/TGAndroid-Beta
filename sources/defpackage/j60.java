package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class j60 extends m60 {
    public static final Parcelable.Creator<j60> CREATOR = new lxe((byte) 12);
    public final kqe a;
    public final kqe b;
    public final kqe c;
    public final kqe d;
    public final kqe e;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        kqe o;
        n7f.h(bArr);
        kqe o2 = kqe.o(bArr.length, bArr);
        n7f.h(bArr2);
        kqe o3 = kqe.o(bArr2.length, bArr2);
        n7f.h(bArr3);
        kqe o4 = kqe.o(bArr3.length, bArr3);
        n7f.h(bArr4);
        kqe o5 = kqe.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = kqe.o(bArr5.length, bArr5);
        }
        this.a = o2;
        this.b = o3;
        this.c = o4;
        this.d = o5;
        this.e = o;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", w3e.b(this.b.p()));
            jSONObject.put("authenticatorData", w3e.b(this.c.p()));
            jSONObject.put("signature", w3e.b(this.d.p()));
            kqe kqeVar = this.e;
            if (kqeVar != null) {
                if (kqeVar == null) {
                    p = null;
                } else {
                    p = kqeVar.p();
                }
                jSONObject.put("userHandle", w3e.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            rfc.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j60) {
            j60 j60Var = (j60) obj;
            if (l6f.a(this.a, j60Var.a) && l6f.a(this.b, j60Var.b) && l6f.a(this.c, j60Var.c) && l6f.a(this.d, j60Var.d) && l6f.a(this.e, j60Var.e)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        byte[] p;
        en9 en9Var = new en9(getClass().getSimpleName(), (byte) 28);
        pme pmeVar = gne.d;
        byte[] p2 = this.a.p();
        en9Var.B(pmeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        en9Var.B(pmeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        en9Var.B(pmeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        en9Var.B(pmeVar.c(p5.length, p5), "signature");
        kqe kqeVar = this.e;
        if (kqeVar == null) {
            p = null;
        } else {
            p = kqeVar.p();
        }
        if (p != null) {
            en9Var.B(pmeVar.c(p.length, p), "userHandle");
        }
        return en9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = q9f.r(parcel, 20293);
        q9f.c(parcel, 2, this.a.p());
        q9f.c(parcel, 3, this.b.p());
        q9f.c(parcel, 4, this.c.p());
        q9f.c(parcel, 5, this.d.p());
        kqe kqeVar = this.e;
        if (kqeVar == null) {
            p = null;
        } else {
            p = kqeVar.p();
        }
        q9f.c(parcel, 6, p);
        q9f.s(parcel, r);
    }
}
