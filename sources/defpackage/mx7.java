package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class mx7 extends n26 implements hu4 {
    public final byte b;
    public final tx7 c;

    public mx7(tx7 tx7Var, byte b) {
        super(1);
        this.b = b;
        this.c = tx7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        fgf fgfVar = fgf.a;
        tx7 tx7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((af0) obj).getClass();
                wt wtVar = tx7Var.b;
                ListIterator listIterator = wtVar.listIterator(wtVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((gs4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                gs4 gs4Var = (gs4) obj3;
                tx7Var.c = gs4Var;
                if (gs4Var != null) {
                    os4 os4Var = gs4Var.d;
                    if (os4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + os4Var);
                    }
                    os4Var.x();
                    os4Var.y(new ns4(os4Var), false);
                }
                return fgfVar;
            default:
                af0 af0Var = (af0) obj;
                af0Var.getClass();
                gs4 gs4Var2 = tx7Var.c;
                if (gs4Var2 == null) {
                    wt wtVar2 = tx7Var.b;
                    ListIterator listIterator2 = wtVar2.listIterator(wtVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((gs4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    gs4Var2 = (gs4) obj2;
                }
                if (gs4Var2 != null) {
                    os4 os4Var2 = gs4Var2.d;
                    if (os4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + os4Var2);
                    }
                    if (os4Var2.h != null) {
                        Iterator it = os4Var2.f(0, 1, new ArrayList(Collections.singletonList(os4Var2.h))).iterator();
                        while (it.hasNext()) {
                            xd3 xd3Var = (xd3) it.next();
                            xd3Var.getClass();
                            if (os4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + af0Var.c);
                            }
                            ArrayList arrayList = xd3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((ura) obj4).getClass();
                                fm2.d(null, arrayList2);
                            }
                            List k = zl2.k(zl2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((tra) k.get(i2)).b(af0Var, xd3Var.a);
                            }
                        }
                        Iterator it2 = os4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw zo6.l(it2);
                        }
                    }
                }
                return fgfVar;
        }
    }
}
