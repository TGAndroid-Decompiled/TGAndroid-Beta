package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class a4a implements ubf {
    public final byte a;
    public final c4a b;

    public a4a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = true;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                b4a b4aVar = (b4a) obj;
                c4aVar.L = null;
                c4aVar.I = b4aVar;
                if (b4aVar == null) {
                    z = false;
                }
                c4aVar.H = z;
                c4aVar.a();
                c4aVar.invalidate();
                bkb bkbVar = c4aVar.b;
                if (bkbVar != null) {
                    bkbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                b4a b4aVar2 = c4aVar.I;
                if (b4aVar2 != null || eVar == null) {
                    switch (b4aVar2.b) {
                        case 0:
                            k2d k2dVar = (k2d) b4aVar2.c;
                            if (k2dVar.id == t9f.h(t9f.w0).e()) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", k2dVar.id);
                                bundle.putBoolean("my_profile", true);
                                eVar.presentFragment(new ProfileActivity(bundle, null));
                                return;
                            }
                            eVar.presentFragment(ProfileActivity.m3(k2dVar.id));
                            return;
                        default:
                            eVar.presentFragment(yv1.ra(-((bxb) b4aVar2.c).id));
                            return;
                    }
                }
                return;
        }
    }
}
