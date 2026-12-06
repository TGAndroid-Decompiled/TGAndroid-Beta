package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class aw7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public aw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof qsb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((fw7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((qsb) view).b(notificationsCustomSettingsActivity.g0(), fg6.M0(2131748733, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof iub) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((fw7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    iub iubVar = (iub) view;
                    iubVar.c(fg6.M0(2131746773, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, iubVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof iub) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((fw7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    iub iubVar2 = (iub) view;
                    iubVar2.c(fg6.M0(2131747581, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, iubVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
        }
    }
}
