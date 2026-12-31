package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
public final class jqg extends e4 {
    public static final Parcelable.Creator<jqg> CREATOR = new bng((byte) 24);
    public final dsg a;
    public final int b;
    public final int c;
    public final int d;

    public jqg(dsg dsgVar, int i, int i2, int i3) {
        this.a = dsgVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(nh1 nh1Var) {
        dsg dsgVar = this.a;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Log.w("ChannelEventParcelable", "Unknown type: " + i);
                        return;
                    }
                    nh1Var.d(dsgVar);
                    return;
                }
                nh1Var.c(dsgVar);
                return;
            }
            nh1Var.b(dsgVar);
            return;
        }
        nh1Var.a(dsgVar);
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
        StringBuilder o = loa.o("ChannelEventParcelable[, channel=", valueOf, ", type=", str, ", closeReason=");
        o.append(str2);
        o.append(", appErrorCode=");
        o.append(this.d);
        o.append("]");
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        o8i.s(parcel, r);
    }
}
