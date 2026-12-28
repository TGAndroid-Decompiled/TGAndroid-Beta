package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
public final class dab {
    public final an a;
    public vo2 b;

    public dab(int i, View view) {
        this.a = new an(nm.M(i), view);
    }

    public final an a(qzc qzcVar, tub tubVar, int i, boolean z) {
        an anVar = this.a;
        if (tubVar != null) {
            if (tubVar.verified) {
                vo2 vo2Var = this.b;
                if (vo2Var == null) {
                    vo2Var = new vo2(aje.c1, aje.g1);
                }
                this.b = vo2Var;
                anVar.g(vo2Var, z);
                anVar.k(null);
                return anVar;
            } else if (fj3.f(tubVar.emoji_status) != 0) {
                anVar.j(fj3.f(tubVar.emoji_status), z);
                anVar.k(Integer.valueOf(i));
                return anVar;
            }
        }
        if (qzcVar != null) {
            if (qzcVar.verified) {
                vo2 vo2Var2 = this.b;
                if (vo2Var2 == null) {
                    vo2Var2 = new vo2(aje.c1, aje.g1);
                }
                this.b = vo2Var2;
                anVar.g(vo2Var2, z);
                anVar.k(null);
                return anVar;
            } else if (fj3.f(qzcVar.emoji_status) != 0) {
                anVar.j(fj3.f(qzcVar.emoji_status), z);
                anVar.k(Integer.valueOf(i));
                return anVar;
            } else if (qzcVar.premium) {
                anVar.g(pt8.d().e, z);
                anVar.k(Integer.valueOf(i));
                return anVar;
            }
        }
        anVar.g(null, z);
        anVar.k(null);
        return anVar;
    }

    public final an b(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof qzc) {
            return a((qzc) tLObject, null, i, z);
        }
        if (tLObject instanceof tub) {
            return a(null, (tub) tLObject, i, z);
        }
        return a(null, null, i, z);
    }

    public dab(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
