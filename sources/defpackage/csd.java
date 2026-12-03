package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class csd extends c4 {
    public static final Parcelable.Creator<csd> CREATOR = new rrd((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public csd(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof csd) {
            csd csdVar = (csd) obj;
            if (this.a == csdVar.a && this.b == csdVar.b && this.c == csdVar.c) {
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
        return x07.p(sb, this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        v4f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        v4f.s(parcel, r);
    }
}
