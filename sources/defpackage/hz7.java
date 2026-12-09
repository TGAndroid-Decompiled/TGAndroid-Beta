package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class hz7 extends s46 implements fv4 {
    public final byte b;
    public final oz7 c;

    public hz7(oz7 oz7Var, byte b) {
        super(1);
        this.b = b;
        this.c = oz7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        whc whcVar = whc.a;
        oz7 oz7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((pe0) obj).getClass();
                jt jtVar = oz7Var.b;
                ListIterator listIterator = jtVar.listIterator(jtVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((mt4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                mt4 mt4Var = (mt4) obj3;
                oz7Var.c = mt4Var;
                if (mt4Var != null) {
                    ut4 ut4Var = mt4Var.d;
                    if (ut4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + ut4Var);
                    }
                    ut4Var.x();
                    ut4Var.y(new tt4(ut4Var), false);
                }
                return whcVar;
            default:
                pe0 pe0Var = (pe0) obj;
                pe0Var.getClass();
                mt4 mt4Var2 = oz7Var.c;
                if (mt4Var2 == null) {
                    jt jtVar2 = oz7Var.b;
                    ListIterator listIterator2 = jtVar2.listIterator(jtVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((mt4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    mt4Var2 = (mt4) obj2;
                }
                if (mt4Var2 != null) {
                    ut4 ut4Var2 = mt4Var2.d;
                    if (ut4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + ut4Var2);
                    }
                    if (ut4Var2.h != null) {
                        Iterator it = ut4Var2.f(0, 1, new ArrayList(Collections.singletonList(ut4Var2.h))).iterator();
                        while (it.hasNext()) {
                            df3 df3Var = (df3) it.next();
                            df3Var.getClass();
                            if (ut4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + pe0Var.c);
                            }
                            ArrayList arrayList = df3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((zwa) obj4).getClass();
                                yn2.d(null, arrayList2);
                            }
                            List k = sn2.k(sn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((ywa) k.get(i2)).b(pe0Var, df3Var.a);
                            }
                        }
                        Iterator it2 = ut4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw j07.l(it2);
                        }
                    }
                }
                return whcVar;
        }
    }
}
