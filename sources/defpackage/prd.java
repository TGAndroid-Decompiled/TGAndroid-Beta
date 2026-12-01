package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class prd extends c4 {
    public static final Parcelable.Creator<prd> CREATOR = new sqd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final wld e;
    public final String f;
    public final Bundle h;

    public prd(String str, String str2, String str3, String str4, wld wldVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = wldVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = prd.class.getClassLoader();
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
            zo8.z("{ objectSameAs: '", str, "' } ", sb);
        }
        wld wldVar = this.e;
        if (wldVar != null) {
            sb.append("{ metadata: '");
            sb.append(wldVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            zo8.z("{ actionStatus: '", str2, "' } ", sb);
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
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.l(parcel, 3, this.c);
        y3f.l(parcel, 4, this.d);
        y3f.k(parcel, 5, this.e, i);
        y3f.l(parcel, 6, this.f);
        y3f.b(parcel, 7, this.h);
        y3f.s(parcel, r);
    }
}
