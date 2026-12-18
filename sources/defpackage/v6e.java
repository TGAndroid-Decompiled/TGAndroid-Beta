package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v6e extends c4 {
    public static final Parcelable.Creator<v6e> CREATOR = new k6e((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public v6e(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v6e) {
            v6e v6eVar = (v6e) obj;
            if (this.a == v6eVar.a && this.b == v6eVar.b && this.c == v6eVar.c) {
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
        return ny6.p(sb, this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        hkf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        hkf.s(parcel, r);
    }
}
