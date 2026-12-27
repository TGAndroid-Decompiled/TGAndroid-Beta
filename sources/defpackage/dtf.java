package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class dtf extends c4 {
    public static final Parcelable.Creator<dtf> CREATOR = new gsf((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final lnf e;
    public final String f;
    public final Bundle h;

    public dtf(String str, String str2, String str3, String str4, lnf lnfVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = lnfVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = dtf.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
            return;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append((CharSequence) "expected a non-null reference", 0, 29);
        throw new RuntimeException(sb.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionImpl { { actionType: '");
        sb.append(this.a);
        sb.append("' } { objectName: '");
        sb.append(this.b);
        sb.append("' } { objectUrl: '");
        sb.append(this.c);
        sb.append("' } ");
        String str = this.d;
        if (str != null) {
            g19.A("{ objectSameAs: '", str, "' } ", sb);
        }
        lnf lnfVar = this.e;
        if (lnfVar != null) {
            sb.append("{ metadata: '");
            sb.append(lnfVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            g19.A("{ actionStatus: '", str2, "' } ", sb);
        }
        Bundle bundle = this.h;
        if (!bundle.isEmpty()) {
            sb.append("{ ");
            sb.append(bundle);
            sb.append(" } ");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.l(parcel, 3, this.c);
        g6h.l(parcel, 4, this.d);
        g6h.k(parcel, 5, this.e, i);
        g6h.l(parcel, 6, this.f);
        g6h.b(parcel, 7, this.h);
        g6h.s(parcel, r);
    }
}
