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
public final class q68 {
    public final Runnable a;
    public final lt b = new lt();
    public vx4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public q68(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = n68.a.a(new j68(this, (byte) 0), new j68(this, (byte) 1), new k68(this, (byte) 0), new k68(this, (byte) 1));
            } else {
                a = l68.a.a(new k68(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        vx4 vx4Var = this.c;
        if (vx4Var == null) {
            lt ltVar = this.b;
            ListIterator listIterator = ltVar.listIterator(ltVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((vx4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            vx4Var = r2;
        }
        this.c = null;
        if (vx4Var != null) {
            dy4 dy4Var = vx4Var.d;
            if (dy4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + dy4Var);
            }
            vx4 vx4Var2 = dy4Var.j;
            ArrayList arrayList = dy4Var.n;
            dy4Var.i = true;
            dy4Var.A(true);
            int i = 0;
            dy4Var.i = false;
            if (dy4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(dy4.F(dy4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                ax4 ax4Var = (ax4) it.next();
                                throw null;
                            }
                        } else {
                            nhc.g();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = dy4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ax4 ax4Var2 = ((ty4) obj2).b;
                    if (ax4Var2 != null) {
                        ax4Var2.y = false;
                    }
                }
                Iterator it2 = dy4Var.f(0, 1, new ArrayList(Collections.singletonList(dy4Var.h))).iterator();
                while (it2.hasNext()) {
                    mh3 mh3Var = (mh3) it2.next();
                    ArrayList arrayList3 = mh3Var.c;
                    if (dy4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    mh3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((e6b) obj3).getClass();
                        np2.d(null, arrayList4);
                    }
                    List k = hp2.k(hp2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((d6b) k.get(i5)).a(mh3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((e6b) arrayList3.get(i6)).getClass();
                    }
                    List k2 = hp2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((e6b) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = dy4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    ax4 ax4Var3 = ((ty4) obj4).b;
                    if (ax4Var3 != null && ax4Var3.Z == null) {
                        dy4Var.g(ax4Var3).j();
                    }
                }
                dy4Var.h = null;
                dy4Var.h0();
                if (dy4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + vx4Var2.a + " for  FragmentManager " + dy4Var);
                    return;
                }
                return;
            } else if (vx4Var2.a) {
                if (dy4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                dy4Var.S();
                return;
            } else {
                if (dy4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                dy4Var.g.a();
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
            l68 l68Var = l68.a;
            if (z) {
                if (!z2) {
                    l68Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                l68Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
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
                } else if (((vx4) it.next()).a) {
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
