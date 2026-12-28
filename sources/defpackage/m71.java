package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m71 implements Parcelable {
    public static final Parcelable.Creator<m71> CREATOR = new d2i((byte) 15);
    public final rk a;

    public m71(rk rkVar) {
        this.a = rkVar;
    }

    public static m71 a(int i) {
        lw3[] values;
        ta9 ta9Var;
        if (i == -262) {
            ta9Var = ta9.RS1;
        } else {
            ta9[] values2 = ta9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    ta9 ta9Var2 = values2[i2];
                    if (ta9Var2.a == i) {
                        ta9Var = ta9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (lw3 lw3Var : lw3.values()) {
                        if (lw3Var.a == i) {
                            ta9Var = lw3Var;
                        }
                    }
                    throw new Exception(rh4.p(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new m71(ta9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof m71) && this.a.a() == ((m71) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ss6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
