package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class ai2 implements Runnable {
    public final byte a;
    public final gi2 b;

    public ai2(gi2 gi2Var, byte b) {
        this.a = b;
        this.b = gi2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gi2 gi2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = gi2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                gi2Var.c.h3.O(true);
                gi2Var.a0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = gi2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                gi2Var.c.h3.O(true);
                gi2Var.a0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = gi2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                gi2Var.c.h3.O(true);
                gi2Var.a0(true);
                return;
            case 3:
                gi2Var.c.h3.O(true);
                gi2Var.a0(true);
                return;
            default:
                String obj = gi2Var.f.getText().toString();
                String str = gi2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    gi2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        gi2Var.E = null;
                        gi2Var.d.b();
                        gi2Var.c.h3.O(true);
                        return;
                    }
                    u2a u2aVar = gi2Var.d;
                    gi2Var.E = obj;
                    int i = gi2Var.F;
                    gi2Var.F = i + 1;
                    u2aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
