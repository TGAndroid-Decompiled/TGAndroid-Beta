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
public final class b28 {
    public final Runnable a;
    public final vt b = new vt();
    public uu4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public b28(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = y18.a.a(new u18(this, (byte) 0), new u18(this, (byte) 1), new v18(this, (byte) 0), new v18(this, (byte) 1));
            } else {
                a = w18.a.a(new v18(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        uu4 uu4Var = this.c;
        if (uu4Var == null) {
            vt vtVar = this.b;
            ListIterator listIterator = vtVar.listIterator(vtVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((uu4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            uu4Var = r2;
        }
        this.c = null;
        if (uu4Var != null) {
            cv4 cv4Var = uu4Var.d;
            if (cv4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + cv4Var);
            }
            uu4 uu4Var2 = cv4Var.j;
            ArrayList arrayList = cv4Var.n;
            cv4Var.i = true;
            cv4Var.A(true);
            int i = 0;
            cv4Var.i = false;
            if (cv4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(cv4.F(cv4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                au4 au4Var = (au4) it.next();
                                throw null;
                            }
                        } else {
                            cze.e();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = cv4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    au4 au4Var2 = ((sv4) obj2).b;
                    if (au4Var2 != null) {
                        au4Var2.y = false;
                    }
                }
                Iterator it2 = cv4Var.f(0, 1, new ArrayList(Collections.singletonList(cv4Var.h))).iterator();
                while (it2.hasNext()) {
                    of3 of3Var = (of3) it2.next();
                    ArrayList arrayList3 = of3Var.c;
                    if (cv4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    of3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((mya) obj3).getClass();
                        tn2.d(null, arrayList4);
                    }
                    List k = nn2.k(nn2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((lya) k.get(i5)).a(of3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((mya) arrayList3.get(i6)).getClass();
                    }
                    List k2 = nn2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((mya) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = cv4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    au4 au4Var3 = ((sv4) obj4).b;
                    if (au4Var3 != null && au4Var3.Z == null) {
                        cv4Var.g(au4Var3).j();
                    }
                }
                cv4Var.h = null;
                cv4Var.h0();
                if (cv4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + uu4Var2.a + " for  FragmentManager " + cv4Var);
                    return;
                }
                return;
            } else if (uu4Var2.a) {
                if (cv4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                cv4Var.S();
                return;
            } else {
                if (cv4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                cv4Var.g.a();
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
            w18 w18Var = w18.a;
            if (z) {
                if (!z2) {
                    w18Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                w18Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        vt vtVar = this.b;
        if (vtVar == null || !vtVar.isEmpty()) {
            Iterator it = vtVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((uu4) it.next()).a) {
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
