package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lz8 extends d6 {
    public final String a;
    public final oz8 b;

    public lz8(oz8 oz8Var, String str) {
        this.b = oz8Var;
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
        oz8 oz8Var = this.b;
        long j = oz8Var.h;
        long j2 = oz8Var.f;
        String str = this.a;
        if (i == -1) {
            if (!oz8Var.n && oz8Var.r) {
                i8 = ((e) oz8Var).currentAccount;
                SharedPreferences.Editor edit = fg7.s1(i8).X3.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) oz8Var).currentAccount;
            SharedPreferences sharedPreferences = fg7.s1(i2).X3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) oz8Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) fg7.s1(i3).R.f(j2);
            if (oz8Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) oz8Var).currentAccount;
                    ui7.a0(i7).G1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) oz8Var).currentAccount;
                    lt7.n(i4).N(j2);
                    i5 = ((e) oz8Var).currentAccount;
                    ui7.a0(i5).G1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) oz8Var).currentAccount;
            lt7.n(i6).c0(oz8Var.f, oz8Var.h, true);
            if (oz8Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = rw6.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = rw6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                oz8Var.s.e(obj);
            }
        }
        oz8Var.finishFragment();
    }
}
