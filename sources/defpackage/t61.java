package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class t61 implements Parcelable {
    public static final Parcelable.Creator<t61> CREATOR = new c8f((byte) 15);
    public final kk a;

    public t61(kk kkVar) {
        this.a = kkVar;
    }

    public static t61 a(int i) {
        fu3[] values;
        u49 u49Var;
        if (i == -262) {
            u49Var = u49.RS1;
        } else {
            u49[] values2 = u49.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    u49 u49Var2 = values2[i2];
                    if (u49Var2.a == i) {
                        u49Var = u49Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (fu3 fu3Var : fu3.values()) {
                        if (fu3Var.a == i) {
                            u49Var = fu3Var;
                        }
                    }
                    throw new Exception(te4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new t61(u49Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof t61) && this.a.a() == ((t61) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return te4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
