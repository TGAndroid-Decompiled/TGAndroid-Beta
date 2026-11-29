package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class fp extends c4 {
    public static final Parcelable.Creator<fp> CREATOR = new b9d((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public fp(ArrayList arrayList, boolean z, String str, String str2) {
        hze.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static fp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(lw6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((dw7) it.next()).a());
        }
        return new fp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof fp)) {
            fp fpVar = (fp) obj;
            if (this.b == fpVar.b && fye.a(this.a, fpVar.a) && fye.a(this.c, fpVar.c) && fye.a(this.d, fpVar.d)) {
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
        int r = m1f.r(parcel, 20293);
        m1f.p(parcel, 1, this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m1f.l(parcel, 3, this.c);
        m1f.l(parcel, 4, this.d);
        m1f.s(parcel, r);
    }
}
