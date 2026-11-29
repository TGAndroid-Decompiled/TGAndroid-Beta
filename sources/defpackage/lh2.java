package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;
public final class lh2 implements Runnable {
    public final byte a;
    public final sh2 b;

    public lh2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 0:
                TL_account.TL_businessBotRights tL_businessBotRights = sh2Var.K;
                tL_businessBotRights.manage_stories = !tL_businessBotRights.manage_stories;
                sh2Var.c.g3.O(true);
                sh2Var.a0(true);
                return;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights2 = sh2Var.K;
                tL_businessBotRights2.transfer_stars = true;
                tL_businessBotRights2.transfer_and_upgrade_gifts = true;
                tL_businessBotRights2.change_gift_settings = true;
                tL_businessBotRights2.sell_gifts = true;
                tL_businessBotRights2.view_gifts = true;
                sh2Var.c.g3.O(true);
                sh2Var.a0(true);
                return;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights3 = sh2Var.K;
                tL_businessBotRights3.edit_username = true;
                tL_businessBotRights3.edit_profile_photo = true;
                tL_businessBotRights3.edit_bio = true;
                tL_businessBotRights3.edit_name = true;
                sh2Var.c.g3.O(true);
                sh2Var.a0(true);
                return;
            case 3:
                sh2Var.c.g3.O(true);
                sh2Var.a0(true);
                return;
            default:
                String obj = sh2Var.f.getText().toString();
                String str = sh2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    sh2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        sh2Var.E = null;
                        sh2Var.d.b();
                        sh2Var.c.g3.O(true);
                        return;
                    }
                    ky9 ky9Var = sh2Var.d;
                    sh2Var.E = obj;
                    int i = sh2Var.F;
                    sh2Var.F = i + 1;
                    ky9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
