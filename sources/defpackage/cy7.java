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
public final class cy7 {
    public final Runnable a;
    public final xs b = new xs();
    public dt4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public cy7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = zx7.a.a(new vx7(this, (byte) 0), new vx7(this, (byte) 1), new wx7(this, (byte) 0), new wx7(this, (byte) 1));
            } else {
                a = xx7.a.a(new wx7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        dt4 dt4Var = this.c;
        if (dt4Var == null) {
            xs xsVar = this.b;
            ListIterator listIterator = xsVar.listIterator(xsVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((dt4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            dt4Var = r2;
        }
        this.c = null;
        if (dt4Var != null) {
            lt4 lt4Var = dt4Var.d;
            if (lt4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + lt4Var);
            }
            dt4 dt4Var2 = lt4Var.j;
            ArrayList arrayList = lt4Var.n;
            lt4Var.i = true;
            lt4Var.A(true);
            int i = 0;
            lt4Var.i = false;
            if (lt4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(lt4.F(lt4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                is4 is4Var = (is4) it.next();
                                throw null;
                            }
                        } else {
                            ucc.d();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = lt4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    is4 is4Var2 = ((bu4) obj2).b;
                    if (is4Var2 != null) {
                        is4Var2.y = false;
                    }
                }
                Iterator it2 = lt4Var.f(0, 1, new ArrayList(Collections.singletonList(lt4Var.h))).iterator();
                while (it2.hasNext()) {
                    se3 se3Var = (se3) it2.next();
                    ArrayList arrayList3 = se3Var.c;
                    if (lt4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    se3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((vva) obj3).getClass();
                        pn2.d(null, arrayList4);
                    }
                    List k = jn2.k(jn2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((uva) k.get(i5)).a(se3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((vva) arrayList3.get(i6)).getClass();
                    }
                    List k2 = jn2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((vva) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = lt4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    is4 is4Var3 = ((bu4) obj4).b;
                    if (is4Var3 != null && is4Var3.W == null) {
                        lt4Var.g(is4Var3).j();
                    }
                }
                lt4Var.h = null;
                lt4Var.h0();
                if (lt4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + dt4Var2.a + " for  FragmentManager " + lt4Var);
                    return;
                }
                return;
            } else if (dt4Var2.a) {
                if (lt4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                lt4Var.S();
                return;
            } else {
                if (lt4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                lt4Var.g.a();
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
            xx7 xx7Var = xx7.a;
            if (z) {
                if (!z2) {
                    xx7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                xx7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        xs xsVar = this.b;
        if (xsVar == null || !xsVar.isEmpty()) {
            Iterator it = xsVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((dt4) it.next()).a) {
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
