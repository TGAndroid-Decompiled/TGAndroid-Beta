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
public final class dw7 {
    public final Runnable a;
    public final js b = new js();
    public as4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public dw7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = aw7.a.a(new wv7(this, (byte) 0), new wv7(this, (byte) 1), new xv7(this, (byte) 0), new xv7(this, (byte) 1));
            } else {
                a = yv7.a.a(new xv7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        as4 as4Var = this.c;
        if (as4Var == null) {
            js jsVar = this.b;
            ListIterator listIterator = jsVar.listIterator(jsVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((as4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            as4Var = r2;
        }
        this.c = null;
        if (as4Var != null) {
            is4 is4Var = as4Var.d;
            if (is4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + is4Var);
            }
            as4 as4Var2 = is4Var.j;
            ArrayList arrayList = is4Var.n;
            is4Var.i = true;
            is4Var.A(true);
            int i = 0;
            is4Var.i = false;
            if (is4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(is4.F(is4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                fr4 fr4Var = (fr4) it.next();
                                throw null;
                            }
                        } else {
                            nic.d();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = is4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    fr4 fr4Var2 = ((ys4) obj2).b;
                    if (fr4Var2 != null) {
                        fr4Var2.y = false;
                    }
                }
                Iterator it2 = is4Var.f(0, 1, new ArrayList(Collections.singletonList(is4Var.h))).iterator();
                while (it2.hasNext()) {
                    zd3 zd3Var = (zd3) it2.next();
                    ArrayList arrayList3 = zd3Var.c;
                    if (is4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    zd3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((pta) obj3).getClass();
                        bn2.d(null, arrayList4);
                    }
                    List k = vm2.k(vm2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((ota) k.get(i5)).a(zd3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((pta) arrayList3.get(i6)).getClass();
                    }
                    List k2 = vm2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((pta) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = is4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    fr4 fr4Var3 = ((ys4) obj4).b;
                    if (fr4Var3 != null && fr4Var3.W == null) {
                        is4Var.g(fr4Var3).j();
                    }
                }
                is4Var.h = null;
                is4Var.h0();
                if (is4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + as4Var2.a + " for  FragmentManager " + is4Var);
                    return;
                }
                return;
            } else if (as4Var2.a) {
                if (is4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                is4Var.S();
                return;
            } else {
                if (is4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                is4Var.g.a();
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
            yv7 yv7Var = yv7.a;
            if (z) {
                if (!z2) {
                    yv7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                yv7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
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
                } else if (((as4) it.next()).a) {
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
