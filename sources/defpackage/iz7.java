package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class iz7 implements he2 {
    public final long a;
    public final boolean b;
    public final qz7 c;
    public final boolean d;
    public final int e;
    public final ArrayList f;
    public final NotificationsCustomSettingsActivity h;

    public iz7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, qz7 qz7Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = qz7Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void a() {
        gva gvaVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        qz7 qz7Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(qz7Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(qz7Var.d));
        }
        arrayList2.remove(qz7Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.m0();
        } else {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        gvaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        gvaVar.y(true);
    }

    public final void b() {
        gva gvaVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        qz7 qz7Var = this.c;
        sb.append(qz7Var.d);
        qz7Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + qz7Var.d, 0);
        qz7Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + qz7Var.d, -1);
            if (i2 != -1) {
                qz7Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(qz7Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(qz7Var.d), qz7Var);
            notificationsCustomSettingsActivity.y0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        gvaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        gvaVar.y(true);
    }

    @Override
    public final void p() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        boolean t2 = notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null);
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !t2);
        v41.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null), null).j();
        b();
    }

    @Override
    public final void r() {
        long j = this.a;
        if (j != 0) {
            j59 j59Var = new j59(zt6.k(j, "dialog_id"), null);
            j59Var.s = new cf3(this, (byte) 27);
            this.h.presentFragment(j59Var);
        }
    }

    @Override
    public final void w() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = dz7.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = mk7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + p, z2).apply();
        if (v41.a(notificationsCustomSettingsActivity)) {
            v41.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override
    public final void z(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null)) {
                p();
            }
            if (v41.a(notificationsCustomSettingsActivity)) {
                v41.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (v41.a(notificationsCustomSettingsActivity)) {
                v41.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void n() {
    }
}
