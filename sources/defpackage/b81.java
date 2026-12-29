package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class b81 implements ubf {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public b81(int i, b1 b1Var, pj7 pj7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = pj7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((mvh.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                bxb bxbVar = (bxb) this.d;
                bxb bxbVar2 = (bxb) obj;
                eVar.showDialog(new gp2(eVar.getContext(), bxbVar, -bxbVar2.id, new wq2(eVar, this.b, bxbVar2, bxbVar, (byte) 0)));
                return;
            case 2:
                js4 js4Var = (js4) this.c;
                int i = this.b;
                js4Var.u2 = ((Boolean) obj).booleanValue();
                js4Var.dismiss();
                ((ubf) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ((xu7) this.c).o1((tu7) this.d, this.b, (xm7) obj);
                return;
            case 4:
                l49 l49Var = (l49) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = l49Var.a;
                x6b x6bVar = l49Var.e;
                x6bVar.a(i2, arrayList);
                ((i49) this.d).g(true);
                l49Var.f(true);
                l49Var.r();
                atc c = x6bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        o41 R = v41.b0(eVar2).R(((voc) arrayList.get(0)).gift.getDocument(), nm.X2(fj6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        voc vocVar = (voc) arrayList.get(0);
                        o41 R2 = v41.b0(eVar2).R(vocVar.gift.getDocument(), nm.X2(fj6.a0(null, null, 2131750273, v4b.s1(vocVar.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                nm.h3(new ya6((l2d) obj, (pv0) this.c, this.b, (k2d) this.d, (byte) 29));
                return;
            case 6:
                Utilities.i.b(new wcb((fdb) this.c, this.b, (List) obj, new ArrayList(), (fk8) this.d, (byte) 0));
                return;
            case 7:
                nm.h3(new xma(this.b, (b1) this.c, (SparseIntArray) obj, (pj7) this.d, (byte) 13));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public b81(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public b81(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
