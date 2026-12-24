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
public final class t18 {
    public final Runnable a;
    public final kt b = new kt();
    public zt4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public t18(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = q18.a.a(new m18(this, (byte) 0), new m18(this, (byte) 1), new n18(this, (byte) 0), new n18(this, (byte) 1));
            } else {
                a = o18.a.a(new n18(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        zt4 zt4Var = this.c;
        if (zt4Var == null) {
            kt ktVar = this.b;
            ListIterator listIterator = ktVar.listIterator(ktVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((zt4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            zt4Var = r2;
        }
        this.c = null;
        if (zt4Var != null) {
            hu4 hu4Var = zt4Var.d;
            if (hu4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + hu4Var);
            }
            zt4 zt4Var2 = hu4Var.j;
            ArrayList arrayList = hu4Var.n;
            hu4Var.i = true;
            hu4Var.A(true);
            int i = 0;
            hu4Var.i = false;
            if (hu4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(hu4.F(hu4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                et4 et4Var = (et4) it.next();
                                throw null;
                            }
                        } else {
                            xhc.e();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = hu4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    et4 et4Var2 = ((xu4) obj2).b;
                    if (et4Var2 != null) {
                        et4Var2.y = false;
                    }
                }
                Iterator it2 = hu4Var.f(0, 1, new ArrayList(Collections.singletonList(hu4Var.h))).iterator();
                while (it2.hasNext()) {
                    lf3 lf3Var = (lf3) it2.next();
                    ArrayList arrayList3 = lf3Var.c;
                    if (hu4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    lf3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((g0b) obj3).getClass();
                        io2.d(null, arrayList4);
                    }
                    List k = co2.k(co2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((f0b) k.get(i5)).a(lf3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((g0b) arrayList3.get(i6)).getClass();
                    }
                    List k2 = co2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((g0b) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = hu4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    et4 et4Var3 = ((xu4) obj4).b;
                    if (et4Var3 != null && et4Var3.W == null) {
                        hu4Var.g(et4Var3).j();
                    }
                }
                hu4Var.h = null;
                hu4Var.h0();
                if (hu4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + zt4Var2.a + " for  FragmentManager " + hu4Var);
                    return;
                }
                return;
            } else if (zt4Var2.a) {
                if (hu4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                hu4Var.S();
                return;
            } else {
                if (hu4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                hu4Var.g.a();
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
            o18 o18Var = o18.a;
            if (z) {
                if (!z2) {
                    o18Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                o18Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        kt ktVar = this.b;
        if (ktVar == null || !ktVar.isEmpty()) {
            Iterator it = ktVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((zt4) it.next()).a) {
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
