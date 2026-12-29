package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n71 implements Parcelable {
    public static final Parcelable.Creator<n71> CREATOR = new w5i((byte) 15);
    public final rk a;

    public n71(rk rkVar) {
        this.a = rkVar;
    }

    public static n71 a(int i) {
        mw3[] values;
        mc9 mc9Var;
        if (i == -262) {
            mc9Var = mc9.RS1;
        } else {
            mc9[] values2 = mc9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    mc9 mc9Var2 = values2[i2];
                    if (mc9Var2.a == i) {
                        mc9Var = mc9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (mw3 mw3Var : mw3.values()) {
                        if (mw3Var.a == i) {
                            mc9Var = mw3Var;
                        }
                    }
                    throw new Exception(sh4.p(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new n71(mc9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof n71) && this.a.a() == ((n71) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return zt6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
