package defpackage;

import android.app.Notification;
import android.os.Parcel;
public final class mr7 {
    public final String a;
    public final int b;
    public final String c;
    public final Notification d;

    public mr7(String str, int i, String str2, Notification notification) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = notification;
    }

    public final void a(cn5 cn5Var) {
        String str = this.a;
        int i = this.b;
        String str2 = this.c;
        an5 an5Var = (an5) cn5Var;
        an5Var.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(cn5.g);
            obtain.writeString(str);
            obtain.writeInt(i);
            obtain.writeString(str2);
            Notification notification = this.d;
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            an5Var.a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.a);
        sb.append(", id:");
        sb.append(this.b);
        sb.append(", tag:");
        return b00.k(sb, this.c, "]");
    }
}
