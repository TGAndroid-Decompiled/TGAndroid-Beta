package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f71 implements Parcelable {
    public static final Parcelable.Creator<f71> CREATOR = new wff((byte) 15);
    public final ek a;

    public f71(ek ekVar) {
        this.a = ekVar;
    }

    public static f71 a(int i) {
        xv3[] values;
        kb9 kb9Var;
        if (i == -262) {
            kb9Var = kb9.RS1;
        } else {
            kb9[] values2 = kb9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    kb9 kb9Var2 = values2[i2];
                    if (kb9Var2.a == i) {
                        kb9Var = kb9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (xv3 xv3Var : xv3.values()) {
                        if (xv3Var.a == i) {
                            kb9Var = xv3Var;
                        }
                    }
                    throw new Exception(jo4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new f71(kb9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f71) && this.a.a() == ((f71) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jo4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
