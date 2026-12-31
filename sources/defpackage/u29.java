package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class u29 extends e4 {
    public static final Parcelable.Creator<u29> CREATOR = new pig((byte) 23);
    public final x29 a;
    public final a39 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final b70 h;
    public final Integer n;
    public final b1f r;
    public final zz s;
    public final u60 w;
    public final String x;
    public final ResultReceiver y;

    public u29(x29 x29Var, a39 a39Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, b70 b70Var, Integer num, b1f b1fVar, String str, u60 u60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                u29 b = b(new JSONObject(str2));
                this.a = b.a;
                this.b = b.b;
                this.c = b.c;
                this.d = b.d;
                this.e = b.e;
                this.f = b.f;
                this.h = b.h;
                this.n = b.n;
                this.r = b.r;
                this.s = b.s;
                this.w = b.w;
                this.x = str2;
                return;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }
        z6i.h(x29Var);
        this.a = x29Var;
        z6i.h(a39Var);
        this.b = a39Var;
        z6i.h(bArr);
        this.c = bArr;
        z6i.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = b70Var;
        this.n = num;
        this.r = b1fVar;
        if (str != null) {
            try {
                this.s = zz.a(str);
            } catch (yz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = u60Var;
        this.x = null;
    }

    public static defpackage.u29 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u29.b(org.json.JSONObject):u29");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u29) {
            u29 u29Var = (u29) obj;
            ArrayList arrayList = u29Var.f;
            ArrayList arrayList2 = u29Var.d;
            if (t5i.a(this.a, u29Var.a) && t5i.a(this.b, u29Var.b) && Arrays.equals(this.c, u29Var.c) && t5i.a(this.e, u29Var.e)) {
                ArrayList arrayList3 = this.d;
                if (arrayList3.containsAll(arrayList2) && arrayList2.containsAll(arrayList3)) {
                    ArrayList arrayList4 = this.f;
                    if (arrayList4 == null) {
                        if (arrayList != null) {
                            return false;
                        }
                    } else if (arrayList == null || !arrayList4.containsAll(arrayList) || !arrayList.containsAll(arrayList4)) {
                        return false;
                    }
                    if (t5i.a(this.h, u29Var.h) && t5i.a(this.n, u29Var.n) && t5i.a(this.r, u29Var.r) && t5i.a(this.s, u29Var.s) && t5i.a(this.w, u29Var.w) && t5i.a(this.x, u29Var.x)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = u2h.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder o = loa.o("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        dd8.r(o, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        o.append(this.e);
        o.append(", \n excludeList=");
        o.append(valueOf4);
        o.append(", \n authenticatorSelection=");
        o.append(valueOf5);
        o.append(", \n requestId=");
        o.append(this.n);
        o.append(", \n tokenBinding=");
        o.append(valueOf6);
        o.append(", \n attestationConveyancePreference=");
        o.append(valueOf7);
        o.append(", \n authenticationExtensions=");
        o.append(valueOf8);
        o.append("}");
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.k(parcel, 3, this.b, i);
        o8i.c(parcel, 4, this.c);
        o8i.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            o8i.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        o8i.p(parcel, 7, this.f);
        o8i.k(parcel, 8, this.h, i);
        o8i.i(parcel, 9, this.n);
        o8i.k(parcel, 10, this.r, i);
        zz zzVar = this.s;
        if (zzVar == null) {
            str = null;
        } else {
            str = zzVar.a;
        }
        o8i.l(parcel, 11, str);
        o8i.k(parcel, 12, this.w, i);
        o8i.l(parcel, 13, this.x);
        o8i.k(parcel, 14, this.y, i);
        o8i.s(parcel, r);
    }

    public u29(String str) {
        try {
            u29 b = b(new JSONObject(str));
            this.a = b.a;
            this.b = b.b;
            this.c = b.c;
            this.d = b.d;
            this.e = b.e;
            this.f = b.f;
            this.h = b.h;
            this.n = b.n;
            this.r = b.r;
            this.s = b.s;
            this.w = b.w;
            this.x = str;
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
