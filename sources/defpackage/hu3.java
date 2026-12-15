package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class hu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<hu3> CREATOR = new p41((byte) 15);
    public final gu3[] a;
    public int b;
    public final String c;
    public final int d;

    public hu3(Parcel parcel) {
        this.c = parcel.readString();
        gu3[] gu3VarArr = (gu3[]) parcel.createTypedArray(gu3.CREATOR);
        String str = pmc.a;
        this.a = gu3VarArr;
        this.d = gu3VarArr.length;
    }

    public final hu3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new hu3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        gu3 gu3Var = (gu3) obj;
        gu3 gu3Var2 = (gu3) obj2;
        UUID uuid = a71.b;
        if (uuid.equals(gu3Var.b)) {
            if (uuid.equals(gu3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return gu3Var.b.compareTo(gu3Var2.b);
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
        if (obj != null && hu3.class == obj.getClass()) {
            hu3 hu3Var = (hu3) obj;
            if (Objects.equals(this.c, hu3Var.c) && Arrays.equals(this.a, hu3Var.a)) {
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

    public hu3(String str, boolean z, gu3... gu3VarArr) {
        this.c = str;
        gu3VarArr = z ? (gu3[]) gu3VarArr.clone() : gu3VarArr;
        this.a = gu3VarArr;
        this.d = gu3VarArr.length;
        Arrays.sort(gu3VarArr, this);
    }

    public hu3(String str, ArrayList arrayList) {
        this(str, false, (gu3[]) arrayList.toArray(new gu3[0]));
    }
}
