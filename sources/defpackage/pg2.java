package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class pg2 implements Runnable {
    public final byte a;
    public final wg2 b;

    public pg2(wg2 wg2Var, byte b) {
        this.a = b;
        this.b = wg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wg2 wg2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = wg2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                wg2Var.c.g3.O(true);
                wg2Var.Z(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = wg2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                wg2Var.c.g3.O(true);
                wg2Var.Z(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = wg2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                wg2Var.c.g3.O(true);
                wg2Var.Z(true);
                return;
            case 3:
                wg2Var.c.g3.O(true);
                wg2Var.Z(true);
                return;
            default:
                String obj = wg2Var.f.getText().toString();
                String str = wg2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    wg2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        wg2Var.E = null;
                        wg2Var.d.b();
                        wg2Var.c.g3.O(true);
                        return;
                    }
                    jz9 jz9Var = wg2Var.d;
                    wg2Var.E = obj;
                    int i = wg2Var.F;
                    wg2Var.F = i + 1;
                    jz9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
