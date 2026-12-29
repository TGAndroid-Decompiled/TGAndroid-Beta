package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class u18 extends y56 implements xw4 {
    public final byte b;
    public final b28 c;

    public u18(b28 b28Var, byte b) {
        super(1);
        this.b = b;
        this.c = b28Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        a8f a8fVar = a8f.a;
        b28 b28Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((gf0) obj).getClass();
                vt vtVar = b28Var.b;
                ListIterator listIterator = vtVar.listIterator(vtVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((uu4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                uu4 uu4Var = (uu4) obj3;
                b28Var.c = uu4Var;
                if (uu4Var != null) {
                    cv4 cv4Var = uu4Var.d;
                    if (cv4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + cv4Var);
                    }
                    cv4Var.x();
                    cv4Var.y(new bv4(cv4Var), false);
                }
                return a8fVar;
            default:
                gf0 gf0Var = (gf0) obj;
                gf0Var.getClass();
                uu4 uu4Var2 = b28Var.c;
                if (uu4Var2 == null) {
                    vt vtVar2 = b28Var.b;
                    ListIterator listIterator2 = vtVar2.listIterator(vtVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((uu4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    uu4Var2 = (uu4) obj2;
                }
                if (uu4Var2 != null) {
                    cv4 cv4Var2 = uu4Var2.d;
                    if (cv4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + cv4Var2);
                    }
                    if (cv4Var2.h != null) {
                        Iterator it = cv4Var2.f(0, 1, new ArrayList(Collections.singletonList(cv4Var2.h))).iterator();
                        while (it.hasNext()) {
                            of3 of3Var = (of3) it.next();
                            of3Var.getClass();
                            if (cv4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + gf0Var.c);
                            }
                            ArrayList arrayList = of3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((mya) obj4).getClass();
                                tn2.d(null, arrayList2);
                            }
                            List k = nn2.k(nn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((lya) k.get(i2)).b(gf0Var, of3Var.a);
                            }
                        }
                        Iterator it2 = cv4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw zt6.l(it2);
                        }
                    }
                }
                return a8fVar;
        }
    }
}
