package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
public final class m5e extends c4 {
    public static final Parcelable.Creator<m5e> CREATOR = new d2e((byte) 24);
    public final f7e a;
    public final int b;
    public final int c;
    public final int d;

    public m5e(f7e f7eVar, int i, int i2, int i3) {
        this.a = f7eVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(sj1 sj1Var) {
        f7e f7eVar = this.a;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Log.w("ChannelEventParcelable", "Unknown type: " + i);
                        return;
                    }
                    sj1Var.d(f7eVar);
                    return;
                }
                sj1Var.c(f7eVar);
                return;
            }
            sj1Var.b(f7eVar);
            return;
        }
        sj1Var.a(f7eVar);
    }

    public final String toString() {
        String str;
        String str2;
        String valueOf = String.valueOf(this.a);
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = Integer.toString(i);
                    } else {
                        str = "OUTPUT_CLOSED";
                    }
                } else {
                    str = "INPUT_CLOSED";
                }
            } else {
                str = "CHANNEL_CLOSED";
            }
        } else {
            str = "CHANNEL_OPENED";
        }
        int i2 = this.c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        str2 = Integer.toString(i2);
                    } else {
                        str2 = "CLOSE_REASON_LOCAL_CLOSE";
                    }
                } else {
                    str2 = "CLOSE_REASON_REMOTE_CLOSE";
                }
            } else {
                str2 = "CLOSE_REASON_DISCONNECTED";
            }
        } else {
            str2 = "CLOSE_REASON_NORMAL";
        }
        StringBuilder l = xyb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", str, ", closeReason=");
        l.append(str2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        umf.s(parcel, r);
    }
}
