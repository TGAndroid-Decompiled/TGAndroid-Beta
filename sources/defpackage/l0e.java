package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class l0e extends c4 {
    public static final Parcelable.Creator<l0e> CREATOR = new nzd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final qud e;
    public final String f;
    public final Bundle h;

    public l0e(String str, String str2, String str3, String str4, qud qudVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = qudVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = l0e.class.getClassLoader();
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
            vu8.A("{ objectSameAs: '", str, "' } ", sb);
        }
        qud qudVar = this.e;
        if (qudVar != null) {
            sb.append("{ metadata: '");
            sb.append(qudVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            vu8.A("{ actionStatus: '", str2, "' } ", sb);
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
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.l(parcel, 2, this.b);
        vcf.l(parcel, 3, this.c);
        vcf.l(parcel, 4, this.d);
        vcf.k(parcel, 5, this.e, i);
        vcf.l(parcel, 6, this.f);
        vcf.b(parcel, 7, this.h);
        vcf.s(parcel, r);
    }
}
