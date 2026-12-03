package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h09 extends d6 {
    public final String a;
    public final k09 b;

    public h09(k09 k09Var, String str) {
        this.b = k09Var;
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
        k09 k09Var = this.b;
        long j = k09Var.h;
        long j2 = k09Var.f;
        String str = this.a;
        if (i == -1) {
            if (!k09Var.n && k09Var.r) {
                i8 = ((e) k09Var).currentAccount;
                SharedPreferences.Editor edit = ah7.s1(i8).Z3.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) k09Var).currentAccount;
            SharedPreferences sharedPreferences = ah7.s1(i2).Z3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) k09Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) ah7.s1(i3).T.f(j2);
            if (k09Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) k09Var).currentAccount;
                    pj7.a0(i7).H1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) k09Var).currentAccount;
                    fu7.n(i4).N(j2);
                    i5 = ((e) k09Var).currentAccount;
                    pj7.a0(i5).H1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) k09Var).currentAccount;
            fu7.n(i6).c0(k09Var.f, k09Var.h, true);
            if (k09Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = x07.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = x07.g("notifyuntil_", str, sharedPreferences, 0);
                }
                k09Var.s.e(obj);
            }
        }
        k09Var.finishFragment();
    }
}
