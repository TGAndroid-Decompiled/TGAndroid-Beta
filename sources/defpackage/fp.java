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
    public static final Parcelable.Creator<fp> CREATOR = new vgd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public fp(ArrayList arrayList, boolean z, String str, String str2) {
        n7f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static fp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(v07.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((p28) it.next()).a());
        }
        return new fp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof fp)) {
            fp fpVar = (fp) obj;
            if (this.b == fpVar.b && l6f.a(this.a, fpVar.a) && l6f.a(this.c, fpVar.c) && l6f.a(this.d, fpVar.d)) {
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
        int r = q9f.r(parcel, 20293);
        q9f.p(parcel, 1, this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q9f.l(parcel, 3, this.c);
        q9f.l(parcel, 4, this.d);
        q9f.s(parcel, r);
    }
}
