package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class eq extends c4 {
    public static final Parcelable.Creator<eq> CREATOR = new bdf((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public eq(ArrayList arrayList, boolean z, String str, String str2) {
        g4h.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static eq b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(r77.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((ka8) it.next()).a());
        }
        return new eq(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof eq)) {
            eq eqVar = (eq) obj;
            if (this.b == eqVar.b && a3h.a(this.a, eqVar.a) && a3h.a(this.c, eqVar.c) && a3h.a(this.d, eqVar.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.p(parcel, 1, this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        g6h.l(parcel, 3, this.c);
        g6h.l(parcel, 4, this.d);
        g6h.s(parcel, r);
    }
}
