package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class mw7 extends y26 implements nu4 {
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
                ((fe0) obj).getClass();
                xs xsVar = tw7Var.b;
                ListIterator listIterator = xsVar.listIterator(xsVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((vs4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                vs4 vs4Var = (vs4) obj3;
                tw7Var.c = vs4Var;
                if (vs4Var != null) {
                    dt4 dt4Var = vs4Var.d;
                    if (dt4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + dt4Var);
                    }
                    dt4Var.x();
                    dt4Var.y(new ct4(dt4Var), false);
                }
                return gfcVar;
            default:
                fe0 fe0Var = (fe0) obj;
                fe0Var.getClass();
                vs4 vs4Var2 = tw7Var.c;
                if (vs4Var2 == null) {
                    xs xsVar2 = tw7Var.b;
                    ListIterator listIterator2 = xsVar2.listIterator(xsVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((vs4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    vs4Var2 = (vs4) obj2;
                }
                if (vs4Var2 != null) {
                    dt4 dt4Var2 = vs4Var2.d;
                    if (dt4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + dt4Var2);
                    }
                    if (dt4Var2.h != null) {
                        Iterator it = dt4Var2.f(0, 1, new ArrayList(Collections.singletonList(dt4Var2.h))).iterator();
                        while (it.hasNext()) {
                            te3 te3Var = (te3) it.next();
                            te3Var.getClass();
                            if (dt4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + fe0Var.c);
                            }
                            ArrayList arrayList = te3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((iua) obj4).getClass();
                                qn2.d(null, arrayList2);
                            }
                            List k = kn2.k(kn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((hua) k.get(i2)).b(fe0Var, te3Var.a);
                            }
                        }
                        Iterator it2 = dt4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw x07.l(it2);
                        }
                    }
                }
                return gfcVar;
        }
    }
}
