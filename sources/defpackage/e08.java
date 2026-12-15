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
public final class e08 {
    public final Runnable a;
    public final kt b = new kt();
    public au4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public e08(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = b08.a.a(new xz7(this, (byte) 0), new xz7(this, (byte) 1), new yz7(this, (byte) 0), new yz7(this, (byte) 1));
            } else {
                a = zz7.a.a(new yz7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        au4 au4Var = this.c;
        if (au4Var == null) {
            kt ktVar = this.b;
            ListIterator listIterator = ktVar.listIterator(ktVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((au4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            au4Var = r2;
        }
        this.c = null;
        if (au4Var != null) {
            iu4 iu4Var = au4Var.d;
            if (iu4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + iu4Var);
            }
            au4 au4Var2 = iu4Var.j;
            ArrayList arrayList = iu4Var.n;
            iu4Var.i = true;
            iu4Var.A(true);
            int i = 0;
            iu4Var.i = false;
            if (iu4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(iu4.F(iu4Var.h));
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
                            pfc.e();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = iu4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    et4 et4Var2 = ((yu4) obj2).b;
                    if (et4Var2 != null) {
                        et4Var2.y = false;
                    }
                }
                Iterator it2 = iu4Var.f(0, 1, new ArrayList(Collections.singletonList(iu4Var.h))).iterator();
                while (it2.hasNext()) {
                    of3 of3Var = (of3) it2.next();
                    ArrayList arrayList3 = of3Var.c;
                    if (iu4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    of3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((gya) obj3).getClass();
                        ko2.d(null, arrayList4);
                    }
                    List k = eo2.k(eo2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((fya) k.get(i5)).a(of3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((gya) arrayList3.get(i6)).getClass();
                    }
                    List k2 = eo2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((gya) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = iu4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    et4 et4Var3 = ((yu4) obj4).b;
                    if (et4Var3 != null && et4Var3.W == null) {
                        iu4Var.g(et4Var3).j();
                    }
                }
                iu4Var.h = null;
                iu4Var.h0();
                if (iu4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + au4Var2.a + " for  FragmentManager " + iu4Var);
                    return;
                }
                return;
            } else if (au4Var2.a) {
                if (iu4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                iu4Var.S();
                return;
            } else {
                if (iu4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                iu4Var.g.a();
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
            zz7 zz7Var = zz7.a;
            if (z) {
                if (!z2) {
                    zz7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                zz7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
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
                } else if (((au4) it.next()).a) {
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
