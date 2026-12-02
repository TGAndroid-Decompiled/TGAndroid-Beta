package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g09 extends d6 {
    public final String a;
    public final j09 b;

    public g09(j09 j09Var, String str) {
        this.b = j09Var;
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
        j09 j09Var = this.b;
        long j = j09Var.h;
        long j2 = j09Var.f;
        String str = this.a;
        if (i == -1) {
            if (!j09Var.n && j09Var.r) {
                i8 = ((e) j09Var).currentAccount;
                SharedPreferences.Editor edit = zg7.s1(i8).X3.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) j09Var).currentAccount;
            SharedPreferences sharedPreferences = zg7.s1(i2).X3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) j09Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) zg7.s1(i3).R.f(j2);
            if (j09Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) j09Var).currentAccount;
                    pj7.a0(i7).G1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) j09Var).currentAccount;
                    fu7.n(i4).N(j2);
                    i5 = ((e) j09Var).currentAccount;
                    pj7.a0(i5).G1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) j09Var).currentAccount;
            fu7.n(i6).c0(j09Var.f, j09Var.h, true);
            if (j09Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = ny6.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = ny6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                j09Var.s.e(obj);
            }
        }
        j09Var.finishFragment();
    }
}
