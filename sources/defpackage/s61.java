package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s61 implements Parcelable {
    public static final Parcelable.Creator<s61> CREATOR = new zcf((byte) 15);
    public final sj a;

    public s61(sj sjVar) {
        this.a = sjVar;
    }

    public static s61 a(int i) {
        av3[] values;
        y89 y89Var;
        if (i == -262) {
            y89Var = y89.RS1;
        } else {
            y89[] values2 = y89.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    y89 y89Var2 = values2[i2];
                    if (y89Var2.a == i) {
                        y89Var = y89Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (av3 av3Var : av3.values()) {
                        if (av3Var.a == i) {
                            y89Var = av3Var;
                        }
                    }
                    throw new Exception(tg4.o(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new s61(y89Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof s61) && this.a.a() == ((s61) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return wx6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
