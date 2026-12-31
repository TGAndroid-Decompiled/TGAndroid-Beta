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
public final class tx7 {
    public final Runnable a;
    public final wt b = new wt();
    public gs4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public tx7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = qx7.a.a(new mx7(this, (byte) 0), new mx7(this, (byte) 1), new nx7(this, (byte) 0), new nx7(this, (byte) 1));
            } else {
                a = ox7.a.a(new nx7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        gs4 gs4Var = this.c;
        if (gs4Var == null) {
            wt wtVar = this.b;
            ListIterator listIterator = wtVar.listIterator(wtVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((gs4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            gs4Var = r2;
        }
        this.c = null;
        if (gs4Var != null) {
            os4 os4Var = gs4Var.d;
            if (os4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + os4Var);
            }
            gs4 gs4Var2 = os4Var.j;
            ArrayList arrayList = os4Var.n;
            os4Var.i = true;
            os4Var.A(true);
            int i = 0;
            os4Var.i = false;
            if (os4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(os4.F(os4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                mr4 mr4Var = (mr4) it.next();
                                throw null;
                            }
                        } else {
                            v8f.e();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = os4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    mr4 mr4Var2 = ((et4) obj2).b;
                    if (mr4Var2 != null) {
                        mr4Var2.y = false;
                    }
                }
                Iterator it2 = os4Var.f(0, 1, new ArrayList(Collections.singletonList(os4Var.h))).iterator();
                while (it2.hasNext()) {
                    xd3 xd3Var = (xd3) it2.next();
                    ArrayList arrayList3 = xd3Var.c;
                    if (os4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    xd3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((ura) obj3).getClass();
                        fm2.d(null, arrayList4);
                    }
                    List k = zl2.k(zl2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((tra) k.get(i5)).a(xd3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((ura) arrayList3.get(i6)).getClass();
                    }
                    List k2 = zl2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((ura) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = os4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    mr4 mr4Var3 = ((et4) obj4).b;
                    if (mr4Var3 != null && mr4Var3.Z == null) {
                        os4Var.g(mr4Var3).j();
                    }
                }
                os4Var.h = null;
                os4Var.h0();
                if (os4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + gs4Var2.a + " for  FragmentManager " + os4Var);
                    return;
                }
                return;
            } else if (gs4Var2.a) {
                if (os4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                os4Var.S();
                return;
            } else {
                if (os4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                os4Var.g.a();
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
            ox7 ox7Var = ox7.a;
            if (z) {
                if (!z2) {
                    ox7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                ox7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        wt wtVar = this.b;
        if (wtVar == null || !wtVar.isEmpty()) {
            Iterator it = wtVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((gs4) it.next()).a) {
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
