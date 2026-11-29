package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class qr7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public qr7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = view;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        View view = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = notificationsCustomSettingsActivity.J;
                if (view instanceof znb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((wr7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((znb) view).b(notificationsCustomSettingsActivity.g0(), nd6.M0(2131748711, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof rpb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((wr7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    rpb rpbVar = (rpb) view;
                    rpbVar.c(nd6.M0(2131746793, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, rpbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof rpb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((wr7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    rpb rpbVar2 = (rpb) view;
                    rpbVar2.c(nd6.M0(2131747601, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, rpbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
        }
    }
}
