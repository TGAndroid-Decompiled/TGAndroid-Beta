package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tmg extends c4 {
    public static final Parcelable.Creator<tmg> CREATOR = new img((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public tmg(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tmg) {
            tmg tmgVar = (tmg) obj;
            if (this.a == tmgVar.a && this.b == tmgVar.b && this.c == tmgVar.c) {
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
        return zt6.r(sb, this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        n0i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        n0i.s(parcel, r);
    }
}
