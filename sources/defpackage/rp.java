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
    public static final Parcelable.Creator<rp> CREATOR = new f7g((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public rp(ArrayList arrayList, boolean z, String str, String str2) {
        ryh.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static rp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(b27.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((k48) it.next()).a());
        }
        return new rp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof rp)) {
            rp rpVar = (rp) obj;
            if (this.b == rpVar.b && kxh.a(this.a, rpVar.a) && kxh.a(this.c, rpVar.c) && kxh.a(this.d, rpVar.d)) {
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
        int r = n0i.r(parcel, 20293);
        n0i.p(parcel, 1, this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        n0i.l(parcel, 3, this.c);
        n0i.l(parcel, 4, this.d);
        n0i.s(parcel, r);
    }
}
