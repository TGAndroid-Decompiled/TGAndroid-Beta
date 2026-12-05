package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class kt3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<kt3> CREATOR = new f41((byte) 15);
    public final jt3[] a;
    public int b;
    public final String c;
    public final int d;

    public kt3(Parcel parcel) {
        this.c = parcel.readString();
        jt3[] jt3VarArr = (jt3[]) parcel.createTypedArray(jt3.CREATOR);
        String str = wjc.a;
        this.a = jt3VarArr;
        this.d = jt3VarArr.length;
    }

    public final kt3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new kt3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        jt3 jt3Var = (jt3) obj;
        jt3 jt3Var2 = (jt3) obj2;
        UUID uuid = n61.b;
        if (uuid.equals(jt3Var.b)) {
            if (uuid.equals(jt3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return jt3Var.b.compareTo(jt3Var2.b);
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
        if (obj != null && kt3.class == obj.getClass()) {
            kt3 kt3Var = (kt3) obj;
            if (Objects.equals(this.c, kt3Var.c) && Arrays.equals(this.a, kt3Var.a)) {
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

    public kt3(String str, boolean z, jt3... jt3VarArr) {
        this.c = str;
        jt3VarArr = z ? (jt3[]) jt3VarArr.clone() : jt3VarArr;
        this.a = jt3VarArr;
        this.d = jt3VarArr.length;
        Arrays.sort(jt3VarArr, this);
    }

    public kt3(String str, ArrayList arrayList) {
        this(str, false, (jt3[]) arrayList.toArray(new jt3[0]));
    }
}
