package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b71 implements Parcelable {
    public static final Parcelable.Creator<b71> CREATOR = new kdi((byte) 15);
    public final tk a;

    public b71(tk tkVar) {
        this.a = tkVar;
    }

    public static b71 a(int i) {
        wu3[] values;
        e79 e79Var;
        if (i == -262) {
            e79Var = e79.RS1;
        } else {
            e79[] values2 = e79.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    e79 e79Var2 = values2[i2];
                    if (e79Var2.a == i) {
                        e79Var = e79Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (wu3 wu3Var : wu3.values()) {
                        if (wu3Var.a == i) {
                            e79Var = wu3Var;
                        }
                    }
                    throw new Exception(of4.q(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new b71(e79Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof b71) && this.a.a() == ((b71) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return zo6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
