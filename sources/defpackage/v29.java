package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v29 extends d6 {
    public final String a;
    public final z29 b;

    public v29(z29 z29Var, String str) {
        this.b = z29Var;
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
        z29 z29Var = this.b;
        long j = z29Var.h;
        long j2 = z29Var.f;
        String str = this.a;
        if (i == -1) {
            if (!z29Var.n && z29Var.r) {
                i8 = ((e) z29Var).currentAccount;
                SharedPreferences.Editor edit = li7.s1(i8).Z3.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) z29Var).currentAccount;
            SharedPreferences sharedPreferences = li7.s1(i2).Z3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) z29Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) li7.s1(i3).T.f(j2);
            if (z29Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) z29Var).currentAccount;
                    zk7.a0(i7).H1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) z29Var).currentAccount;
                    pw7.n(i4).N(j2);
                    i5 = ((e) z29Var).currentAccount;
                    zk7.a0(i5).H1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) z29Var).currentAccount;
            pw7.n(i6).c0(z29Var.f, z29Var.h, true);
            if (z29Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = xz6.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = xz6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                z29Var.s.b(obj);
            }
        }
        z29Var.finishFragment();
    }
}
