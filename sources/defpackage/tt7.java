package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class tt7 extends x06 implements ws4 {
    public final byte b;
    public final au7 c;

    public tt7(au7 au7Var, byte b) {
        super(1);
        this.b = b;
        this.c = au7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        icc iccVar = icc.a;
        au7 au7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((he0) obj).getClass();
                lt ltVar = au7Var.b;
                ListIterator listIterator = ltVar.listIterator(ltVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((er4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                er4 er4Var = (er4) obj3;
                au7Var.c = er4Var;
                if (er4Var != null) {
                    mr4 mr4Var = er4Var.d;
                    if (mr4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + mr4Var);
                    }
                    mr4Var.x();
                    mr4Var.y(new lr4(mr4Var), false);
                }
                return iccVar;
            default:
                he0 he0Var = (he0) obj;
                he0Var.getClass();
                er4 er4Var2 = au7Var.c;
                if (er4Var2 == null) {
                    lt ltVar2 = au7Var.b;
                    ListIterator listIterator2 = ltVar2.listIterator(ltVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((er4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    er4Var2 = (er4) obj2;
                }
                if (er4Var2 != null) {
                    mr4 mr4Var2 = er4Var2.d;
                    if (mr4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + mr4Var2);
                    }
                    if (mr4Var2.h != null) {
                        Iterator it = mr4Var2.f(0, 1, new ArrayList(Collections.singletonList(mr4Var2.h))).iterator();
                        while (it.hasNext()) {
                            be3 be3Var = (be3) it.next();
                            be3Var.getClass();
                            if (mr4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + he0Var.c);
                            }
                            ArrayList arrayList = be3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((lra) obj4).getClass();
                                fn2.d(null, arrayList2);
                            }
                            List k = zm2.k(zm2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((kra) k.get(i2)).b(he0Var, be3Var.a);
                            }
                        }
                        Iterator it2 = mr4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw ow6.l(it2);
                        }
                    }
                }
                return iccVar;
        }
    }
}
