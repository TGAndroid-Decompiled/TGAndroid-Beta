package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class jt7 extends c06 implements rs4 {
    public final byte b;
    public final qt7 c;

    public jt7(qt7 qt7Var, byte b) {
        super(1);
        this.b = b;
        this.c = qt7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        xbc xbcVar = xbc.a;
        qt7 qt7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((hd0) obj).getClass();
                ks ksVar = qt7Var.b;
                ListIterator listIterator = ksVar.listIterator(ksVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((zq4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                zq4 zq4Var = (zq4) obj3;
                qt7Var.c = zq4Var;
                if (zq4Var != null) {
                    hr4 hr4Var = zq4Var.d;
                    if (hr4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + hr4Var);
                    }
                    hr4Var.x();
                    hr4Var.y(new gr4(hr4Var), false);
                }
                return xbcVar;
            default:
                hd0 hd0Var = (hd0) obj;
                hd0Var.getClass();
                zq4 zq4Var2 = qt7Var.c;
                if (zq4Var2 == null) {
                    ks ksVar2 = qt7Var.b;
                    ListIterator listIterator2 = ksVar2.listIterator(ksVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((zq4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    zq4Var2 = (zq4) obj2;
                }
                if (zq4Var2 != null) {
                    hr4 hr4Var2 = zq4Var2.d;
                    if (hr4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + hr4Var2);
                    }
                    if (hr4Var2.h != null) {
                        Iterator it = hr4Var2.f(0, 1, new ArrayList(Collections.singletonList(hr4Var2.h))).iterator();
                        while (it.hasNext()) {
                            cd3 cd3Var = (cd3) it.next();
                            cd3Var.getClass();
                            if (hr4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + hd0Var.c);
                            }
                            ArrayList arrayList = cd3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((cra) obj4).getClass();
                                hm2.d(null, arrayList2);
                            }
                            List k = bm2.k(bm2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((bra) k.get(i2)).b(hd0Var, cd3Var.a);
                            }
                        }
                        Iterator it2 = hr4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw uv6.l(it2);
                        }
                    }
                }
                return xbcVar;
        }
    }
}
