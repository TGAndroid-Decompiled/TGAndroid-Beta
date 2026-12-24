package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class gq extends c4 {
    public static final Parcelable.Creator<gq> CREATOR = new vtd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public gq(ArrayList arrayList, boolean z, String str, String str2) {
        zkf.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static gq b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(y77.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((oa8) it.next()).a());
        }
        return new gq(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof gq)) {
            gq gqVar = (gq) obj;
            if (this.b == gqVar.b && tjf.a(this.a, gqVar.a) && tjf.a(this.c, gqVar.c) && tjf.a(this.d, gqVar.d)) {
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
        int r = umf.r(parcel, 20293);
        umf.p(parcel, 1, this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.l(parcel, 3, this.c);
        umf.l(parcel, 4, this.d);
        umf.s(parcel, r);
    }
}
