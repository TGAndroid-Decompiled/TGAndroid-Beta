package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class so extends c4 {
    public static final Parcelable.Creator<so> CREATOR = new ydd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public so(ArrayList arrayList, boolean z, String str, String str2) {
        n4f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static so b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(wy6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((e08) it.next()).a());
        }
        return new so(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof so)) {
            so soVar = (so) obj;
            if (this.b == soVar.b && k3f.a(this.a, soVar.a) && k3f.a(this.c, soVar.c) && k3f.a(this.d, soVar.d)) {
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
        int r = q6f.r(parcel, 20293);
        q6f.p(parcel, 1, this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q6f.l(parcel, 3, this.c);
        q6f.l(parcel, 4, this.d);
        q6f.s(parcel, r);
    }
}
