package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class os3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<os3> CREATOR = new s31((byte) 15);
    public final ns3[] a;
    public int b;
    public final String c;
    public final int d;

    public os3(Parcel parcel) {
        this.c = parcel.readString();
        ns3[] ns3VarArr = (ns3[]) parcel.createTypedArray(ns3.CREATOR);
        String str = ghc.a;
        this.a = ns3VarArr;
        this.d = ns3VarArr.length;
    }

    public final os3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new os3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        ns3 ns3Var = (ns3) obj;
        ns3 ns3Var2 = (ns3) obj2;
        UUID uuid = a61.b;
        if (uuid.equals(ns3Var.b)) {
            if (uuid.equals(ns3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return ns3Var.b.compareTo(ns3Var2.b);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && os3.class == obj.getClass()) {
            os3 os3Var = (os3) obj;
            if (Objects.equals(this.c, os3Var.c) && Arrays.equals(this.a, os3Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = this.b;
        if (i == 0) {
            String str = this.c;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int hashCode2 = (hashCode * 31) + Arrays.hashCode(this.a);
            this.b = hashCode2;
            return hashCode2;
        }
        return i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }

    public os3(String str, boolean z, ns3... ns3VarArr) {
        this.c = str;
        ns3VarArr = z ? (ns3[]) ns3VarArr.clone() : ns3VarArr;
        this.a = ns3VarArr;
        this.d = ns3VarArr.length;
        Arrays.sort(ns3VarArr, this);
    }

    public os3(String str, ArrayList arrayList) {
        this(str, false, (ns3[]) arrayList.toArray(new ns3[0]));
    }
}
