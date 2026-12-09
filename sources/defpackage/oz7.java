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
public final class oz7 {
    public final Runnable a;
    public final jt b = new jt();
    public mt4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public oz7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = lz7.a.a(new hz7(this, (byte) 0), new hz7(this, (byte) 1), new iz7(this, (byte) 0), new iz7(this, (byte) 1));
            } else {
                a = jz7.a.a(new iz7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        mt4 mt4Var = this.c;
        if (mt4Var == null) {
            jt jtVar = this.b;
            ListIterator listIterator = jtVar.listIterator(jtVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((mt4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            mt4Var = r2;
        }
        this.c = null;
        if (mt4Var != null) {
            ut4 ut4Var = mt4Var.d;
            if (ut4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + ut4Var);
            }
            mt4 mt4Var2 = ut4Var.j;
            ArrayList arrayList = ut4Var.n;
            ut4Var.i = true;
            ut4Var.A(true);
            int i = 0;
            ut4Var.i = false;
            if (ut4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(ut4.F(ut4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                qs4 qs4Var = (qs4) it.next();
                                throw null;
                            }
                        } else {
                            ffc.d();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = ut4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    qs4 qs4Var2 = ((ku4) obj2).b;
                    if (qs4Var2 != null) {
                        qs4Var2.y = false;
                    }
                }
                Iterator it2 = ut4Var.f(0, 1, new ArrayList(Collections.singletonList(ut4Var.h))).iterator();
                while (it2.hasNext()) {
                    df3 df3Var = (df3) it2.next();
                    ArrayList arrayList3 = df3Var.c;
                    if (ut4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    df3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((zwa) obj3).getClass();
                        yn2.d(null, arrayList4);
                    }
                    List k = sn2.k(sn2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((ywa) k.get(i5)).a(df3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((zwa) arrayList3.get(i6)).getClass();
                    }
                    List k2 = sn2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((zwa) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = ut4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    qs4 qs4Var3 = ((ku4) obj4).b;
                    if (qs4Var3 != null && qs4Var3.W == null) {
                        ut4Var.g(qs4Var3).j();
                    }
                }
                ut4Var.h = null;
                ut4Var.h0();
                if (ut4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + mt4Var2.a + " for  FragmentManager " + ut4Var);
                    return;
                }
                return;
            } else if (mt4Var2.a) {
                if (ut4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                ut4Var.S();
                return;
            } else {
                if (ut4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                ut4Var.g.a();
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
            jz7 jz7Var = jz7.a;
            if (z) {
                if (!z2) {
                    jz7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                jz7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        jt jtVar = this.b;
        if (jtVar == null || !jtVar.isEmpty()) {
            Iterator it = jtVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((mt4) it.next()).a) {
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
