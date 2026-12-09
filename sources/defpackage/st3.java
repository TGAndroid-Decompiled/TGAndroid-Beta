package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class st3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<st3> CREATOR = new p41((byte) 15);
    public final rt3[] a;
    public int b;
    public final String c;
    public final int d;

    public st3(Parcel parcel) {
        this.c = parcel.readString();
        rt3[] rt3VarArr = (rt3[]) parcel.createTypedArray(rt3.CREATOR);
        String str = wkc.a;
        this.a = rt3VarArr;
        this.d = rt3VarArr.length;
    }

    public final st3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new st3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        rt3 rt3Var = (rt3) obj;
        rt3 rt3Var2 = (rt3) obj2;
        UUID uuid = x61.b;
        if (uuid.equals(rt3Var.b)) {
            if (uuid.equals(rt3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return rt3Var.b.compareTo(rt3Var2.b);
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
        if (obj != null && st3.class == obj.getClass()) {
            st3 st3Var = (st3) obj;
            if (Objects.equals(this.c, st3Var.c) && Arrays.equals(this.a, st3Var.a)) {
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

    public st3(String str, boolean z, rt3... rt3VarArr) {
        this.c = str;
        rt3VarArr = z ? (rt3[]) rt3VarArr.clone() : rt3VarArr;
        this.a = rt3VarArr;
        this.d = rt3VarArr.length;
        Arrays.sort(rt3VarArr, this);
    }

    public st3(String str, ArrayList arrayList) {
        this(str, false, (rt3[]) arrayList.toArray(new rt3[0]));
    }
}
