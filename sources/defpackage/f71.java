package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f71 implements Parcelable {
    public static final Parcelable.Creator<f71> CREATOR = new sff((byte) 15);
    public final ek a;

    public f71(ek ekVar) {
        this.a = ekVar;
    }

    public static f71 a(int i) {
        wv3[] values;
        hb9 hb9Var;
        if (i == -262) {
            hb9Var = hb9.RS1;
        } else {
            hb9[] values2 = hb9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    hb9 hb9Var2 = values2[i2];
                    if (hb9Var2.a == i) {
                        hb9Var = hb9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (wv3 wv3Var : wv3.values()) {
                        if (wv3Var.a == i) {
                            hb9Var = wv3Var;
                        }
                    }
                    throw new Exception(io4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new f71(hb9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f71) && this.a.a() == ((f71) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return io4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
