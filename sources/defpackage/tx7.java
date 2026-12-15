package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class tx7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public tx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof evb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((yx7) arrayList.get(i)).h = notificationsCustomSettingsActivity.h0();
                    }
                    ((evb) view).b(notificationsCustomSettingsActivity.h0(), ii6.M0(2131748707, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof wwb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((yx7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    wwb wwbVar = (wwb) view;
                    wwbVar.c(ii6.M0(2131746740, "PopupNotification"), notificationsCustomSettingsActivity.i0(), true, wwbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof wwb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((yx7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.j0();
                    }
                    wwb wwbVar2 = (wwb) view;
                    wwbVar2.c(ii6.M0(2131747548, "NotificationsImportance"), notificationsCustomSettingsActivity.j0(), true, wwbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
        }
    }
}
