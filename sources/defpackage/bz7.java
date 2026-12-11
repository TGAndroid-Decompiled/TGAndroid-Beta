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
public final class bz7 {
    public final Runnable a;
    public final jt b = new jt();
    public kt4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public bz7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = yy7.a.a(new uy7(this, (byte) 0), new uy7(this, (byte) 1), new vy7(this, (byte) 0), new vy7(this, (byte) 1));
            } else {
                a = wy7.a.a(new vy7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        kt4 kt4Var = this.c;
        if (kt4Var == null) {
            jt jtVar = this.b;
            ListIterator listIterator = jtVar.listIterator(jtVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((kt4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            kt4Var = r2;
        }
        this.c = null;
        if (kt4Var != null) {
            st4 st4Var = kt4Var.d;
            if (st4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + st4Var);
            }
            kt4 kt4Var2 = st4Var.j;
            ArrayList arrayList = st4Var.n;
            st4Var.i = true;
            st4Var.A(true);
            int i = 0;
            st4Var.i = false;
            if (st4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(st4.F(st4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                os4 os4Var = (os4) it.next();
                                throw null;
                            }
                        } else {
                            odc.d();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = st4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    os4 os4Var2 = ((iu4) obj2).b;
                    if (os4Var2 != null) {
                        os4Var2.y = false;
                    }
                }
                Iterator it2 = st4Var.f(0, 1, new ArrayList(Collections.singletonList(st4Var.h))).iterator();
                while (it2.hasNext()) {
                    bf3 bf3Var = (bf3) it2.next();
                    ArrayList arrayList3 = bf3Var.c;
                    if (st4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    bf3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((twa) obj3).getClass();
                        yn2.d(null, arrayList4);
                    }
                    List k = sn2.k(sn2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((swa) k.get(i5)).a(bf3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((twa) arrayList3.get(i6)).getClass();
                    }
                    List k2 = sn2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((twa) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = st4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    os4 os4Var3 = ((iu4) obj4).b;
                    if (os4Var3 != null && os4Var3.W == null) {
                        st4Var.g(os4Var3).j();
                    }
                }
                st4Var.h = null;
                st4Var.h0();
                if (st4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + kt4Var2.a + " for  FragmentManager " + st4Var);
                    return;
                }
                return;
            } else if (kt4Var2.a) {
                if (st4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                st4Var.S();
                return;
            } else {
                if (st4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                st4Var.g.a();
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
            wy7 wy7Var = wy7.a;
            if (z) {
                if (!z2) {
                    wy7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                wy7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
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
                } else if (((kt4) it.next()).a) {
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
