package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class dy3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<dy3> CREATOR = new g61((byte) 15);
    public final cy3[] a;
    public int b;
    public final String c;
    public final int d;

    public dy3(Parcel parcel) {
        this.c = parcel.readString();
        cy3[] cy3VarArr = (cy3[]) parcel.createTypedArray(cy3.CREATOR);
        String str = ayc.a;
        this.a = cy3VarArr;
        this.d = cy3VarArr.length;
    }

    public final dy3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new dy3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        cy3 cy3Var = (cy3) obj;
        cy3 cy3Var2 = (cy3) obj2;
        UUID uuid = r81.b;
        if (uuid.equals(cy3Var.b)) {
            if (uuid.equals(cy3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return cy3Var.b.compareTo(cy3Var2.b);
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
        if (obj != null && dy3.class == obj.getClass()) {
            dy3 dy3Var = (dy3) obj;
            if (Objects.equals(this.c, dy3Var.c) && Arrays.equals(this.a, dy3Var.a)) {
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

    public dy3(String str, boolean z, cy3... cy3VarArr) {
        this.c = str;
        cy3VarArr = z ? (cy3[]) cy3VarArr.clone() : cy3VarArr;
        this.a = cy3VarArr;
        this.d = cy3VarArr.length;
        Arrays.sort(cy3VarArr, this);
    }

    public dy3(String str, ArrayList arrayList) {
        this(str, false, (cy3[]) arrayList.toArray(new cy3[0]));
    }
}
