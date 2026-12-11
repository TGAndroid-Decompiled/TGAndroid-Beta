package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class di2 implements Runnable {
    public final byte a;
    public final ki2 b;

    public di2(ki2 ki2Var, byte b) {
        this.a = b;
        this.b = ki2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ki2 ki2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = ki2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                ki2Var.c.h3.O(true);
                ki2Var.b0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = ki2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                ki2Var.c.h3.O(true);
                ki2Var.b0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = ki2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                ki2Var.c.h3.O(true);
                ki2Var.b0(true);
                return;
            case 3:
                ki2Var.c.h3.O(true);
                ki2Var.b0(true);
                return;
            default:
                String obj = ki2Var.f.getText().toString();
                String str = ki2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    ki2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        ki2Var.E = null;
                        ki2Var.d.b();
                        ki2Var.c.h3.O(true);
                        return;
                    }
                    g3a g3aVar = ki2Var.d;
                    ki2Var.E = obj;
                    int i = ki2Var.F;
                    ki2Var.F = i + 1;
                    g3aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
