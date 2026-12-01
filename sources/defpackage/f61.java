package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f61 implements Parcelable {
    public static final Parcelable.Creator<f61> CREATOR = new haf((byte) 15);
    public final jj a;

    public f61(jj jjVar) {
        this.a = jjVar;
    }

    public static f61 a(int i) {
        eu3[] values;
        s69 s69Var;
        if (i == -262) {
            s69Var = s69.RS1;
        } else {
            s69[] values2 = s69.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    s69 s69Var2 = values2[i2];
                    if (s69Var2.a == i) {
                        s69Var = s69Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (eu3 eu3Var : eu3.values()) {
                        if (eu3Var.a == i) {
                            s69Var = eu3Var;
                        }
                    }
                    throw new Exception(nf4.o(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new f61(s69Var);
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
