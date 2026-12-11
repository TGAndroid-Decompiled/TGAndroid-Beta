package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c71 implements Parcelable {
    public static final Parcelable.Creator<c71> CREATOR = new qdf((byte) 15);
    public final dk a;

    public c71(dk dkVar) {
        this.a = dkVar;
    }

    public static c71 a(int i) {
        gv3[] values;
        da9 da9Var;
        if (i == -262) {
            da9Var = da9.RS1;
        } else {
            da9[] values2 = da9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    da9 da9Var2 = values2[i2];
                    if (da9Var2.a == i) {
                        da9Var = da9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (gv3 gv3Var : gv3.values()) {
                        if (gv3Var.a == i) {
                            da9Var = gv3Var;
                        }
                    }
                    throw new Exception(ah4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new c71(da9Var);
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
        return ah4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
