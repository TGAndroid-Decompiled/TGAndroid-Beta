package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s61 implements Parcelable {
    public static final Parcelable.Creator<s61> CREATOR = new kbf((byte) 15);
    public final sj a;

    public s61(sj sjVar) {
        this.a = sjVar;
    }

    public static s61 a(int i) {
        zu3[] values;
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
                    for (zu3 zu3Var : zu3.values()) {
                        if (zu3Var.a == i) {
                            p79Var = zu3Var;
                        }
                    }
                    throw new Exception(en4.n(i, "Algorithm with COSE value ", " not supported"));
                }
            }
        }
        return new s61(p79Var);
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
        return en4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
