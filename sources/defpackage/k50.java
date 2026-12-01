package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class k50 extends n50 {
    public static final Parcelable.Creator<k50> CREATOR = new wre((byte) 12);
    public final vke a;
    public final vke b;
    public final vke c;
    public final vke d;
    public final vke e;

    public k50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        vke o;
        t1f.h(bArr);
        vke o2 = vke.o(bArr.length, bArr);
        t1f.h(bArr2);
        vke o3 = vke.o(bArr2.length, bArr2);
        t1f.h(bArr3);
        vke o4 = vke.o(bArr3.length, bArr3);
        t1f.h(bArr4);
        vke o5 = vke.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = vke.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", hyd.b(this.b.p()));
            jSONObject.put("authenticatorData", hyd.b(this.c.p()));
            jSONObject.put("signature", hyd.b(this.d.p()));
            vke vkeVar = this.e;
            if (vkeVar != null) {
                if (vkeVar == null) {
                    p = null;
                } else {
                    p = vkeVar.p();
                }
                jSONObject.put("userHandle", hyd.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            hic.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k50) {
            k50 k50Var = (k50) obj;
            if (o0f.a(this.a, k50Var.a) && o0f.a(this.b, k50Var.b) && o0f.a(this.c, k50Var.c) && o0f.a(this.d, k50Var.d) && o0f.a(this.e, k50Var.e)) {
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
        ds9 ds9Var = new ds9(getClass().getSimpleName(), (byte) 26);
        ahe aheVar = rhe.d;
        byte[] p2 = this.a.p();
        ds9Var.B(aheVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        ds9Var.B(aheVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        ds9Var.B(aheVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        ds9Var.B(aheVar.c(p5.length, p5), "signature");
        vke vkeVar = this.e;
        if (vkeVar == null) {
            p = null;
        } else {
            p = vkeVar.p();
        }
        if (p != null) {
            ds9Var.B(aheVar.c(p.length, p), "userHandle");
        }
        return ds9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = u3f.r(parcel, 20293);
        u3f.c(parcel, 2, this.a.p());
        u3f.c(parcel, 3, this.b.p());
        u3f.c(parcel, 4, this.c.p());
        u3f.c(parcel, 5, this.d.p());
        vke vkeVar = this.e;
        if (vkeVar == null) {
            p = null;
        } else {
            p = vkeVar.p();
        }
        u3f.c(parcel, 6, p);
        u3f.s(parcel, r);
    }
}
