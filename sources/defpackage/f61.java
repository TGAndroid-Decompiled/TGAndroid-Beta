package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f61 implements Parcelable {
    public static final Parcelable.Creator<f61> CREATOR = new laf((byte) 15);
    public final jj a;

    public f61(jj jjVar) {
        this.a = jjVar;
    }

    public static f61 a(int i) {
        eu3[] values;
        x69 x69Var;
        if (i == -262) {
            x69Var = x69.RS1;
        } else {
            x69[] values2 = x69.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    x69 x69Var2 = values2[i2];
                    if (x69Var2.a == i) {
                        x69Var = x69Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (eu3 eu3Var : eu3.values()) {
                        if (eu3Var.a == i) {
                            x69Var = eu3Var;
                        }
                    }
                    throw new Exception(nf4.o(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new f61(x69Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f61) && this.a.a() == ((f61) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return rw6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
