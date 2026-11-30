package defpackage;

import android.app.Notification;
import java.util.ArrayList;
public final class mp7 extends aq7 {
    public final byte e;
    public Object f;

    public mp7(byte b) {
        this.e = b;
        switch (b) {
            case 1:
                this.f = new ArrayList();
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(r31 r31Var) {
        switch (this.e) {
            case 0:
                Notification.BigTextStyle bigText = new Notification.BigTextStyle((Notification.Builder) r31Var.c).setBigContentTitle(this.b).bigText((CharSequence) this.f);
                if (this.d) {
                    bigText.setSummaryText(this.c);
                    return;
                }
                return;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) r31Var.c).setBigContentTitle(this.b);
                if (this.d) {
                    bigContentTitle.setSummaryText(this.c);
                }
                ArrayList arrayList = (ArrayList) this.f;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bigContentTitle.addLine((CharSequence) obj);
                }
                return;
        }
    }

    @Override
    public final String c() {
        switch (this.e) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    public final void d(String str) {
        if (str != null) {
            ((ArrayList) this.f).add(rp7.c(str));
        }
    }

    public final void e(String str) {
        this.f = rp7.c(str);
    }

    public final void f(String str) {
        this.b = rp7.c(str);
    }

    public final void g(String str) {
        this.c = rp7.c(str);
        this.d = true;
    }
}
