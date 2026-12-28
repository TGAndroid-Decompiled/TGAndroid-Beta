package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hv0 implements d8f {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public hv0(int i, long j, s1d s1dVar, d8f d8fVar) {
        this.d = d8fVar;
        this.e = s1dVar;
        this.b = i;
        this.c = j;
    }

    @Override
    public final void a(Object obj) {
        String str;
        qzc qzcVar;
        int i;
        byte b = this.a;
        int i2 = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                uue uueVar = (uue) obj3;
                zm3 zm3Var = (zm3) obj2;
                Boolean bool = (Boolean) obj;
                if (uueVar != null) {
                    uueVar.finishFragment();
                    zm3Var.removeSelfFromStack();
                } else {
                    zm3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
                        str = n6f.l(b2);
                        qzcVar = b2;
                    } else {
                        tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            qzcVar = O0;
                        } else {
                            str = O0.title;
                            qzcVar = O0;
                        }
                    }
                    u41 b0 = u41.b0(T);
                    if (bool.booleanValue()) {
                        i = 2131752931;
                    } else {
                        i = 2131752930;
                    }
                    SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(qzcVar), X2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                d8f d8fVar = (d8f) obj3;
                s1d s1dVar = (s1d) obj2;
                qsf qsfVar = (qsf) obj;
                if (qsfVar != null) {
                    d8fVar.a(qsfVar);
                    return;
                }
                yt5 b3 = yt5.b(s1dVar.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                Point point = nm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.b0(b3, (min / nm.p) + "_" + (max / nm.p) + "_f", null, ".jpg", s1dVar, 1);
                imageReceiver.k1 = new ch(d8fVar, this.b, this.c, (byte) 3);
                xt5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                dec decVar = (dec) obj2;
                if (((Boolean) obj).booleanValue()) {
                    n41 G = l18.h().G(2131623990, 3, ki6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                l18.g(j);
                l18.d.remove(l18.a(i2, j));
                l18.c();
                l18.s(2131749432, decVar.gift);
                return;
        }
    }

    public hv0(uue uueVar, zm3 zm3Var, long j, int i) {
        this.d = uueVar;
        this.e = zm3Var;
        this.c = j;
        this.b = i;
    }

    public hv0(String str, long j, int i, dec decVar) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = decVar;
    }
}
