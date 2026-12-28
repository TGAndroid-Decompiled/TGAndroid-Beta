package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class k69 extends c4 {
    public static final Parcelable.Creator<k69> CREATOR = new f7g((byte) 23);
    public final n69 a;
    public final q69 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final g70 h;
    public final Integer n;
    public final epe r;
    public final d00 s;
    public final z60 w;
    public final String x;
    public final ResultReceiver y;

    public k69(n69 n69Var, q69 q69Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, g70 g70Var, Integer num, epe epeVar, String str, z60 z60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                k69 b = b(new JSONObject(str2));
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
        dvh.h(n69Var);
        this.a = n69Var;
        dvh.h(q69Var);
        this.b = q69Var;
        dvh.h(bArr);
        this.c = bArr;
        dvh.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = g70Var;
        this.n = num;
        this.r = epeVar;
        if (str != null) {
            try {
                this.s = d00.a(str);
            } catch (c00 e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = z60Var;
        this.x = null;
    }

    public static defpackage.k69 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k69.b(org.json.JSONObject):k69");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k69) {
            k69 k69Var = (k69) obj;
            ArrayList arrayList = k69Var.f;
            ArrayList arrayList2 = k69Var.d;
            if (tth.a(this.a, k69Var.a) && tth.a(this.b, k69Var.b) && Arrays.equals(this.c, k69Var.c) && tth.a(this.e, k69Var.e)) {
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
                    if (tth.a(this.h, k69Var.h) && tth.a(this.n, k69Var.n) && tth.a(this.r, k69Var.r) && tth.a(this.s, k69Var.s) && tth.a(this.w, k69Var.w) && tth.a(this.x, k69Var.x)) {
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
        String b = grg.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder n = emb.n("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        ss6.x(n, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        n.append(this.e);
        n.append(", \n excludeList=");
        n.append(valueOf4);
        n.append(", \n authenticatorSelection=");
        n.append(valueOf5);
        n.append(", \n requestId=");
        n.append(this.n);
        n.append(", \n tokenBinding=");
        n.append(valueOf6);
        n.append(", \n attestationConveyancePreference=");
        n.append(valueOf7);
        n.append(", \n authenticationExtensions=");
        n.append(valueOf8);
        n.append("}");
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.k(parcel, 3, this.b, i);
        wwh.c(parcel, 4, this.c);
        wwh.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            wwh.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        wwh.p(parcel, 7, this.f);
        wwh.k(parcel, 8, this.h, i);
        wwh.i(parcel, 9, this.n);
        wwh.k(parcel, 10, this.r, i);
        d00 d00Var = this.s;
        if (d00Var == null) {
            str = null;
        } else {
            str = d00Var.a;
        }
        wwh.l(parcel, 11, str);
        wwh.k(parcel, 12, this.w, i);
        wwh.l(parcel, 13, this.x);
        wwh.k(parcel, 14, this.y, i);
        wwh.s(parcel, r);
    }

    public k69(String str) {
        try {
            k69 b = b(new JSONObject(str));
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
