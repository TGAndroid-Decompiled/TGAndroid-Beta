package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class f2a implements d8f {
    public final byte a;
    public final h2a b;

    public f2a(h2a h2aVar, byte b) {
        this.a = b;
        this.b = h2aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = true;
        h2a h2aVar = this.b;
        switch (b) {
            case 0:
                g2a g2aVar = (g2a) obj;
                h2aVar.L = null;
                h2aVar.I = g2aVar;
                if (g2aVar == null) {
                    z = false;
                }
                h2aVar.H = z;
                h2aVar.a();
                h2aVar.invalidate();
                gib gibVar = h2aVar.b;
                if (gibVar != null) {
                    gibVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                g2a g2aVar2 = h2aVar.I;
                if (g2aVar2 != null || eVar == null) {
                    switch (g2aVar2.b) {
                        case 0:
                            qzc qzcVar = (qzc) g2aVar2.c;
                            if (qzcVar.id == b6f.h(b6f.w0).e()) {
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", qzcVar.id);
                                bundle.putBoolean("my_profile", true);
                                eVar.presentFragment(new ProfileActivity(bundle, null));
                                return;
                            }
                            eVar.presentFragment(ProfileActivity.m3(qzcVar.id));
                            return;
                        default:
                            eVar.presentFragment(yv1.ra(-((tub) g2aVar2.c).id));
                            return;
                    }
                }
                return;
        }
    }
}
