package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class eo extends c4 {
    public static final Parcelable.Creator<eo> CREATOR = new lbd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public eo(ArrayList arrayList, boolean z, String str, String str2) {
        x1f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static eo b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(rx6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((gy7) it.next()).a());
        }
        return new eo(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof eo)) {
            eo eoVar = (eo) obj;
            if (this.b == eoVar.b && s0f.a(this.a, eoVar.a) && s0f.a(this.c, eoVar.c) && s0f.a(this.d, eoVar.d)) {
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
        int r = y3f.r(parcel, 20293);
        y3f.p(parcel, 1, this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        y3f.l(parcel, 3, this.c);
        y3f.l(parcel, 4, this.d);
        y3f.s(parcel, r);
    }
}
