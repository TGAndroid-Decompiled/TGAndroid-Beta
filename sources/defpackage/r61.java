package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r61 implements Parcelable {
    public static final Parcelable.Creator<r61> CREATOR = new lbf((byte) 15);
    public final rj a;

    public r61(rj rjVar) {
        this.a = rjVar;
    }

    public static r61 a(int i) {
        yu3[] values;
        p79 p79Var;
        if (i == -262) {
            p79Var = p79.RS1;
        } else {
            p79[] values2 = p79.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    p79 p79Var2 = values2[i2];
                    if (p79Var2.a == i) {
                        p79Var = p79Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (yu3 yu3Var : yu3.values()) {
                        if (yu3Var.a == i) {
                            p79Var = yu3Var;
                        }
                    }
                    throw new Exception(jg4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new r61(p79Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof r61) && this.a.a() == ((r61) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jg4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
