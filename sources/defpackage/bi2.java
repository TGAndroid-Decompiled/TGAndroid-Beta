package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class bi2 implements Runnable {
    public final byte a;
    public final ii2 b;

    public bi2(ii2 ii2Var, byte b) {
        this.a = b;
        this.b = ii2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ii2 ii2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = ii2Var.N;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                ii2Var.c.j3.O(true);
                ii2Var.i0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = ii2Var.N;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                ii2Var.c.j3.O(true);
                ii2Var.i0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = ii2Var.N;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                ii2Var.c.j3.O(true);
                ii2Var.i0(true);
                return;
            case 3:
                ii2Var.c.j3.O(true);
                ii2Var.i0(true);
                return;
            default:
                String obj = ii2Var.f.getText().toString();
                String str = ii2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    ii2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        ii2Var.H = null;
                        ii2Var.d.b();
                        ii2Var.c.j3.O(true);
                        return;
                    }
                    q5a q5aVar = ii2Var.d;
                    ii2Var.H = obj;
                    int i = ii2Var.I;
                    ii2Var.I = i + 1;
                    q5aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
