package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class sb8 implements d8f {
    public final byte a = 2;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public sb8(uc8 uc8Var, vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, qb8 qb8Var) {
        this.e = uc8Var;
        this.b = vkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = qb8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((uc8) obj5).O0((vk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (qb8) obj2, (afd) obj);
                return;
            case 1:
                nl9 nl9Var = (nl9) obj5;
                vk vkVar = (vk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                afd afdVar = (afd) obj;
                ((ze) obj2).dismiss();
                if (afdVar != null) {
                    f2b f2bVar = new f2b(vkVar, afdVar);
                    Context context = nl9Var.getContext();
                    wie wieVar = nl9Var.K0;
                    int i = nl9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = ss6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new h2b(context, wieVar, tL_starGiftUnique, f2bVar, i, j, m, true, new a15(nl9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((c3b) obj5).i1(j2, (rfd) obj4, longValue, (d21) obj, (z35) obj2);
                return;
        }
    }

    public sb8(nl9 nl9Var, ze zeVar, vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = nl9Var;
        this.f = zeVar;
        this.b = vkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public sb8(c3b c3bVar, long j, rfd rfdVar, Long l, z35 z35Var) {
        this.e = c3bVar;
        this.d = j;
        this.b = rfdVar;
        this.c = l;
        this.f = z35Var;
    }
}
