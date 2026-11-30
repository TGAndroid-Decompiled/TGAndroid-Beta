package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class rr3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<rr3> CREATOR = new h31((byte) 15);
    public final qr3[] a;
    public int b;
    public final String c;
    public final int d;

    public rr3(Parcel parcel) {
        this.c = parcel.readString();
        qr3[] qr3VarArr = (qr3[]) parcel.createTypedArray(qr3.CREATOR);
        String str = xec.a;
        this.a = qr3VarArr;
        this.d = qr3VarArr.length;
    }

    public final rr3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new rr3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        qr3 qr3Var = (qr3) obj;
        qr3 qr3Var2 = (qr3) obj2;
        UUID uuid = p51.b;
        if (uuid.equals(qr3Var.b)) {
            if (uuid.equals(qr3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return qr3Var.b.compareTo(qr3Var2.b);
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
        if (obj != null && rr3.class == obj.getClass()) {
            rr3 rr3Var = (rr3) obj;
            if (Objects.equals(this.c, rr3Var.c) && Arrays.equals(this.a, rr3Var.a)) {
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

    public rr3(String str, boolean z, qr3... qr3VarArr) {
        this.c = str;
        qr3VarArr = z ? (qr3[]) qr3VarArr.clone() : qr3VarArr;
        this.a = qr3VarArr;
        this.d = qr3VarArr.length;
        Arrays.sort(qr3VarArr, this);
    }

    public rr3(String str, ArrayList arrayList) {
        this(str, false, (qr3[]) arrayList.toArray(new qr3[0]));
    }
}
