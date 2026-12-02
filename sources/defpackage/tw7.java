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
public final class tw7 {
    public final Runnable a;
    public final ws b = new ws();
    public us4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public tw7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = qw7.a.a(new mw7(this, (byte) 0), new mw7(this, (byte) 1), new nw7(this, (byte) 0), new nw7(this, (byte) 1));
            } else {
                a = ow7.a.a(new nw7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    public final void a() {
        ?? r2;
        us4 us4Var = this.c;
        if (us4Var == null) {
            ws wsVar = this.b;
            ListIterator listIterator = wsVar.listIterator(wsVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((us4) r2).a) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            us4Var = r2;
        }
        this.c = null;
        if (us4Var != null) {
            ct4 ct4Var = us4Var.d;
            if (ct4.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + ct4Var);
            }
            us4 us4Var2 = ct4Var.j;
            ArrayList arrayList = ct4Var.n;
            ct4Var.i = true;
            ct4Var.A(true);
            int i = 0;
            ct4Var.i = false;
            if (ct4Var.h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(ct4.F(ct4Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                zr4 zr4Var = (zr4) it.next();
                                throw null;
                            }
                        } else {
                            rkc.c();
                            return;
                        }
                    }
                }
                ArrayList arrayList2 = ct4Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    zr4 zr4Var2 = ((st4) obj2).b;
                    if (zr4Var2 != null) {
                        zr4Var2.y = false;
                    }
                }
                Iterator it2 = ct4Var.f(0, 1, new ArrayList(Collections.singletonList(ct4Var.h))).iterator();
                while (it2.hasNext()) {
                    se3 se3Var = (se3) it2.next();
                    ArrayList arrayList3 = se3Var.c;
                    if (ct4.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    se3Var.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((iua) obj3).getClass();
                        pn2.d(null, arrayList4);
                    }
                    List k = jn2.k(jn2.m(arrayList4));
                    int size4 = k.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((hua) k.get(i5)).a(se3Var.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((iua) arrayList3.get(i6)).getClass();
                    }
                    List k2 = jn2.k(arrayList3);
                    if (k2.size() > 0) {
                        ((iua) k2.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = ct4Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    zr4 zr4Var3 = ((st4) obj4).b;
                    if (zr4Var3 != null && zr4Var3.W == null) {
                        ct4Var.g(zr4Var3).j();
                    }
                }
                ct4Var.h = null;
                ct4Var.h0();
                if (ct4.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + us4Var2.a + " for  FragmentManager " + ct4Var);
                    return;
                }
                return;
            } else if (us4Var2.a) {
                if (ct4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                ct4Var.S();
                return;
            } else {
                if (ct4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                ct4Var.g.a();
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
            ow7 ow7Var = ow7.a;
            if (z) {
                if (!z2) {
                    ow7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (z2) {
                ow7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        ws wsVar = this.b;
        if (wsVar == null || !wsVar.isEmpty()) {
            Iterator it = wsVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((us4) it.next()).a) {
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
