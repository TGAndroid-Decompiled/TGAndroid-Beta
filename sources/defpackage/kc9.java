package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kc9 extends d6 {
    public final String a;
    public final nc9 b;

    public kc9(nc9 nc9Var, String str) {
        this.b = nc9Var;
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
        nc9 nc9Var = this.b;
        long j = nc9Var.h;
        long j2 = nc9Var.f;
        String str = this.a;
        if (i == -1) {
            if (!nc9Var.n && nc9Var.r) {
                i8 = ((e) nc9Var).currentAccount;
                SharedPreferences.Editor edit = kq7.w1(i8).c4.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) nc9Var).currentAccount;
            SharedPreferences sharedPreferences = kq7.w1(i2).c4;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) nc9Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) kq7.w1(i3).W.f(j2);
            if (nc9Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) nc9Var).currentAccount;
                    at7.b0(i7).K1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) nc9Var).currentAccount;
                    c58.n(i4).N(j2);
                    i5 = ((e) nc9Var).currentAccount;
                    at7.b0(i5).K1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) nc9Var).currentAccount;
            c58.n(i6).c0(nc9Var.f, nc9Var.h, true);
            if (nc9Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = qz6.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = qz6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                nc9Var.s.i(obj);
            }
        }
        nc9Var.finishFragment();
    }
}
