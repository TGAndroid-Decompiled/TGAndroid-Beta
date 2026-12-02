package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class mw7 extends x26 implements mu4 {
    public final byte b;
    public final tw7 c;

    public mw7(tw7 tw7Var, byte b) {
        super(1);
        this.b = b;
        this.c = tw7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        gfc gfcVar = gfc.a;
        tw7 tw7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((ee0) obj).getClass();
                ws wsVar = tw7Var.b;
                ListIterator listIterator = wsVar.listIterator(wsVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((us4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                us4 us4Var = (us4) obj3;
                tw7Var.c = us4Var;
                if (us4Var != null) {
                    ct4 ct4Var = us4Var.d;
                    if (ct4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + ct4Var);
                    }
                    ct4Var.x();
                    ct4Var.y(new bt4(ct4Var), false);
                }
                return gfcVar;
            default:
                ee0 ee0Var = (ee0) obj;
                ee0Var.getClass();
                us4 us4Var2 = tw7Var.c;
                if (us4Var2 == null) {
                    ws wsVar2 = tw7Var.b;
                    ListIterator listIterator2 = wsVar2.listIterator(wsVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((us4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    us4Var2 = (us4) obj2;
                }
                if (us4Var2 != null) {
                    ct4 ct4Var2 = us4Var2.d;
                    if (ct4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + ct4Var2);
                    }
                    if (ct4Var2.h != null) {
                        Iterator it = ct4Var2.f(0, 1, new ArrayList(Collections.singletonList(ct4Var2.h))).iterator();
                        while (it.hasNext()) {
                            se3 se3Var = (se3) it.next();
                            se3Var.getClass();
                            if (ct4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + ee0Var.c);
                            }
                            ArrayList arrayList = se3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((iua) obj4).getClass();
                                pn2.d(null, arrayList2);
                            }
                            List k = jn2.k(jn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((hua) k.get(i2)).b(ee0Var, se3Var.a);
                            }
                        }
                        Iterator it2 = ct4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw ny6.l(it2);
                        }
                    }
                }
                return gfcVar;
        }
    }
}
