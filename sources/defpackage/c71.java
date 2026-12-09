package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c71 implements Parcelable {
    public static final Parcelable.Creator<c71> CREATOR = new ydf((byte) 15);
    public final ek a;

    public c71(ek ekVar) {
        this.a = ekVar;
    }

    public static c71 a(int i) {
        iv3[] values;
        ma9 ma9Var;
        if (i == -262) {
            ma9Var = ma9.RS1;
        } else {
            ma9[] values2 = ma9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    ma9 ma9Var2 = values2[i2];
                    if (ma9Var2.a == i) {
                        ma9Var = ma9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (iv3 iv3Var : iv3.values()) {
                        if (iv3Var.a == i) {
                            ma9Var = iv3Var;
                        }
                    }
                    throw new Exception(bh4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new c71(ma9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof c71) && this.a.a() == ((c71) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return bh4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
