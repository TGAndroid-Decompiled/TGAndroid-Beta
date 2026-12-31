package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cy9 implements yjf {
    public final byte a;
    public final ey9 b;

    public cy9(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = true;
        ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                dy9 dy9Var = (dy9) obj;
                ey9Var.L = null;
                ey9Var.I = dy9Var;
                if (dy9Var == null) {
                    z = false;
                }
                ey9Var.H = z;
                ey9Var.a();
                ey9Var.invalidate();
                xcb xcbVar = ey9Var.b;
                if (xcbVar != null) {
                    xcbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                dy9 dy9Var2 = ey9Var.I;
                if (dy9Var2 != null || eVar == null) {
                    switch (dy9Var2.b) {
                        case 0:
                            s8d s8dVar = (s8d) dy9Var2.c;
                            if (s8dVar.id == zhf.h(zhf.w0).e()) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", s8dVar.id);
                                bundle.putBoolean("my_profile", true);
                                eVar.presentFragment(new ProfileActivity(bundle, null));
                                return;
                            }
                            eVar.presentFragment(ProfileActivity.m3(s8dVar.id));
                            return;
                        default:
                            eVar.presentFragment(wu1.ra(-((iqb) dy9Var2.c).id));
                            return;
                    }
                }
                return;
        }
    }
}
