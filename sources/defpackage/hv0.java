package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hv0 implements ubf {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public hv0(int i, long j, m4d m4dVar, ubf ubfVar) {
        this.d = ubfVar;
        this.e = m4dVar;
        this.b = i;
        this.c = j;
    }

    @Override
    public final void a(Object obj) {
        String str;
        k2d k2dVar;
        int i;
        byte b = this.a;
        int i2 = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                xxe xxeVar = (xxe) obj3;
                an3 an3Var = (an3) obj2;
                Boolean bool = (Boolean) obj;
                if (xxeVar != null) {
                    xxeVar.finishFragment();
                    an3Var.removeSelfFromStack();
                } else {
                    an3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
                        str = faf.l(b2);
                        k2dVar = b2;
                    } else {
                        bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            k2dVar = O0;
                        } else {
                            str = O0.title;
                            k2dVar = O0;
                        }
                    }
                    v41 b0 = v41.b0(T);
                    if (bool.booleanValue()) {
                        i = 2131752931;
                    } else {
                        i = 2131752930;
                    }
                    SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(k2dVar), X2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                ubf ubfVar = (ubf) obj3;
                m4d m4dVar = (m4d) obj2;
                kwf kwfVar = (kwf) obj;
                if (kwfVar != null) {
                    ubfVar.a(kwfVar);
                    return;
                }
                au5 b3 = au5.b(m4dVar.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                Point point = nm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.b0(b3, (min / nm.p) + "_" + (max / nm.p) + "_f", null, ".jpg", m4dVar, 1);
                imageReceiver.k1 = new ch(ubfVar, this.b, this.c, (byte) 3);
                zt5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                vgc vgcVar = (vgc) obj2;
                if (((Boolean) obj).booleanValue()) {
                    o41 G = d38.h().G(2131623990, 3, fj6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                d38.g(j);
                d38.d.remove(d38.a(i2, j));
                d38.c();
                d38.s(2131749432, vgcVar.gift);
                return;
        }
    }

    public hv0(xxe xxeVar, an3 an3Var, long j, int i) {
        this.d = xxeVar;
        this.e = an3Var;
        this.c = j;
        this.b = i;
    }

    public hv0(String str, long j, int i, vgc vgcVar) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = vgcVar;
    }
}
