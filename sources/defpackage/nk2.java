package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class nk2 implements Runnable {
    public final byte a;
    public final uk2 b;

    public nk2(uk2 uk2Var, byte b) {
        this.a = b;
        this.b = uk2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uk2 uk2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = uk2Var.N;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                uk2Var.c.j3.O(true);
                uk2Var.i0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = uk2Var.N;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                uk2Var.c.j3.O(true);
                uk2Var.i0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = uk2Var.N;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                uk2Var.c.j3.O(true);
                uk2Var.i0(true);
                return;
            case 3:
                uk2Var.c.j3.O(true);
                uk2Var.i0(true);
                return;
            default:
                String obj = uk2Var.f.getText().toString();
                String str = uk2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    uk2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        uk2Var.H = null;
                        uk2Var.d.b();
                        uk2Var.c.j3.O(true);
                        return;
                    }
                    oda odaVar = uk2Var.d;
                    uk2Var.H = obj;
                    int i = uk2Var.I;
                    uk2Var.I = i + 1;
                    odaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
