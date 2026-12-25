package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class uk2 implements Runnable {
    public final byte a;
    public final bl2 b;

    public uk2(bl2 bl2Var, byte b) {
        this.a = b;
        this.b = bl2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bl2 bl2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = bl2Var.N;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                bl2Var.c.j3.O(true);
                bl2Var.h0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = bl2Var.N;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                bl2Var.c.j3.O(true);
                bl2Var.h0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = bl2Var.N;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                bl2Var.c.j3.O(true);
                bl2Var.h0(true);
                return;
            case 3:
                bl2Var.c.j3.O(true);
                bl2Var.h0(true);
                return;
            default:
                String obj = bl2Var.f.getText().toString();
                String str = bl2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    bl2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        bl2Var.H = null;
                        bl2Var.d.b();
                        bl2Var.c.j3.O(true);
                        return;
                    }
                    wca wcaVar = bl2Var.d;
                    bl2Var.H = obj;
                    int i = bl2Var.I;
                    bl2Var.I = i + 1;
                    wcaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
