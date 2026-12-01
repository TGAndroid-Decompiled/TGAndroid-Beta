package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class ot7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public ot7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof ypb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((ut7) arrayList.get(i)).h = notificationsCustomSettingsActivity.f0();
                    }
                    ((ypb) view).b(notificationsCustomSettingsActivity.f0(), ue6.M0(2131748735, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.p0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof qrb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((ut7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.g0();
                    }
                    qrb qrbVar = (qrb) view;
                    qrbVar.c(ue6.M0(2131746817, "PopupNotification"), notificationsCustomSettingsActivity.g0(), true, qrbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.p0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof qrb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((ut7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    qrb qrbVar2 = (qrb) view;
                    qrbVar2.c(ue6.M0(2131747625, "NotificationsImportance"), notificationsCustomSettingsActivity.h0(), true, qrbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.p0(true);
                return;
        }
    }
}
