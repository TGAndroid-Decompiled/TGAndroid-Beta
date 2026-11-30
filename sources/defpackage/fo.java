package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class fo extends c4 {
    public static final Parcelable.Creator<fo> CREATOR = new had((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public fo(ArrayList arrayList, boolean z, String str, String str2) {
        r0f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static fo b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(uw6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((bx7) it.next()).a());
        }
        return new fo(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof fo)) {
            fo foVar = (fo) obj;
            if (this.b == foVar.b && nze.a(this.a, foVar.a) && nze.a(this.c, foVar.c) && nze.a(this.d, foVar.d)) {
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
        int r = u2f.r(parcel, 20293);
        u2f.p(parcel, 1, this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u2f.l(parcel, 3, this.c);
        u2f.l(parcel, 4, this.d);
        u2f.s(parcel, r);
    }
}
