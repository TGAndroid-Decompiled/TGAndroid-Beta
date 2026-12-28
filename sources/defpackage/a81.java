package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class a81 implements d8f {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public a81(int i, b1 b1Var, ki7 ki7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = ki7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((trh.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                tub tubVar = (tub) this.d;
                tub tubVar2 = (tub) obj;
                eVar.showDialog(new fp2(eVar.getContext(), tubVar, -tubVar2.id, new vq2(eVar, this.b, tubVar2, tubVar, (byte) 0)));
                return;
            case 2:
                is4 is4Var = (is4) this.c;
                int i = this.b;
                is4Var.u2 = ((Boolean) obj).booleanValue();
                is4Var.dismiss();
                ((d8f) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ((st7) this.c).o1((ot7) this.d, this.b, (sl7) obj);
                return;
            case 4:
                t29 t29Var = (t29) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = t29Var.a;
                e5b e5bVar = t29Var.e;
                e5bVar.a(i2, arrayList);
                ((q29) this.d).g(true);
                t29Var.f(true);
                t29Var.r();
                iqc c = e5bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        n41 R = u41.b0(eVar2).R(((dmc) arrayList.get(0)).gift.getDocument(), nm.X2(ki6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        dmc dmcVar = (dmc) arrayList.get(0);
                        n41 R2 = u41.b0(eVar2).R(dmcVar.gift.getDocument(), nm.X2(ki6.a0(null, null, 2131750273, c3b.s1(dmcVar.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                nm.h3(new ua6((rzc) obj, (pv0) this.c, this.b, (qzc) this.d, (byte) 28));
                return;
            case 6:
                Utilities.i.b(new dbb((mbb) this.c, this.b, (List) obj, new ArrayList(), (ni8) this.d, (byte) 0));
                return;
            case 7:
                nm.h3(new yma(this.b, (b1) this.c, (SparseIntArray) obj, (ki7) this.d, (byte) 12));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public a81(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public a81(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
