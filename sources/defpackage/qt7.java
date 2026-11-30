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
public final class qt7 {
    public final Runnable a;
    public final ks b = new ks();
    public zq4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public qt7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = nt7.a.a(new jt7(this, (byte) 0), new jt7(this, (byte) 1), new kt7(this, (byte) 0), new kt7(this, (byte) 1));
            } else {
                a = lt7.a.a(new kt7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        zq4 zq4Var = this.c;
        if (zq4Var == null) {
            ks ksVar = this.b;
            ListIterator listIterator = ksVar.listIterator(ksVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((zq4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            zq4Var = r2;
        }
        this.c = null;
        if (zq4Var != null) {
            hr4 hr4Var = zq4Var.d;
            if (hr4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + hr4Var);
            }
            zq4 zq4Var2 = hr4Var.j;
            ArrayList arrayList = hr4Var.n;
            hr4Var.i = true;
            hr4Var.A(true);
            int i = 0;
            hr4Var.i = false;
            if (hr4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(hr4.F(hr4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                eq4 eq4Var = (eq4) it.next();
                                throw null;
                            }
                        } else {
                            wtb.o();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = hr4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    eq4 eq4Var2 = ((xr4) obj2).b;
                    if (eq4Var2 != null) {
                        eq4Var2.y = false;
                    }
                }
                Iterator it2 = hr4Var.f(0, 1, new ArrayList(Collections.singletonList(hr4Var.h))).iterator();
                while (it2.hasNext()) {
                    cd3 cd3Var = (cd3) it2.next();
                    ArrayList arrayList3 = cd3Var.c;
                    if (hr4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    cd3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((cra) obj3).getClass();
                        hm2.d(null, arrayList4);
                    }
                    List k = bm2.k(bm2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((bra) k.get(i5)).a(cd3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((cra) arrayList3.get(i6)).getClass();
                    }
                    List k2 = bm2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((cra) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = hr4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    eq4 eq4Var3 = ((xr4) obj4).b;
                    if (eq4Var3 != null && eq4Var3.W == null) {
                        hr4Var.g(eq4Var3).j();
                    }
                }
                hr4Var.h = null;
                hr4Var.h0();
                if (hr4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + zq4Var2.a + " for  FragmentManager " + hr4Var);
                    return;
                }
                return;
            } else if (zq4Var2.a) {
                if (hr4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                hr4Var.S();
                return;
            } else {
                if (hr4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                hr4Var.g.a();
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
            lt7 lt7Var = lt7.a;
            if (z) {
                if (!z2) {
                    lt7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                lt7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        ks ksVar = this.b;
        if (ksVar == null || !ksVar.isEmpty()) {
            Iterator it = ksVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((zq4) it.next()).a) {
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
