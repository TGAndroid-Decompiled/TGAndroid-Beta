package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class gz7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public gz7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof vie) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((lz7) arrayList.get(i)).h = notificationsCustomSettingsActivity.o0();
                    }
                    ((vie) view).b(notificationsCustomSettingsActivity.o0(), fj6.M0(2131748625, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (view instanceof nke) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((lz7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    nke nkeVar = (nke) view;
                    nkeVar.c(fj6.M0(2131746629, "PopupNotification"), notificationsCustomSettingsActivity.p0(), true, nkeVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (view instanceof nke) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((lz7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.q0();
                    }
                    nke nkeVar2 = (nke) view;
                    nkeVar2.c(fj6.M0(2131747438, "NotificationsImportance"), notificationsCustomSettingsActivity.q0(), true, nkeVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
        }
    }
}
