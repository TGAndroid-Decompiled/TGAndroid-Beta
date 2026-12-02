package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class iu7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public iu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof wqb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((ou7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((wqb) view).b(notificationsCustomSettingsActivity.g0(), pf6.M0(2131748732, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof osb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((ou7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    osb osbVar = (osb) view;
                    osbVar.c(pf6.M0(2131746812, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, osbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof osb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((ou7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    osb osbVar2 = (osb) view;
                    osbVar2.c(pf6.M0(2131747620, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, osbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
        }
    }
}
