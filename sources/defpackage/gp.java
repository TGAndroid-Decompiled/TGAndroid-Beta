package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class gp extends c4 {
    public static final Parcelable.Creator<gp> CREATOR = new ird((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public gp(ArrayList arrayList, boolean z, String str, String str2) {
        mif.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static gp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(n67.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((z88) it.next()).a());
        }
        return new gp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof gp)) {
            gp gpVar = (gp) obj;
            if (this.b == gpVar.b && ghf.a(this.a, gpVar.a) && ghf.a(this.c, gpVar.c) && ghf.a(this.d, gpVar.d)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.p(parcel, 1, this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        hkf.l(parcel, 3, this.c);
        hkf.l(parcel, 4, this.d);
        hkf.s(parcel, r);
    }
}
