package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class q81 implements Parcelable {
    public static final Parcelable.Creator<q81> CREATOR = new vbh((byte) 15);
    public final el a;

    public q81(el elVar) {
        this.a = elVar;
    }

    public static q81 a(int i) {
        mz3[] values;
        uj9 uj9Var;
        if (i == -262) {
            uj9Var = uj9.RS1;
        } else {
            uj9[] values2 = uj9.values();
            int length = values2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    uj9 uj9Var2 = values2[i2];
                    if (uj9Var2.a == i) {
                        uj9Var = uj9Var2;
                        break;
                    }
                    i2++;
                } else {
                    for (mz3 mz3Var : mz3.values()) {
                        if (mz3Var.a == i) {
                            uj9Var = mz3Var;
                        }
                    }
                    throw new Exception(kl4.p(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new q81(uj9Var);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof q81) && this.a.a() == ((q81) obj).a.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return qz6.n("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
