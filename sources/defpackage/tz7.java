package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class tz7 extends l56 implements qv4 {
    public final byte b;
    public final a08 c;

    public tz7(a08 a08Var, byte b) {
        super(1);
        this.b = b;
        this.c = a08Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        fjc fjcVar = fjc.a;
        a08 a08Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((qe0) obj).getClass();
                kt ktVar = a08Var.b;
                ListIterator listIterator = ktVar.listIterator(ktVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((xt4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                xt4 xt4Var = (xt4) obj3;
                a08Var.c = xt4Var;
                if (xt4Var != null) {
                    fu4 fu4Var = xt4Var.d;
                    if (fu4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + fu4Var);
                    }
                    fu4Var.x();
                    fu4Var.y(new eu4(fu4Var), false);
                }
                return fjcVar;
            default:
                qe0 qe0Var = (qe0) obj;
                qe0Var.getClass();
                xt4 xt4Var2 = a08Var.c;
                if (xt4Var2 == null) {
                    kt ktVar2 = a08Var.b;
                    ListIterator listIterator2 = ktVar2.listIterator(ktVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((xt4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    xt4Var2 = (xt4) obj2;
                }
                if (xt4Var2 != null) {
                    fu4 fu4Var2 = xt4Var2.d;
                    if (fu4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + fu4Var2);
                    }
                    if (fu4Var2.h != null) {
                        Iterator it = fu4Var2.f(0, 1, new ArrayList(Collections.singletonList(fu4Var2.h))).iterator();
                        while (it.hasNext()) {
                            of3 of3Var = (of3) it.next();
                            of3Var.getClass();
                            if (fu4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + qe0Var.c);
                            }
                            ArrayList arrayList = of3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((cya) obj4).getClass();
                                ko2.d(null, arrayList2);
                            }
                            List k = eo2.k(eo2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((bya) k.get(i2)).b(qe0Var, of3Var.a);
                            }
                        }
                        Iterator it2 = fu4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw a37.l(it2);
                        }
                    }
                }
                return fjcVar;
        }
    }
}
