package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u51 implements Parcelable {
    public static final Parcelable.Creator<u51> CREATOR = new i9f((byte) 15);
    public final kj a;

    public u51(kj kjVar) {
        this.a = kjVar;
    }

    public static u51 a(int i) {
        kt3[] values;
        t59 t59Var;
        if (i == -262) {
            t59Var = t59.RS1;
        } else {
            t59[] values2 = t59.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    t59 t59Var2 = values2[i2];
                    if (t59Var2.a == i) {
                        t59Var = t59Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (kt3 kt3Var : kt3.values()) {
                        if (kt3Var.a == i) {
                            t59Var = kt3Var;
                        }
                    }
                    throw new Exception(se4.o(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new u51(t59Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof u51) && this.a.a() == ((u51) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return uv6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
