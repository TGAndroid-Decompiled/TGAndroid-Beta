package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class d08 extends x56 implements ww4 {
    public final byte b;
    public final k08 c;

    public d08(k08 k08Var, byte b) {
        super(1);
        this.b = b;
        this.c = k08Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        j4f j4fVar = j4f.a;
        k08 k08Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((gf0) obj).getClass();
                vt vtVar = k08Var.b;
                ListIterator listIterator = vtVar.listIterator(vtVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((tu4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                tu4 tu4Var = (tu4) obj3;
                k08Var.c = tu4Var;
                if (tu4Var != null) {
                    bv4 bv4Var = tu4Var.d;
                    if (bv4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + bv4Var);
                    }
                    bv4Var.x();
                    bv4Var.y(new av4(bv4Var), false);
                }
                return j4fVar;
            default:
                gf0 gf0Var = (gf0) obj;
                gf0Var.getClass();
                tu4 tu4Var2 = k08Var.c;
                if (tu4Var2 == null) {
                    vt vtVar2 = k08Var.b;
                    ListIterator listIterator2 = vtVar2.listIterator(vtVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((tu4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    tu4Var2 = (tu4) obj2;
                }
                if (tu4Var2 != null) {
                    bv4 bv4Var2 = tu4Var2.d;
                    if (bv4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + bv4Var2);
                    }
                    if (bv4Var2.h != null) {
                        Iterator it = bv4Var2.f(0, 1, new ArrayList(Collections.singletonList(bv4Var2.h))).iterator();
                        while (it.hasNext()) {
                            nf3 nf3Var = (nf3) it.next();
                            nf3Var.getClass();
                            if (bv4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + gf0Var.c);
                            }
                            ArrayList arrayList = nf3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((rwa) obj4).getClass();
                                sn2.d(null, arrayList2);
                            }
                            List k = mn2.k(mn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((qwa) k.get(i2)).b(gf0Var, nf3Var.a);
                            }
                        }
                        Iterator it2 = bv4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw ss6.l(it2);
                        }
                    }
                }
                return j4fVar;
        }
    }
}
