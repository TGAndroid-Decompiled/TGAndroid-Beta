package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class j60 extends m60 {
    public static final Parcelable.Creator<j60> CREATOR = new jxe((byte) 12);
    public final iqe a;
    public final iqe b;
    public final iqe c;
    public final iqe d;
    public final iqe e;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        iqe o;
        l7f.h(bArr);
        iqe o2 = iqe.o(bArr.length, bArr);
        l7f.h(bArr2);
        iqe o3 = iqe.o(bArr2.length, bArr2);
        l7f.h(bArr3);
        iqe o4 = iqe.o(bArr3.length, bArr3);
        l7f.h(bArr4);
        iqe o5 = iqe.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = iqe.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", u3e.b(this.b.p()));
            jSONObject.put("authenticatorData", u3e.b(this.c.p()));
            jSONObject.put("signature", u3e.b(this.d.p()));
            iqe iqeVar = this.e;
            if (iqeVar != null) {
                if (iqeVar == null) {
                    p = null;
                } else {
                    p = iqeVar.p();
                }
                jSONObject.put("userHandle", u3e.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            pfc.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j60) {
            j60 j60Var = (j60) obj;
            if (j6f.a(this.a, j60Var.a) && j6f.a(this.b, j60Var.b) && j6f.a(this.c, j60Var.c) && j6f.a(this.d, j60Var.d) && j6f.a(this.e, j60Var.e)) {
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
        cn9 cn9Var = new cn9(getClass().getSimpleName(), (byte) 28);
        nme nmeVar = ene.d;
        byte[] p2 = this.a.p();
        cn9Var.B(nmeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        cn9Var.B(nmeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        cn9Var.B(nmeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        cn9Var.B(nmeVar.c(p5.length, p5), "signature");
        iqe iqeVar = this.e;
        if (iqeVar == null) {
            p = null;
        } else {
            p = iqeVar.p();
        }
        if (p != null) {
            cn9Var.B(nmeVar.c(p.length, p), "userHandle");
        }
        return cn9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = o9f.r(parcel, 20293);
        o9f.c(parcel, 2, this.a.p());
        o9f.c(parcel, 3, this.b.p());
        o9f.c(parcel, 4, this.c.p());
        o9f.c(parcel, 5, this.d.p());
        iqe iqeVar = this.e;
        if (iqeVar == null) {
            p = null;
        } else {
            p = iqeVar.p();
        }
        o9f.c(parcel, 6, p);
        o9f.s(parcel, r);
    }
}
