package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class fng extends c4 {
    public static final Parcelable.Creator<fng> CREATOR = new img((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final nhg e;
    public final String f;
    public final Bundle h;

    public fng(String str, String str2, String str3, String str4, nhg nhgVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = nhgVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = fng.class.getClassLoader();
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
            nu8.A("{ objectSameAs: '", str, "' } ", sb);
        }
        nhg nhgVar = this.e;
        if (nhgVar != null) {
            sb.append("{ metadata: '");
            sb.append(nhgVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            nu8.A("{ actionStatus: '", str2, "' } ", sb);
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
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.l(parcel, 2, this.b);
        n0i.l(parcel, 3, this.c);
        n0i.l(parcel, 4, this.d);
        n0i.k(parcel, 5, this.e, i);
        n0i.l(parcel, 6, this.f);
        n0i.b(parcel, 7, this.h);
        n0i.s(parcel, r);
    }
}
