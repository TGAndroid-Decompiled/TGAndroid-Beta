package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class p71 implements yjf {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public p71(int i, b1 b1Var, jf7 jf7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = jf7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((o3i.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                iqb iqbVar = (iqb) this.d;
                iqb iqbVar2 = (iqb) obj;
                eVar.showDialog(new sn2(eVar.getContext(), iqbVar, -iqbVar2.id, new hp2(eVar, this.b, iqbVar2, iqbVar, (byte) 0)));
                return;
            case 2:
                vp4 vp4Var = (vp4) this.c;
                int i = this.b;
                vp4Var.u2 = ((Boolean) obj).booleanValue();
                vp4Var.dismiss();
                ((yjf) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ((rq7) this.c).o1((nq7) this.d, this.b, (ri7) obj);
                return;
            case 4:
                fz8 fz8Var = (fz8) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = fz8Var.a;
                b0b b0bVar = fz8Var.e;
                b0bVar.a(i2, arrayList);
                ((cz8) this.d).g(true);
                fz8Var.f(true);
                fz8Var.r();
                kxc c = b0bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        c41 R = j41.b0(eVar2).R(roe.b(((etc) arrayList.get(0)).gift), pm.X2(rf6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        etc etcVar = (etc) arrayList.get(0);
                        c41 R2 = j41.b0(eVar2).R(roe.b(etcVar.gift), pm.X2(rf6.a0(null, null, 2131750273, zxa.t1(etcVar.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                pm.h3(new l76((t8d) obj, (ev0) this.c, this.b, (s8d) this.d, (byte) 29));
                return;
            case 6:
                Utilities.i.b(new v5b((e6b) this.c, this.b, (List) obj, new ArrayList(), (kf8) this.d, (byte) 0));
                return;
            case 7:
                pm.h3(new mga(this.b, (b1) this.c, (SparseIntArray) obj, (jf7) this.d, (byte) 13));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public p71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public p71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
