package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b8e extends c4 {
    public static final Parcelable.Creator<b8e> CREATOR = new q7e((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public b8e(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b8e) {
            b8e b8eVar = (b8e) obj;
            if (this.a == b8eVar.a && this.b == b8eVar.b && this.c == b8eVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectForDebugParcelable[skipPersistentStorage: ");
        sb.append(this.a);
        sb.append(",collectForDebugStartTimeMillis: ");
        sb.append(this.b);
        sb.append(",collectForDebugExpiryTimeMillis: ");
        return jz6.q(sb, this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        nlf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        nlf.s(parcel, r);
    }
}
