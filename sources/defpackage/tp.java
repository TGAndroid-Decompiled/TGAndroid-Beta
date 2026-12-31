package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class tp extends e4 {
    public static final Parcelable.Creator<tp> CREATOR = new veg((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public tp(ArrayList arrayList, boolean z, String str, String str2) {
        z6i.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static tp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(ey6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((a08) it.next()).a());
        }
        return new tp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof tp)) {
            tp tpVar = (tp) obj;
            if (this.b == tpVar.b && t5i.a(this.a, tpVar.a) && t5i.a(this.c, tpVar.c) && t5i.a(this.d, tpVar.d)) {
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
        int r = o8i.r(parcel, 20293);
        o8i.p(parcel, 1, this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.l(parcel, 3, this.c);
        o8i.l(parcel, 4, this.d);
        o8i.s(parcel, r);
    }
}
