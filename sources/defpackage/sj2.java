package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class sj2 implements Runnable {
    public final byte a;
    public final zj2 b;

    public sj2(zj2 zj2Var, byte b) {
        this.a = b;
        this.b = zj2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zj2 zj2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = zj2Var.N;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                zj2Var.c.k3.O(true);
                zj2Var.h0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = zj2Var.N;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                zj2Var.c.k3.O(true);
                zj2Var.h0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = zj2Var.N;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                zj2Var.c.k3.O(true);
                zj2Var.h0(true);
                return;
            case 3:
                zj2Var.c.k3.O(true);
                zj2Var.h0(true);
                return;
            default:
                String obj = zj2Var.f.getText().toString();
                String str = zj2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    zj2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        zj2Var.H = null;
                        zj2Var.d.b();
                        zj2Var.c.k3.O(true);
                        return;
                    }
                    ica icaVar = zj2Var.d;
                    zj2Var.H = obj;
                    int i = zj2Var.I;
                    zj2Var.I = i + 1;
                    icaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
