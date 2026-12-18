package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class j68 extends va6 implements xz4 {
    public final byte b;
    public final q68 c;

    public j68(q68 q68Var, byte b) {
        super(1);
        this.b = b;
        this.c = q68Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        fsc fscVar = fsc.a;
        q68 q68Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((bf0) obj).getClass();
                lt ltVar = q68Var.b;
                ListIterator listIterator = ltVar.listIterator(ltVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((vx4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                vx4 vx4Var = (vx4) obj3;
                q68Var.c = vx4Var;
                if (vx4Var != null) {
                    dy4 dy4Var = vx4Var.d;
                    if (dy4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + dy4Var);
                    }
                    dy4Var.x();
                    dy4Var.y(new cy4(dy4Var), false);
                }
                return fscVar;
            default:
                bf0 bf0Var = (bf0) obj;
                bf0Var.getClass();
                vx4 vx4Var2 = q68Var.c;
                if (vx4Var2 == null) {
                    lt ltVar2 = q68Var.b;
                    ListIterator listIterator2 = ltVar2.listIterator(ltVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((vx4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    vx4Var2 = (vx4) obj2;
                }
                if (vx4Var2 != null) {
                    dy4 dy4Var2 = vx4Var2.d;
                    if (dy4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + dy4Var2);
                    }
                    if (dy4Var2.h != null) {
                        Iterator it = dy4Var2.f(0, 1, new ArrayList(Collections.singletonList(dy4Var2.h))).iterator();
                        while (it.hasNext()) {
                            mh3 mh3Var = (mh3) it.next();
                            mh3Var.getClass();
                            if (dy4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + bf0Var.c);
                            }
                            ArrayList arrayList = mh3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((e6b) obj4).getClass();
                                np2.d(null, arrayList2);
                            }
                            List k = hp2.k(hp2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((d6b) k.get(i2)).b(bf0Var, mh3Var.a);
                            }
                        }
                        Iterator it2 = dy4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw ny6.j(it2);
                        }
                    }
                }
                return fscVar;
        }
    }
}
