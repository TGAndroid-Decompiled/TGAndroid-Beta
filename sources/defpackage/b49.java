package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b49 extends d6 {
    public final String a;
    public final e49 b;

    public b49(e49 e49Var, String str) {
        this.b = e49Var;
        this.a = str;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        e49 e49Var = this.b;
        long j = e49Var.h;
        long j2 = e49Var.f;
        String str = this.a;
        if (i == -1) {
            if (!e49Var.n && e49Var.r) {
                i8 = ((e) e49Var).currentAccount;
                SharedPreferences.Editor edit = lj7.s1(i8).Z3.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) e49Var).currentAccount;
            SharedPreferences sharedPreferences = lj7.s1(i2).Z3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) e49Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) lj7.s1(i3).T.f(j2);
            if (e49Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) e49Var).currentAccount;
                    zl7.a0(i7).J1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) e49Var).currentAccount;
                    px7.n(i4).N(j2);
                    i5 = ((e) e49Var).currentAccount;
                    zl7.a0(i5).J1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) e49Var).currentAccount;
            px7.n(i6).c0(e49Var.f, e49Var.h, true);
            if (e49Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = d37.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = d37.g("notifyuntil_", str, sharedPreferences, 0);
                }
                e49Var.s.b(obj);
            }
        }
        e49Var.finishFragment();
    }
}
