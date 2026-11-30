package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class og2 implements Runnable {
    public final byte a;
    public final vg2 b;

    public og2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = vg2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                vg2Var.c.g3.O(true);
                vg2Var.Y(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = vg2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                vg2Var.c.g3.O(true);
                vg2Var.Y(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = vg2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                vg2Var.c.g3.O(true);
                vg2Var.Y(true);
                return;
            case 3:
                vg2Var.c.g3.O(true);
                vg2Var.Y(true);
                return;
            default:
                String obj = vg2Var.f.getText().toString();
                String str = vg2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    vg2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        vg2Var.E = null;
                        vg2Var.d.b();
                        vg2Var.c.g3.O(true);
                        return;
                    }
                    cy9 cy9Var = vg2Var.d;
                    vg2Var.E = obj;
                    int i = vg2Var.F;
                    vg2Var.F = i + 1;
                    cy9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
