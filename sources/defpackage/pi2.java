package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class pi2 implements Runnable {
    public final byte a;
    public final wi2 b;

    public pi2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wi2 wi2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = wi2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                wi2Var.c.h3.O(true);
                wi2Var.b0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                wi2Var.c.h3.O(true);
                wi2Var.b0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                wi2Var.c.h3.O(true);
                wi2Var.b0(true);
                return;
            case 3:
                wi2Var.c.h3.O(true);
                wi2Var.b0(true);
                return;
            default:
                String obj = wi2Var.f.getText().toString();
                String str = wi2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    wi2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        wi2Var.E = null;
                        wi2Var.d.b();
                        wi2Var.c.h3.O(true);
                        return;
                    }
                    s4a s4aVar = wi2Var.d;
                    wi2Var.E = obj;
                    int i = wi2Var.F;
                    wi2Var.F = i + 1;
                    s4aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
