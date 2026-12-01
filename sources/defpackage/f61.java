package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f61 implements Parcelable {
    public static final Parcelable.Creator<f61> CREATOR = new kaf((byte) 15);
    public final jj a;

    public f61(jj jjVar) {
        this.a = jjVar;
    }

    public static f61 a(int i) {
        fu3[] values;
        v69 v69Var;
        if (i == -262) {
            v69Var = v69.RS1;
        } else {
            v69[] values2 = v69.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    v69 v69Var2 = values2[i2];
                    if (v69Var2.a == i) {
                        v69Var = v69Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (fu3 fu3Var : fu3.values()) {
                        if (fu3Var.a == i) {
                            v69Var = fu3Var;
                        }
                    }
                    throw new Exception(of4.o(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new f61(v69Var);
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
        return sw6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
