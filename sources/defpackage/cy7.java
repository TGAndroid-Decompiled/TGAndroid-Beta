package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class cy7 extends m36 implements av4 {
    public final byte b;
    public final jy7 c;

    public cy7(jy7 jy7Var, byte b) {
        super(1);
        this.b = b;
        this.c = jy7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        chc chcVar = chc.a;
        jy7 jy7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((ke0) obj).getClass();
                ct ctVar = jy7Var.b;
                ListIterator listIterator = ctVar.listIterator(ctVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((gt4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                gt4 gt4Var = (gt4) obj3;
                jy7Var.c = gt4Var;
                if (gt4Var != null) {
                    pt4 pt4Var = gt4Var.d;
                    if (pt4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + pt4Var);
                    }
                    pt4Var.x();
                    pt4Var.y(new ot4(pt4Var), false);
                }
                return chcVar;
            default:
                ke0 ke0Var = (ke0) obj;
                ke0Var.getClass();
                gt4 gt4Var2 = jy7Var.c;
                if (gt4Var2 == null) {
                    ct ctVar2 = jy7Var.b;
                    ListIterator listIterator2 = ctVar2.listIterator(ctVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((gt4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    gt4Var2 = (gt4) obj2;
                }
                if (gt4Var2 != null) {
                    pt4 pt4Var2 = gt4Var2.d;
                    if (pt4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + pt4Var2);
                    }
                    if (pt4Var2.h != null) {
                        Iterator it = pt4Var2.f(0, 1, new ArrayList(Collections.singletonList(pt4Var2.h))).iterator();
                        while (it.hasNext()) {
                            ye3 ye3Var = (ye3) it.next();
                            ye3Var.getClass();
                            if (pt4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + ke0Var.c);
                            }
                            ArrayList arrayList = ye3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((dwa) obj4).getClass();
                                tn2.d(null, arrayList2);
                            }
                            List k = nn2.k(nn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((cwa) k.get(i2)).b(ke0Var, ye3Var.a);
                            }
                        }
                        Iterator it2 = pt4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw ez6.l(it2);
                        }
                    }
                }
                return chcVar;
        }
    }
}
