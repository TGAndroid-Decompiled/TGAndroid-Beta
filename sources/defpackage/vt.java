package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class vt extends c4 {
    public static final Parcelable.Creator<vt> CREATOR = new gsf((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public vt(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = str3;
        this.e = uri;
        this.f = str4;
        this.h = str5;
        this.n = bool;
        this.r = bool2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof vt) {
                vt vtVar = (vt) obj;
                if (pg1.d(this.a, vtVar.a) && pg1.d(this.b, vtVar.b) && pg1.d(this.c, vtVar.c) && pg1.d(this.d, vtVar.d) && pg1.d(this.e, vtVar.e) && pg1.d(this.f, vtVar.f) && pg1.d(this.h, vtVar.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        int size;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        String valueOf = String.valueOf(this.e);
        StringBuilder m = ayb.m("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        m.append(size);
        m.append(", senderAppIdentifier: ");
        m.append(this.d);
        m.append(", senderAppLaunchUrl: ");
        qz6.w(m, valueOf, ", iconUrl: ", this.f, ", type: ");
        m.append(this.h);
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        g6h.l(parcel, 6, this.d);
        g6h.k(parcel, 7, this.e, i);
        g6h.l(parcel, 8, this.f);
        g6h.l(parcel, 9, this.h);
        g6h.a(parcel, 10, this.n);
        g6h.a(parcel, 11, this.r);
        g6h.s(parcel, r);
    }
}
