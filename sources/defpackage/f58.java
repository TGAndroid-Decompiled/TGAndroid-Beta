package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class f58 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public f58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof nod) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((l58) arrayList.get(i)).h = notificationsCustomSettingsActivity.o0();
                    }
                    ((nod) view).b(notificationsCustomSettingsActivity.o0(), qo6.M0(2131748628, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (view instanceof fqd) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((l58) arrayList2.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    fqd fqdVar = (fqd) view;
                    fqdVar.c(qo6.M0(2131746662, "PopupNotification"), notificationsCustomSettingsActivity.p0(), true, fqdVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (view instanceof fqd) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((l58) arrayList3.get(i)).f = notificationsCustomSettingsActivity.q0();
                    }
                    fqd fqdVar2 = (fqd) view;
                    fqdVar2.c(qo6.M0(2131747471, "NotificationsImportance"), notificationsCustomSettingsActivity.q0(), true, fqdVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
        }
    }
}
