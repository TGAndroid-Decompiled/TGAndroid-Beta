package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u51 implements Parcelable {
    public static final Parcelable.Creator<u51> CREATOR = new q7f((byte) 15);
    public final jj a;

    public u51(jj jjVar) {
        this.a = jjVar;
    }

    public static u51 a(int i) {
        gt3[] values;
        n49 n49Var;
        if (i == -262) {
            n49Var = n49.RS1;
        } else {
            n49[] values2 = n49.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    n49 n49Var2 = values2[i2];
                    if (n49Var2.a == i) {
                        n49Var = n49Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (gt3 gt3Var : gt3.values()) {
                        if (gt3Var.a == i) {
                            n49Var = gt3Var;
                        }
                    }
                    throw new Exception(me4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new u51(n49Var);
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
        return me4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
