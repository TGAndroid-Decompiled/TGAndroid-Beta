package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class uy7 extends p46 implements dv4 {
    public final byte b;
    public final bz7 c;

    public uy7(bz7 bz7Var, byte b) {
        super(1);
        this.b = b;
        this.c = bz7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        mhc mhcVar = mhc.a;
        bz7 bz7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((pe0) obj).getClass();
                jt jtVar = bz7Var.b;
                ListIterator listIterator = jtVar.listIterator(jtVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((kt4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                kt4 kt4Var = (kt4) obj3;
                bz7Var.c = kt4Var;
                if (kt4Var != null) {
                    st4 st4Var = kt4Var.d;
                    if (st4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + st4Var);
                    }
                    st4Var.x();
                    st4Var.y(new rt4(st4Var), false);
                }
                return mhcVar;
            default:
                pe0 pe0Var = (pe0) obj;
                pe0Var.getClass();
                kt4 kt4Var2 = bz7Var.c;
                if (kt4Var2 == null) {
                    jt jtVar2 = bz7Var.b;
                    ListIterator listIterator2 = jtVar2.listIterator(jtVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((kt4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    kt4Var2 = (kt4) obj2;
                }
                if (kt4Var2 != null) {
                    st4 st4Var2 = kt4Var2.d;
                    if (st4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + st4Var2);
                    }
                    if (st4Var2.h != null) {
                        Iterator it = st4Var2.f(0, 1, new ArrayList(Collections.singletonList(st4Var2.h))).iterator();
                        while (it.hasNext()) {
                            bf3 bf3Var = (bf3) it.next();
                            bf3Var.getClass();
                            if (st4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + pe0Var.c);
                            }
                            ArrayList arrayList = bf3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((twa) obj4).getClass();
                                yn2.d(null, arrayList2);
                            }
                            List k = sn2.k(sn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((swa) k.get(i2)).b(pe0Var, bf3Var.a);
                            }
                        }
                        Iterator it2 = st4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw xz6.l(it2);
                        }
                    }
                }
                return mhcVar;
        }
    }
}
