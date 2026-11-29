package defpackage;

import android.os.Build;
import android.util.Log;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
public final class au7 {
    public final Runnable a;
    public final lt b = new lt();
    public er4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public au7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = xt7.a.a(new tt7(this, (byte) 0), new tt7(this, (byte) 1), new ut7(this, (byte) 0), new ut7(this, (byte) 1));
            } else {
                a = vt7.a.a(new ut7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        er4 er4Var = this.c;
        if (er4Var == null) {
            lt ltVar = this.b;
            ListIterator listIterator = ltVar.listIterator(ltVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((er4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            er4Var = r2;
        }
        this.c = null;
        if (er4Var != null) {
            mr4 mr4Var = er4Var.d;
            if (mr4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + mr4Var);
            }
            er4 er4Var2 = mr4Var.j;
            ArrayList arrayList = mr4Var.n;
            mr4Var.i = true;
            mr4Var.A(true);
            int i = 0;
            mr4Var.i = false;
            if (mr4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(mr4.F(mr4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                jq4 jq4Var = (jq4) it.next();
                                throw null;
                            }
                        } else {
                            xjc.d();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = mr4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    jq4 jq4Var2 = ((cs4) obj2).b;
                    if (jq4Var2 != null) {
                        jq4Var2.y = false;
                    }
                }
                Iterator it2 = mr4Var.f(0, 1, new ArrayList(Collections.singletonList(mr4Var.h))).iterator();
                while (it2.hasNext()) {
                    be3 be3Var = (be3) it2.next();
                    ArrayList arrayList3 = be3Var.c;
                    if (mr4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    be3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((lra) obj3).getClass();
                        fn2.d(null, arrayList4);
                    }
                    List k = zm2.k(zm2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((kra) k.get(i5)).a(be3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((lra) arrayList3.get(i6)).getClass();
                    }
                    List k2 = zm2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((lra) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = mr4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    jq4 jq4Var3 = ((cs4) obj4).b;
                    if (jq4Var3 != null && jq4Var3.W == null) {
                        mr4Var.g(jq4Var3).j();
                    }
                }
                mr4Var.h = null;
                mr4Var.h0();
                if (mr4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + er4Var2.a + " for  FragmentManager " + mr4Var);
                    return;
                }
                return;
            } else if (er4Var2.a) {
                if (mr4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                mr4Var.S();
                return;
            } else {
                if (mr4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                mr4Var.g.a();
                return;
            }
        }
        this.a.run();
    }

    public final void b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.d) != null) {
            boolean z2 = this.f;
            vt7 vt7Var = vt7.a;
            if (z) {
                if (!z2) {
                    vt7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                vt7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        lt ltVar = this.b;
        if (ltVar == null || !ltVar.isEmpty()) {
            Iterator it = ltVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((er4) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 != z && Build.VERSION.SDK_INT >= 33) {
            b(z2);
        }
    }
}
