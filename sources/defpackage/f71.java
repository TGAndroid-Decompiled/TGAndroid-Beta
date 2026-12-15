package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f71 implements Parcelable {
    public static final Parcelable.Creator<f71> CREATOR = new iff((byte) 15);
    public final ek a;

    public f71(ek ekVar) {
        this.a = ekVar;
    }

    public static f71 a(int i) {
        uv3[] values;
        eb9 eb9Var;
        if (i == -262) {
            eb9Var = eb9.RS1;
        } else {
            eb9[] values2 = eb9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    eb9 eb9Var2 = values2[i2];
                    if (eb9Var2.a == i) {
                        eb9Var = eb9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (uv3 uv3Var : uv3.values()) {
                        if (uv3Var.a == i) {
                            eb9Var = uv3Var;
                        }
                    }
                    throw new Exception(go4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new f71(eb9Var);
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
        return go4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
