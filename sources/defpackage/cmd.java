package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cmd extends c4 implements Parcelable {
    public static final Parcelable.Creator<cmd> CREATOR = new zgd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public cmd(String str, String str2, String str3) {
        vye.h(str);
        this.a = str;
        vye.h(str2);
        this.b = str2;
        vye.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cmd)) {
            return false;
        }
        cmd cmdVar = (cmd) obj;
        if (this.a.equals(cmdVar.a) && txe.a(cmdVar.b, this.b) && txe.a(cmdVar.c, this.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = this.a;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String trim = str.trim();
        int length = trim.length();
        if (length > 25) {
            trim = trim.substring(0, 10) + "..." + trim.substring(length - 10, length) + "::" + i;
        }
        return b00.k(mqb.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.s(parcel, r);
    }
}
