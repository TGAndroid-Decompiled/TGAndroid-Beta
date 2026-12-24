package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c71 implements Parcelable {
    public static final Parcelable.Creator<c71> CREATOR = new fjf((byte) 15);
    public final ek a;

    public c71(ek ekVar) {
        this.a = ekVar;
    }

    public static c71 a(int i) {
        yv3[] values;
        gd9 gd9Var;
        if (i == -262) {
            gd9Var = gd9.RS1;
        } else {
            gd9[] values2 = gd9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    gd9 gd9Var2 = values2[i2];
                    if (gd9Var2.a == i) {
                        gd9Var = gd9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (yv3 yv3Var : yv3.values()) {
                        if (yv3Var.a == i) {
                            gd9Var = yv3Var;
                        }
                    }
                    throw new Exception(ho4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new c71(gd9Var);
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
        return ho4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
