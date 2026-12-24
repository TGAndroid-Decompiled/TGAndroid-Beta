package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k9e extends c4 {
    public static final Parcelable.Creator<k9e> CREATOR = new z8e((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public k9e(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k9e) {
            k9e k9eVar = (k9e) obj;
            if (this.a == k9eVar.a && this.b == k9eVar.b && this.c == k9eVar.c) {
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
        return yz6.p(sb, this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        umf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        umf.s(parcel, r);
    }
}
