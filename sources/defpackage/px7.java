package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class px7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public px7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof vub) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((ux7) arrayList.get(i)).h = notificationsCustomSettingsActivity.h0();
                    }
                    ((vub) view).b(notificationsCustomSettingsActivity.h0(), fi6.M0(2131748707, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof nwb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((ux7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    nwb nwbVar = (nwb) view;
                    nwbVar.c(fi6.M0(2131746740, "PopupNotification"), notificationsCustomSettingsActivity.i0(), true, nwbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof nwb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((ux7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.j0();
                    }
                    nwb nwbVar2 = (nwb) view;
                    nwbVar2.c(fi6.M0(2131747548, "NotificationsImportance"), notificationsCustomSettingsActivity.j0(), true, nwbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
        }
    }
}
