package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class iu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<iu3> CREATOR = new m41((byte) 15);
    public final hu3[] a;
    public int b;
    public final String c;
    public final int d;

    public iu3(Parcel parcel) {
        this.c = parcel.readString();
        hu3[] hu3VarArr = (hu3[]) parcel.createTypedArray(hu3.CREATOR);
        String str = spc.a;
        this.a = hu3VarArr;
        this.d = hu3VarArr.length;
    }

    public final iu3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new iu3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        hu3 hu3Var = (hu3) obj;
        hu3 hu3Var2 = (hu3) obj2;
        UUID uuid = x61.b;
        if (uuid.equals(hu3Var.b)) {
            if (uuid.equals(hu3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return hu3Var.b.compareTo(hu3Var2.b);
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
        if (obj != null && iu3.class == obj.getClass()) {
            iu3 iu3Var = (iu3) obj;
            if (Objects.equals(this.c, iu3Var.c) && Arrays.equals(this.a, iu3Var.a)) {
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

    public iu3(String str, boolean z, hu3... hu3VarArr) {
        this.c = str;
        hu3VarArr = z ? (hu3[]) hu3VarArr.clone() : hu3VarArr;
        this.a = hu3VarArr;
        this.d = hu3VarArr.length;
        Arrays.sort(hu3VarArr, this);
    }

    public iu3(String str, ArrayList arrayList) {
        this(str, false, (hu3[]) arrayList.toArray(new hu3[0]));
    }
}
