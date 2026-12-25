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
public final class i78 {
    public final Runnable a;
    public final lu b = new lu();
    public xy4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public i78(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = f78.a.a(new b78(this, (byte) 0), new b78(this, (byte) 1), new c78(this, (byte) 0), new c78(this, (byte) 1));
            } else {
                a = d78.a.a(new c78(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        xy4 xy4Var = this.c;
        if (xy4Var == null) {
            lu luVar = this.b;
            ListIterator listIterator = luVar.listIterator(luVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((xy4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            xy4Var = r2;
        }
        this.c = null;
        if (xy4Var != null) {
            fz4 fz4Var = xy4Var.d;
            if (fz4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + fz4Var);
            }
            xy4 xy4Var2 = fz4Var.j;
            ArrayList arrayList = fz4Var.n;
            fz4Var.i = true;
            fz4Var.A(true);
            int i = 0;
            fz4Var.i = false;
            if (fz4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(fz4.F(fz4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                cy4 cy4Var = (cy4) it.next();
                                throw null;
                            }
                        } else {
                            qac.n();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = fz4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    cy4 cy4Var2 = ((vz4) obj2).b;
                    if (cy4Var2 != null) {
                        cy4Var2.y = false;
                    }
                }
                Iterator it2 = fz4Var.f(0, 1, new ArrayList(Collections.singletonList(fz4Var.h))).iterator();
                while (it2.hasNext()) {
                    pi3 pi3Var = (pi3) it2.next();
                    ArrayList arrayList3 = pi3Var.c;
                    if (fz4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    pi3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((b7b) obj3).getClass();
                        nq2.d(null, arrayList4);
                    }
                    List k = hq2.k(hq2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((a7b) k.get(i5)).a(pi3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((b7b) arrayList3.get(i6)).getClass();
                    }
                    List k2 = hq2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((b7b) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = fz4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    cy4 cy4Var3 = ((vz4) obj4).b;
                    if (cy4Var3 != null && cy4Var3.Z == null) {
                        fz4Var.g(cy4Var3).j();
                    }
                }
                fz4Var.h = null;
                fz4Var.h0();
                if (fz4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + xy4Var2.a + " for  FragmentManager " + fz4Var);
                    return;
                }
                return;
            } else if (xy4Var2.a) {
                if (fz4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                fz4Var.S();
                return;
            } else {
                if (fz4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                fz4Var.g.a();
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
            d78 d78Var = d78.a;
            if (z) {
                if (!z2) {
                    d78Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                d78Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        lu luVar = this.b;
        if (luVar == null || !luVar.isEmpty()) {
            Iterator it = luVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((xy4) it.next()).a) {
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
