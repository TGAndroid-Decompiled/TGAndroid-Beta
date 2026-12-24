package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class m18 extends c66 implements aw4 {
    public final byte b;
    public final t18 c;

    public m18(t18 t18Var, byte b) {
        super(1);
        this.b = b;
        this.c = t18Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        emc emcVar = emc.a;
        t18 t18Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((qe0) obj).getClass();
                kt ktVar = t18Var.b;
                ListIterator listIterator = ktVar.listIterator(ktVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((zt4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                zt4 zt4Var = (zt4) obj3;
                t18Var.c = zt4Var;
                if (zt4Var != null) {
                    hu4 hu4Var = zt4Var.d;
                    if (hu4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + hu4Var);
                    }
                    hu4Var.x();
                    hu4Var.y(new gu4(hu4Var), false);
                }
                return emcVar;
            default:
                qe0 qe0Var = (qe0) obj;
                qe0Var.getClass();
                zt4 zt4Var2 = t18Var.c;
                if (zt4Var2 == null) {
                    kt ktVar2 = t18Var.b;
                    ListIterator listIterator2 = ktVar2.listIterator(ktVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((zt4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    zt4Var2 = (zt4) obj2;
                }
                if (zt4Var2 != null) {
                    hu4 hu4Var2 = zt4Var2.d;
                    if (hu4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + hu4Var2);
                    }
                    if (hu4Var2.h != null) {
                        Iterator it = hu4Var2.f(0, 1, new ArrayList(Collections.singletonList(hu4Var2.h))).iterator();
                        while (it.hasNext()) {
                            lf3 lf3Var = (lf3) it.next();
                            lf3Var.getClass();
                            if (hu4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + qe0Var.c);
                            }
                            ArrayList arrayList = lf3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((g0b) obj4).getClass();
                                io2.d(null, arrayList2);
                            }
                            List k = co2.k(co2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((f0b) k.get(i2)).b(qe0Var, lf3Var.a);
                            }
                        }
                        Iterator it2 = hu4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw j47.l(it2);
                        }
                    }
                }
                return emcVar;
        }
    }
}
