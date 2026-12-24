package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class m58 implements xg2 {
    public final long a;
    public final boolean b;
    public final v58 c;
    public final boolean d;
    public final int e;
    public final ArrayList f;
    public final NotificationsCustomSettingsActivity h;

    public m58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, v58 v58Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = v58Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void b() {
        v4b v4bVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        v58 v58Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(v58Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(v58Var.d));
        }
        arrayList2.remove(v58Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.l0();
        } else {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        v4bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        v4bVar.y(true);
    }

    public final void c() {
        v4b v4bVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().s2(this.a, 0L, null) != this.b) {
            b();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        v58 v58Var = this.c;
        sb.append(v58Var.d);
        v58Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + v58Var.d, 0);
        v58Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + v58Var.d, -1);
            if (i2 != -1) {
                v58Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(v58Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(v58Var.d), v58Var);
            notificationsCustomSettingsActivity.y0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        v4bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        v4bVar.y(true);
    }

    @Override
    public final void q() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        boolean s2 = notificationsCustomSettingsActivity.getMessagesController().s2(this.a, 0L, null);
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !s2);
        d61.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().s2(this.a, 0L, null), null).j();
        c();
    }

    @Override
    public final void r() {
        long j = this.a;
        if (j != 0) {
            rc9 rc9Var = new rc9(yz6.i(j, "dialog_id"), null);
            rc9Var.s = new oo4(this, (byte) 22);
            this.h.presentFragment(rc9Var);
        }
    }

    @Override
    public final void w() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = h58.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = pq7.v1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + p, z2).apply();
        if (d61.a(notificationsCustomSettingsActivity)) {
            d61.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override
    public final void x(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().s2(this.a, 0L, null)) {
                q();
            }
            if (d61.a(notificationsCustomSettingsActivity)) {
                d61.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (d61.a(notificationsCustomSettingsActivity)) {
                d61.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        c();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void dismiss() {
    }
}
