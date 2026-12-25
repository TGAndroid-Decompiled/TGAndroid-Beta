package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class b78 extends ac6 implements a15 {
    public final byte b;
    public final i78 c;

    public b78(i78 i78Var, byte b) {
        super(1);
        this.b = b;
        this.c = i78Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        etc etcVar = etc.a;
        i78 i78Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((bg0) obj).getClass();
                lu luVar = i78Var.b;
                ListIterator listIterator = luVar.listIterator(luVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((xy4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                xy4 xy4Var = (xy4) obj3;
                i78Var.c = xy4Var;
                if (xy4Var != null) {
                    fz4 fz4Var = xy4Var.d;
                    if (fz4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + fz4Var);
                    }
                    fz4Var.x();
                    fz4Var.y(new ez4(fz4Var), false);
                }
                return etcVar;
            default:
                bg0 bg0Var = (bg0) obj;
                bg0Var.getClass();
                xy4 xy4Var2 = i78Var.c;
                if (xy4Var2 == null) {
                    lu luVar2 = i78Var.b;
                    ListIterator listIterator2 = luVar2.listIterator(luVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((xy4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    xy4Var2 = (xy4) obj2;
                }
                if (xy4Var2 != null) {
                    fz4 fz4Var2 = xy4Var2.d;
                    if (fz4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + fz4Var2);
                    }
                    if (fz4Var2.h != null) {
                        Iterator it = fz4Var2.f(0, 1, new ArrayList(Collections.singletonList(fz4Var2.h))).iterator();
                        while (it.hasNext()) {
                            pi3 pi3Var = (pi3) it.next();
                            pi3Var.getClass();
                            if (fz4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + bg0Var.c);
                            }
                            ArrayList arrayList = pi3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((b7b) obj4).getClass();
                                nq2.d(null, arrayList2);
                            }
                            List k = hq2.k(hq2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((a7b) k.get(i2)).b(bg0Var, pi3Var.a);
                            }
                        }
                        Iterator it2 = fz4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw jz6.k(it2);
                        }
                    }
                }
                return etcVar;
        }
    }
}
