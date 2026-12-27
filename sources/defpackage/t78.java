package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class t78 extends vb6 implements w05 {
    public final byte b;
    public final a88 c;

    public t78(a88 a88Var, byte b) {
        super(1);
        this.b = b;
        this.c = a88Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        rde rdeVar = rde.a;
        a88 a88Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((zf0) obj).getClass();
                ju juVar = a88Var.b;
                ListIterator listIterator = juVar.listIterator(juVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((ty4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                ty4 ty4Var = (ty4) obj3;
                a88Var.c = ty4Var;
                if (ty4Var != null) {
                    bz4 bz4Var = ty4Var.d;
                    if (bz4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + bz4Var);
                    }
                    bz4Var.x();
                    bz4Var.y(new az4(bz4Var), false);
                }
                return rdeVar;
            default:
                zf0 zf0Var = (zf0) obj;
                zf0Var.getClass();
                ty4 ty4Var2 = a88Var.c;
                if (ty4Var2 == null) {
                    ju juVar2 = a88Var.b;
                    ListIterator listIterator2 = juVar2.listIterator(juVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((ty4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    ty4Var2 = (ty4) obj2;
                }
                if (ty4Var2 != null) {
                    bz4 bz4Var2 = ty4Var2.d;
                    if (bz4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + bz4Var2);
                    }
                    if (bz4Var2.h != null) {
                        Iterator it = bz4Var2.f(0, 1, new ArrayList(Collections.singletonList(bz4Var2.h))).iterator();
                        while (it.hasNext()) {
                            ii3 ii3Var = (ii3) it.next();
                            ii3Var.getClass();
                            if (bz4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + zf0Var.c);
                            }
                            ArrayList arrayList = ii3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((t7b) obj4).getClass();
                                hq2.d(null, arrayList2);
                            }
                            List k = bq2.k(bq2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((s7b) k.get(i2)).b(zf0Var, ii3Var.a);
                            }
                        }
                        Iterator it2 = bz4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw qz6.k(it2);
                        }
                    }
                }
                return rdeVar;
        }
    }
}
