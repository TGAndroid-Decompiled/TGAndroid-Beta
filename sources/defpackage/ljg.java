package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ljg extends c4 {
    public static final Parcelable.Creator<ljg> CREATOR = new oig((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final tdg e;
    public final String f;
    public final Bundle h;

    public ljg(String str, String str2, String str3, String str4, tdg tdgVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = tdgVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = ljg.class.getClassLoader();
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
            vs8.A("{ objectSameAs: '", str, "' } ", sb);
        }
        tdg tdgVar = this.e;
        if (tdgVar != null) {
            sb.append("{ metadata: '");
            sb.append(tdgVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            vs8.A("{ actionStatus: '", str2, "' } ", sb);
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
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.l(parcel, 3, this.c);
        wwh.l(parcel, 4, this.d);
        wwh.k(parcel, 5, this.e, i);
        wwh.l(parcel, 6, this.f);
        wwh.b(parcel, 7, this.h);
        wwh.s(parcel, r);
    }
}
