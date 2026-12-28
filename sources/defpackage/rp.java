package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class rp extends c4 {
    public static final Parcelable.Creator<rp> CREATOR = new l3g((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public rp(ArrayList arrayList, boolean z, String str, String str2) {
        dvh.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static rp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(u07.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((t28) it.next()).a());
        }
        return new rp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof rp)) {
            rp rpVar = (rp) obj;
            if (this.b == rpVar.b && tth.a(this.a, rpVar.a) && tth.a(this.c, rpVar.c) && tth.a(this.d, rpVar.d)) {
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
        int r = wwh.r(parcel, 20293);
        wwh.p(parcel, 1, this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        wwh.l(parcel, 3, this.c);
        wwh.l(parcel, 4, this.d);
        wwh.s(parcel, r);
    }
}
