package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class lw7 extends w26 implements lu4 {
    public final byte b;
    public final sw7 c;

    public lw7(sw7 sw7Var, byte b) {
        super(1);
        this.b = b;
        this.c = sw7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        ffc ffcVar = ffc.a;
        sw7 sw7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((ee0) obj).getClass();
                ws wsVar = sw7Var.b;
                ListIterator listIterator = wsVar.listIterator(wsVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((ts4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                ts4 ts4Var = (ts4) obj3;
                sw7Var.c = ts4Var;
                if (ts4Var != null) {
                    bt4 bt4Var = ts4Var.d;
                    if (bt4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + bt4Var);
                    }
                    bt4Var.x();
                    bt4Var.y(new at4(bt4Var), false);
                }
                return ffcVar;
            default:
                ee0 ee0Var = (ee0) obj;
                ee0Var.getClass();
                ts4 ts4Var2 = sw7Var.c;
                if (ts4Var2 == null) {
                    ws wsVar2 = sw7Var.b;
                    ListIterator listIterator2 = wsVar2.listIterator(wsVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((ts4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    ts4Var2 = (ts4) obj2;
                }
                if (ts4Var2 != null) {
                    bt4 bt4Var2 = ts4Var2.d;
                    if (bt4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + bt4Var2);
                    }
                    if (bt4Var2.h != null) {
                        Iterator it = bt4Var2.f(0, 1, new ArrayList(Collections.singletonList(bt4Var2.h))).iterator();
                        while (it.hasNext()) {
                            se3 se3Var = (se3) it.next();
                            se3Var.getClass();
                            if (bt4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + ee0Var.c);
                            }
                            ArrayList arrayList = se3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((hua) obj4).getClass();
                                pn2.d(null, arrayList2);
                            }
                            List k = jn2.k(jn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((gua) k.get(i2)).b(ee0Var, se3Var.a);
                            }
                        }
                        Iterator it2 = bt4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw my6.l(it2);
                        }
                    }
                }
                return ffcVar;
        }
    }
}
