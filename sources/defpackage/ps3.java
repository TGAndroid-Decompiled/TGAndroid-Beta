package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class ps3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<ps3> CREATOR = new g41((byte) 15);
    public final os3[] a;
    public int b;
    public final String c;
    public final int d;

    public ps3(Parcel parcel) {
        this.c = parcel.readString();
        os3[] os3VarArr = (os3[]) parcel.createTypedArray(os3.CREATOR);
        String str = ifc.a;
        this.a = os3VarArr;
        this.d = os3VarArr.length;
    }

    public final ps3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new ps3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        os3 os3Var = (os3) obj;
        os3 os3Var2 = (os3) obj2;
        UUID uuid = o61.b;
        if (uuid.equals(os3Var.b)) {
            if (uuid.equals(os3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return os3Var.b.compareTo(os3Var2.b);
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
        if (obj != null && ps3.class == obj.getClass()) {
            ps3 ps3Var = (ps3) obj;
            if (Objects.equals(this.c, ps3Var.c) && Arrays.equals(this.a, ps3Var.a)) {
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

    public ps3(String str, boolean z, os3... os3VarArr) {
        this.c = str;
        os3VarArr = z ? (os3[]) os3VarArr.clone() : os3VarArr;
        this.a = os3VarArr;
        this.d = os3VarArr.length;
        Arrays.sort(os3VarArr, this);
    }

    public ps3(String str, ArrayList arrayList) {
        this(str, false, (os3[]) arrayList.toArray(new os3[0]));
    }
}
