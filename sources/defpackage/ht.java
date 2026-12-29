package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class ht extends c4 {
    public static final Parcelable.Creator<ht> CREATOR = new img((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public ht(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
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
            if (obj instanceof ht) {
                ht htVar = (ht) obj;
                if (hf1.d(this.a, htVar.a) && hf1.d(this.b, htVar.b) && hf1.d(this.c, htVar.c) && hf1.d(this.d, htVar.d) && hf1.d(this.e, htVar.e) && hf1.d(this.f, htVar.f) && hf1.d(this.h, htVar.h)) {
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
        StringBuilder n = mob.n("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        n.append(size);
        n.append(", senderAppIdentifier: ");
        n.append(this.d);
        n.append(", senderAppLaunchUrl: ");
        zt6.x(n, valueOf, ", iconUrl: ", this.f, ", type: ");
        n.append(this.h);
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        n0i.l(parcel, 6, this.d);
        n0i.k(parcel, 7, this.e, i);
        n0i.l(parcel, 8, this.f);
        n0i.l(parcel, 9, this.h);
        n0i.a(parcel, 10, this.n);
        n0i.a(parcel, 11, this.r);
        n0i.s(parcel, r);
    }
}
