package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class oe9 extends c4 {
    public static final Parcelable.Creator<oe9> CREATOR = new jwd((byte) 23);
    public final re9 a;
    public final ue9 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final y70 h;
    public final Integer n;
    public final qdc r;
    public final u00 s;
    public final r70 w;
    public final String x;
    public final ResultReceiver y;

    public oe9(re9 re9Var, ue9 ue9Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, y70 y70Var, Integer num, qdc qdcVar, String str, r70 r70Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                oe9 b = b(new JSONObject(str2));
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
        rjf.h(re9Var);
        this.a = re9Var;
        rjf.h(ue9Var);
        this.b = ue9Var;
        rjf.h(bArr);
        this.c = bArr;
        rjf.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = y70Var;
        this.n = num;
        this.r = qdcVar;
        if (str != null) {
            try {
                this.s = u00.a(str);
            } catch (t00 e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = r70Var;
        this.x = null;
    }

    public static defpackage.oe9 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe9.b(org.json.JSONObject):oe9");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oe9) {
            oe9 oe9Var = (oe9) obj;
            ArrayList arrayList = oe9Var.f;
            ArrayList arrayList2 = oe9Var.d;
            if (lif.a(this.a, oe9Var.a) && lif.a(this.b, oe9Var.b) && Arrays.equals(this.c, oe9Var.c) && lif.a(this.e, oe9Var.e)) {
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
                    if (lif.a(this.h, oe9Var.h) && lif.a(this.n, oe9Var.n) && lif.a(this.r, oe9Var.r) && lif.a(this.s, oe9Var.s) && lif.a(this.w, oe9Var.w) && lif.a(this.x, oe9Var.x)) {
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
        String b = zfe.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder m = bxb.m("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        jz6.w(m, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        m.append(this.e);
        m.append(", \n excludeList=");
        m.append(valueOf4);
        m.append(", \n authenticatorSelection=");
        m.append(valueOf5);
        m.append(", \n requestId=");
        m.append(this.n);
        m.append(", \n tokenBinding=");
        m.append(valueOf6);
        m.append(", \n attestationConveyancePreference=");
        m.append(valueOf7);
        m.append(", \n authenticationExtensions=");
        m.append(valueOf8);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.k(parcel, 3, this.b, i);
        nlf.c(parcel, 4, this.c);
        nlf.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            nlf.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        nlf.p(parcel, 7, this.f);
        nlf.k(parcel, 8, this.h, i);
        nlf.i(parcel, 9, this.n);
        nlf.k(parcel, 10, this.r, i);
        u00 u00Var = this.s;
        if (u00Var == null) {
            str = null;
        } else {
            str = u00Var.a;
        }
        nlf.l(parcel, 11, str);
        nlf.k(parcel, 12, this.w, i);
        nlf.l(parcel, 13, this.x);
        nlf.k(parcel, 14, this.y, i);
        nlf.s(parcel, r);
    }

    public oe9(String str) {
        try {
            oe9 b = b(new JSONObject(str));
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
