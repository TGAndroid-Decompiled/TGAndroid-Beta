package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class vh2 implements Runnable {
    public final byte a;
    public final bi2 b;

    public vh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bi2 bi2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = bi2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                bi2Var.c.g3.O(true);
                bi2Var.a0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = bi2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                bi2Var.c.g3.O(true);
                bi2Var.a0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = bi2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                bi2Var.c.g3.O(true);
                bi2Var.a0(true);
                return;
            case 3:
                bi2Var.c.g3.O(true);
                bi2Var.a0(true);
                return;
            default:
                String obj = bi2Var.f.getText().toString();
                String str = bi2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    bi2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        bi2Var.E = null;
                        bi2Var.d.b();
                        bi2Var.c.g3.O(true);
                        return;
                    }
                    j2a j2aVar = bi2Var.d;
                    bi2Var.E = obj;
                    int i = bi2Var.F;
                    bi2Var.F = i + 1;
                    j2aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
