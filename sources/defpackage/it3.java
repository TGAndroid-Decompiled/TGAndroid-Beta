package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class it3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<it3> CREATOR = new e41((byte) 15);
    public final ht3[] a;
    public int b;
    public final String c;
    public final int d;

    public it3(Parcel parcel) {
        this.c = parcel.readString();
        ht3[] ht3VarArr = (ht3[]) parcel.createTypedArray(ht3.CREATOR);
        String str = gic.a;
        this.a = ht3VarArr;
        this.d = ht3VarArr.length;
    }

    public final it3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new it3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        ht3 ht3Var = (ht3) obj;
        ht3 ht3Var2 = (ht3) obj2;
        UUID uuid = m61.b;
        if (uuid.equals(ht3Var.b)) {
            if (uuid.equals(ht3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return ht3Var.b.compareTo(ht3Var2.b);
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
        if (obj != null && it3.class == obj.getClass()) {
            it3 it3Var = (it3) obj;
            if (Objects.equals(this.c, it3Var.c) && Arrays.equals(this.a, it3Var.a)) {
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

    public it3(String str, boolean z, ht3... ht3VarArr) {
        this.c = str;
        ht3VarArr = z ? (ht3[]) ht3VarArr.clone() : ht3VarArr;
        this.a = ht3VarArr;
        this.d = ht3VarArr.length;
        Arrays.sort(ht3VarArr, this);
    }

    public it3(String str, ArrayList arrayList) {
        this(str, false, (ht3[]) arrayList.toArray(new ht3[0]));
    }
}
