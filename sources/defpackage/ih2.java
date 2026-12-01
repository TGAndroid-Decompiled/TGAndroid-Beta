package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class ih2 implements Runnable {
    public final byte a;
    public final oh2 b;

    public ih2(oh2 oh2Var, byte b) {
        this.a = b;
        this.b = oh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oh2 oh2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = oh2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                oh2Var.c.g3.O(true);
                oh2Var.a0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = oh2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                oh2Var.c.g3.O(true);
                oh2Var.a0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = oh2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                oh2Var.c.g3.O(true);
                oh2Var.a0(true);
                return;
            case 3:
                oh2Var.c.g3.O(true);
                oh2Var.a0(true);
                return;
            default:
                String obj = oh2Var.f.getText().toString();
                String str = oh2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    oh2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        oh2Var.E = null;
                        oh2Var.d.b();
                        oh2Var.c.g3.O(true);
                        return;
                    }
                    m0a m0aVar = oh2Var.d;
                    oh2Var.E = obj;
                    int i = oh2Var.F;
                    oh2Var.F = i + 1;
                    m0aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
