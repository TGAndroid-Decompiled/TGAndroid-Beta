package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f09 extends d6 {
    public final String a;
    public final i09 b;

    public f09(i09 i09Var, String str) {
        this.b = i09Var;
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
        i09 i09Var = this.b;
        long j = i09Var.h;
        long j2 = i09Var.f;
        String str = this.a;
        if (i == -1) {
            if (!i09Var.n && i09Var.r) {
                i8 = ((e) i09Var).currentAccount;
                SharedPreferences.Editor edit = yg7.s1(i8).X3.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) i09Var).currentAccount;
            SharedPreferences sharedPreferences = yg7.s1(i2).X3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) i09Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) yg7.s1(i3).R.f(j2);
            if (i09Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) i09Var).currentAccount;
                    oj7.a0(i7).G1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) i09Var).currentAccount;
                    eu7.n(i4).N(j2);
                    i5 = ((e) i09Var).currentAccount;
                    oj7.a0(i5).G1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) i09Var).currentAccount;
            eu7.n(i6).c0(i09Var.f, i09Var.h, true);
            if (i09Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = my6.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = my6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                i09Var.s.e(obj);
            }
        }
        i09Var.finishFragment();
    }
}
