package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class md8 implements ubf {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public md8(ne8 ne8Var, vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, kd8 kd8Var) {
        this.e = ne8Var;
        this.b = vkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = kd8Var;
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
                ((ne8) obj5).O0((vk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (kd8) obj2, (uhd) obj);
                return;
            case 1:
                gn9 gn9Var = (gn9) obj5;
                vk vkVar = (vk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                uhd uhdVar = (uhd) obj;
                ((ze) obj2).dismiss();
                if (uhdVar != null) {
                    y3b y3bVar = new y3b(vkVar, uhdVar);
                    Context context = gn9Var.getContext();
                    ule uleVar = gn9Var.K0;
                    int i = gn9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = zt6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new a4b(context, uleVar, tL_starGiftUnique, y3bVar, i, j, m, true, new b15(gn9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((v4b) obj5).i1(j2, (lid) obj4, longValue, (e21) obj, (a45) obj2);
                return;
        }
    }

    public md8(gn9 gn9Var, ze zeVar, vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = gn9Var;
        this.f = zeVar;
        this.b = vkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public md8(v4b v4bVar, long j, lid lidVar, Long l, a45 a45Var) {
        this.e = v4bVar;
        this.d = j;
        this.b = lidVar;
        this.c = l;
        this.f = a45Var;
    }
}
