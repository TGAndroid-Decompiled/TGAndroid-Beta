package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class cw7 implements ie2 {
    public final long a;
    public final boolean b;
    public final kw7 c;
    public final boolean d;
    public final int e;
    public final ArrayList f;
    public final NotificationsCustomSettingsActivity h;

    public cw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, kw7 kw7Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = kw7Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void a() {
        ata ataVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        kw7 kw7Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(kw7Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(kw7Var.d));
        }
        arrayList2.remove(kw7Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.q0(true);
            notificationsCustomSettingsActivity.e0();
        } else {
            notificationsCustomSettingsActivity.q0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        ataVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        ataVar.x(true);
    }

    public final void b() {
        ata ataVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        kw7 kw7Var = this.c;
        sb.append(kw7Var.d);
        kw7Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + kw7Var.d, 0);
        kw7Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + kw7Var.d, -1);
            if (i2 != -1) {
                kw7Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(kw7Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(kw7Var.d), kw7Var);
            notificationsCustomSettingsActivity.q0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        ataVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        ataVar.x(true);
    }

    @Override
    public final void i() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        boolean p2 = notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null);
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !p2);
        h41.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null), null).j();
        b();
    }

    @Override
    public final void m() {
        long j = this.a;
        if (j != 0) {
            a29 a29Var = new a29(ez6.k(j, "dialog_id"), null);
            a29Var.s = new kt4(this, (byte) 19);
            this.h.presentFragment(a29Var);
        }
    }

    @Override
    public final void o() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = xv7.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = qh7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + p, z2).apply();
        if (h41.a(notificationsCustomSettingsActivity)) {
            h41.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override
    public final void r(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null)) {
                i();
            }
            if (h41.a(notificationsCustomSettingsActivity)) {
                h41.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (h41.a(notificationsCustomSettingsActivity)) {
                h41.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void h() {
    }
}
