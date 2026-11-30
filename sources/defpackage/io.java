package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class io extends c4 {
    public static final Parcelable.Creator<io> CREATOR = h31.b;
    public static final io d;
    public final mq2 a;
    public final boolean b;
    public boolean c;

    static {
        io ioVar = new io(null, false);
        ioVar.c = false;
        d = ioVar;
    }

    public io(mq2 mq2Var, boolean z) {
        this.a = mq2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof io) {
            io ioVar = (io) obj;
            if (nze.a(this.a, ioVar.a) && this.c == ioVar.c && this.b == ioVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return uv6.p("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u2f.s(parcel, r);
    }
}
