package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class ai2 implements Runnable {
    public final byte a;
    public final hi2 b;

    public ai2(hi2 hi2Var, byte b) {
        this.a = b;
        this.b = hi2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hi2 hi2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = hi2Var.N;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                hi2Var.c.j3.O(true);
                hi2Var.i0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = hi2Var.N;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                hi2Var.c.j3.O(true);
                hi2Var.i0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = hi2Var.N;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                hi2Var.c.j3.O(true);
                hi2Var.i0(true);
                return;
            case 3:
                hi2Var.c.j3.O(true);
                hi2Var.i0(true);
                return;
            default:
                String obj = hi2Var.f.getText().toString();
                String str = hi2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    hi2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        hi2Var.H = null;
                        hi2Var.d.b();
                        hi2Var.c.j3.O(true);
                        return;
                    }
                    v3a v3aVar = hi2Var.d;
                    hi2Var.H = obj;
                    int i = hi2Var.I;
                    hi2Var.I = i + 1;
                    v3aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
