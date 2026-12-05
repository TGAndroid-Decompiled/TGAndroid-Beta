package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o19 extends d6 {
    public final String a;
    public final r19 b;

    public o19(r19 r19Var, String str) {
        this.b = r19Var;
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
        r19 r19Var = this.b;
        long j = r19Var.h;
        long j2 = r19Var.f;
        String str = this.a;
        if (i == -1) {
            if (!r19Var.n && r19Var.r) {
                i8 = ((e) r19Var).currentAccount;
                SharedPreferences.Editor edit = kh7.s1(i8).Z3.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) r19Var).currentAccount;
            SharedPreferences sharedPreferences = kh7.s1(i2).Z3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) r19Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) kh7.s1(i3).T.f(j2);
            if (r19Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) r19Var).currentAccount;
                    ak7.a0(i7).H1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) r19Var).currentAccount;
                    qv7.n(i4).N(j2);
                    i5 = ((e) r19Var).currentAccount;
                    ak7.a0(i5).H1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) r19Var).currentAccount;
            qv7.n(i6).c0(r19Var.f, r19Var.h, true);
            if (r19Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = wx6.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = wx6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                r19Var.s.b(obj);
            }
        }
        r19Var.finishFragment();
    }
}
