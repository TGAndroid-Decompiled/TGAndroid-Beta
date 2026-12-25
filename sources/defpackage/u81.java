package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u81 implements Parcelable {
    public static final Parcelable.Creator<u81> CREATOR = new grf((byte) 15);
    public final fl a;

    public u81(fl flVar) {
        this.a = flVar;
    }

    public static u81 a(int i) {
        qz3[] values;
        zi9 zi9Var;
        if (i == -262) {
            zi9Var = zi9.RS1;
        } else {
            zi9[] values2 = zi9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    zi9 zi9Var2 = values2[i2];
                    if (zi9Var2.a == i) {
                        zi9Var = zi9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (qz3 qz3Var : qz3.values()) {
                        if (qz3Var.a == i) {
                            zi9Var = qz3Var;
                        }
                    }
                    throw new Exception(pl4.p(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new u81(zi9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof u81) && this.a.a() == ((u81) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jz6.n("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
