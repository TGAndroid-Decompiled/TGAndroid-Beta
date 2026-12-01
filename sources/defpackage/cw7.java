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
public final class cw7 {
    public final Runnable a;
    public final js b = new js();
    public bs4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public cw7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = zv7.a.a(new vv7(this, (byte) 0), new vv7(this, (byte) 1), new wv7(this, (byte) 0), new wv7(this, (byte) 1));
            } else {
                a = xv7.a.a(new wv7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        bs4 bs4Var = this.c;
        if (bs4Var == null) {
            js jsVar = this.b;
            ListIterator listIterator = jsVar.listIterator(jsVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((bs4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            bs4Var = r2;
        }
        this.c = null;
        if (bs4Var != null) {
            js4 js4Var = bs4Var.d;
            if (js4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + js4Var);
            }
            bs4 bs4Var2 = js4Var.j;
            ArrayList arrayList = js4Var.n;
            js4Var.i = true;
            js4Var.A(true);
            int i = 0;
            js4Var.i = false;
            if (js4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(js4.F(js4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                gr4 gr4Var = (gr4) it.next();
                                throw null;
                            }
                        } else {
                            kic.d();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = js4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    gr4 gr4Var2 = ((zs4) obj2).b;
                    if (gr4Var2 != null) {
                        gr4Var2.y = false;
                    }
                }
                Iterator it2 = js4Var.f(0, 1, new ArrayList(Collections.singletonList(js4Var.h))).iterator();
                while (it2.hasNext()) {
                    zd3 zd3Var = (zd3) it2.next();
                    ArrayList arrayList3 = zd3Var.c;
                    if (js4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    zd3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((ota) obj3).getClass();
                        bn2.d(null, arrayList4);
                    }
                    List k = vm2.k(vm2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((nta) k.get(i5)).a(zd3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((ota) arrayList3.get(i6)).getClass();
                    }
                    List k2 = vm2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((ota) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = js4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    gr4 gr4Var3 = ((zs4) obj4).b;
                    if (gr4Var3 != null && gr4Var3.W == null) {
                        js4Var.g(gr4Var3).j();
                    }
                }
                js4Var.h = null;
                js4Var.h0();
                if (js4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + bs4Var2.a + " for  FragmentManager " + js4Var);
                    return;
                }
                return;
            } else if (bs4Var2.a) {
                if (js4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                js4Var.S();
                return;
            } else {
                if (js4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                js4Var.g.a();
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
            xv7 xv7Var = xv7.a;
            if (z) {
                if (!z2) {
                    xv7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                xv7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        js jsVar = this.b;
        if (jsVar == null || !jsVar.isEmpty()) {
            Iterator it = jsVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((bs4) it.next()).a) {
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
