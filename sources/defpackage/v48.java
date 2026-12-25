package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class v48 implements yp3, we, rb9 {
    public final NotificationsCustomSettingsActivity a;

    public v48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity) {
        this.a = notificationsCustomSettingsActivity;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void h(h58 h58Var) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.x.add(0, h58Var);
        notificationsCustomSettingsActivity.y0(true);
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.getClass();
        int i3 = 0;
        long j = ((ps7) arrayList.get(0)).a;
        if (notificationsCustomSettingsActivity.s == 3) {
            ArrayList arrayList2 = notificationsCustomSettingsActivity.w;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (((h58) it.next()).d == j) {
                        it.remove();
                    }
                }
            }
            ArrayList arrayList3 = notificationsCustomSettingsActivity.x;
            if (arrayList3 != null) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    if (((h58) it2.next()).d == j) {
                        it2.remove();
                    }
                }
            }
            ?? obj = new Object();
            obj.d = j;
            obj.e = true;
            Boolean bool = notificationsCustomSettingsActivity.n;
            if (bool != null && bool.booleanValue()) {
                i3 = Integer.MAX_VALUE;
            }
            obj.c = i3;
            ArrayList arrayList4 = notificationsCustomSettingsActivity.x;
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                notificationsCustomSettingsActivity.x = arrayList4;
            }
            arrayList4.add(obj);
            notificationsCustomSettingsActivity.y0(true);
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", j);
        bundle.putBoolean("exception", true);
        sb9 sb9Var = new sb9(bundle, notificationsCustomSettingsActivity.getResourceProvider());
        sb9Var.s = new v48(notificationsCustomSettingsActivity);
        notificationsCustomSettingsActivity.presentFragment(sb9Var, true);
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        SharedPreferences.Editor edit = notificationsCustomSettingsActivity.getNotificationsSettings().edit();
        int size = notificationsCustomSettingsActivity.x.size();
        for (int i2 = 0; i2 < size; i2++) {
            h58 h58Var = (h58) notificationsCustomSettingsActivity.x.get(i2);
            if (notificationsCustomSettingsActivity.s == 3) {
                edit.remove("stories_" + h58Var.d);
            } else {
                edit.remove("notify2_" + h58Var.d).remove("custom_" + h58Var.d);
            }
            notificationsCustomSettingsActivity.getMessagesStorage().J1(h58Var.d, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsCustomSettingsActivity.getMessagesController().W.f(h58Var.d);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
        }
        edit.commit();
        int size2 = notificationsCustomSettingsActivity.x.size();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = notificationsCustomSettingsActivity.x;
            if (i3 < size2) {
                notificationsCustomSettingsActivity.getNotificationsController().c0(((h58) arrayList.get(i3)).d, 0L, false);
                i3++;
            } else {
                arrayList.clear();
                notificationsCustomSettingsActivity.y.clear();
                notificationsCustomSettingsActivity.y0(true);
                notificationsCustomSettingsActivity.getNotificationCenter().k(v28.h0, new Object[0]);
                return;
            }
        }
    }

    @Override
    public final void i() {
    }
}
