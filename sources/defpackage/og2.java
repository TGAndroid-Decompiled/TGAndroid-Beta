package defpackage;

import android.text.TextUtils;
public final class og2 implements Runnable {
    public final byte a;
    public final vg2 b;

    public og2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                knb knbVar = vg2Var.N;
                knbVar.manage_stories = !knbVar.manage_stories;
                vg2Var.c.j3.O(true);
                vg2Var.f0(true);
                return;
            case 1:
                knb knbVar2 = vg2Var.N;
                knbVar2.transfer_stars = true;
                knbVar2.transfer_and_upgrade_gifts = true;
                knbVar2.change_gift_settings = true;
                knbVar2.sell_gifts = true;
                knbVar2.view_gifts = true;
                vg2Var.c.j3.O(true);
                vg2Var.f0(true);
                return;
            case 2:
                knb knbVar3 = vg2Var.N;
                knbVar3.edit_username = true;
                knbVar3.edit_profile_photo = true;
                knbVar3.edit_bio = true;
                knbVar3.edit_name = true;
                vg2Var.c.j3.O(true);
                vg2Var.f0(true);
                return;
            case 3:
                vg2Var.c.j3.O(true);
                vg2Var.f0(true);
                return;
            default:
                String obj = vg2Var.f.getText().toString();
                String str = vg2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    vg2Var.y = false;
                    if (TextUtils.isEmpty(obj)) {
                        vg2Var.H = null;
                        vg2Var.d.b();
                        vg2Var.c.j3.O(true);
                        return;
                    }
                    sz9 sz9Var = vg2Var.d;
                    vg2Var.H = obj;
                    int i = vg2Var.I;
                    vg2Var.I = i + 1;
                    sz9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                    return;
                }
                return;
        }
    }
}
