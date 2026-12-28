package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class ay7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public ay7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                ArrayList arrayList = notificationsCustomSettingsActivity.M;
                if (view instanceof zfe) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((fy7) arrayList.get(i)).h = notificationsCustomSettingsActivity.o0();
                    }
                    ((zfe) view).b(notificationsCustomSettingsActivity.o0(), ki6.M0(2131748628, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (view instanceof rhe) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((fy7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    rhe rheVar = (rhe) view;
                    rheVar.c(ki6.M0(2131746662, "PopupNotification"), notificationsCustomSettingsActivity.p0(), true, rheVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (view instanceof rhe) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((fy7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.q0();
                    }
                    rhe rheVar2 = (rhe) view;
                    rheVar2.c(ki6.M0(2131747471, "NotificationsImportance"), notificationsCustomSettingsActivity.q0(), true, rheVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
        }
    }
}
