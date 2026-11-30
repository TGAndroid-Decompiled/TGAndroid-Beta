package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class c09 extends c4 {
    public static final Parcelable.Creator<c09> CREATOR = new jcd((byte) 23);
    public final f09 a;
    public final i09 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final e50 h;
    public final Integer n;
    public final rwb r;
    public final dy s;
    public final x40 w;
    public final String x;
    public final ResultReceiver y;

    public c09(f09 f09Var, i09 i09Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, e50 e50Var, Integer num, rwb rwbVar, String str, x40 x40Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                c09 b = b(new JSONObject(str2));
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
        vye.h(f09Var);
        this.a = f09Var;
        vye.h(i09Var);
        this.b = i09Var;
        vye.h(bArr);
        this.c = bArr;
        vye.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = e50Var;
        this.n = num;
        this.r = rwbVar;
        if (str != null) {
            try {
                this.s = dy.a(str);
            } catch (cy e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = x40Var;
        this.x = null;
    }

    public static defpackage.c09 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c09.b(org.json.JSONObject):c09");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c09) {
            c09 c09Var = (c09) obj;
            ArrayList arrayList = c09Var.f;
            ArrayList arrayList2 = c09Var.d;
            if (txe.a(this.a, c09Var.a) && txe.a(this.b, c09Var.b) && Arrays.equals(this.c, c09Var.c) && txe.a(this.e, c09Var.e)) {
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
                    if (txe.a(this.h, c09Var.h) && txe.a(this.n, c09Var.n) && txe.a(this.r, c09Var.r) && txe.a(this.s, c09Var.s) && txe.a(this.w, c09Var.w) && txe.a(this.x, c09Var.x)) {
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
        String b = ivd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = mqb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        uv6.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        l.append(this.e);
        l.append(", \n excludeList=");
        l.append(valueOf4);
        l.append(", \n authenticatorSelection=");
        l.append(valueOf5);
        l.append(", \n requestId=");
        l.append(this.n);
        l.append(", \n tokenBinding=");
        l.append(valueOf6);
        l.append(", \n attestationConveyancePreference=");
        l.append(valueOf7);
        l.append(", \n authenticationExtensions=");
        l.append(valueOf8);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.k(parcel, 3, this.b, i);
        a1f.c(parcel, 4, this.c);
        a1f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            a1f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        a1f.p(parcel, 7, this.f);
        a1f.k(parcel, 8, this.h, i);
        a1f.i(parcel, 9, this.n);
        a1f.k(parcel, 10, this.r, i);
        dy dyVar = this.s;
        if (dyVar == null) {
            str = null;
        } else {
            str = dyVar.a;
        }
        a1f.l(parcel, 11, str);
        a1f.k(parcel, 12, this.w, i);
        a1f.l(parcel, 13, this.x);
        a1f.k(parcel, 14, this.y, i);
        a1f.s(parcel, r);
    }

    public c09(String str) {
        try {
            c09 b = b(new JSONObject(str));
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
