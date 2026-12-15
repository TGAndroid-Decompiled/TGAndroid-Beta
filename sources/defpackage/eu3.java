package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class eu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<eu3> CREATOR = new p41((byte) 15);
    public final du3[] a;
    public int b;
    public final String c;
    public final int d;

    public eu3(Parcel parcel) {
        this.c = parcel.readString();
        du3[] du3VarArr = (du3[]) parcel.createTypedArray(du3.CREATOR);
        String str = gmc.a;
        this.a = du3VarArr;
        this.d = du3VarArr.length;
    }

    public final eu3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new eu3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        du3 du3Var = (du3) obj;
        du3 du3Var2 = (du3) obj2;
        UUID uuid = a71.b;
        if (uuid.equals(du3Var.b)) {
            if (uuid.equals(du3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return du3Var.b.compareTo(du3Var2.b);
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
        if (obj != null && eu3.class == obj.getClass()) {
            eu3 eu3Var = (eu3) obj;
            if (Objects.equals(this.c, eu3Var.c) && Arrays.equals(this.a, eu3Var.a)) {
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

    public eu3(String str, boolean z, du3... du3VarArr) {
        this.c = str;
        du3VarArr = z ? (du3[]) du3VarArr.clone() : du3VarArr;
        this.a = du3VarArr;
        this.d = du3VarArr.length;
        Arrays.sort(du3VarArr, this);
    }

    public eu3(String str, ArrayList arrayList) {
        this(str, false, (du3[]) arrayList.toArray(new du3[0]));
    }
}
