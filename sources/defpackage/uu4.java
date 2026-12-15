package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class uu4 {
    public final xt4 a;
    public final zha b;
    public final dt4 c;
    public boolean d = false;
    public int e = -1;

    public uu4(xt4 xt4Var, zha zhaVar, ClassLoader classLoader, bu4 bu4Var, Bundle bundle) {
        this.a = xt4Var;
        this.b = zhaVar;
        tu4 tu4Var = (tu4) bundle.getParcelable("state");
        dt4 a = bu4Var.a(tu4Var.a);
        a.e = tu4Var.b;
        a.E = tu4Var.c;
        a.G = tu4Var.d;
        a.H = true;
        a.O = tu4Var.e;
        a.P = tu4Var.f;
        a.Q = tu4Var.h;
        a.T = tu4Var.n;
        a.x = tu4Var.r;
        a.S = tu4Var.s;
        a.R = tu4Var.w;
        a.d0 = o96.values()[tu4Var.x];
        a.n = tu4Var.y;
        a.r = tu4Var.E;
        a.Y = tu4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (hu4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + dt4Var);
        }
        Bundle bundle = dt4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        dt4Var.M.R();
        dt4Var.a = 3;
        dt4Var.V = false;
        dt4Var.w();
        if (dt4Var.V) {
            if (hu4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + dt4Var);
            }
            dt4Var.b = null;
            iu4 iu4Var = dt4Var.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(4);
            this.a.h(dt4Var, false);
            return;
        }
        km4.g(dt4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + dt4Var);
        }
        dt4 dt4Var2 = dt4Var.h;
        uu4 uu4Var = null;
        zha zhaVar = this.b;
        if (dt4Var2 != null) {
            uu4 uu4Var2 = (uu4) ((HashMap) zhaVar.c).get(dt4Var2.e);
            if (uu4Var2 != null) {
                dt4Var.n = dt4Var.h.e;
                dt4Var.h = null;
                uu4Var = uu4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(dt4Var);
                dt4 dt4Var3 = dt4Var.h;
                sb.append(" declared target fragment ");
                sb.append(dt4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = dt4Var.n;
            if (str != null && (uu4Var = (uu4) ((HashMap) zhaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(dt4Var);
                sb2.append(" declared target fragment ");
                prb.b(o40.l(sb2, dt4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (uu4Var != null) {
            uu4Var.j();
        }
        hu4 hu4Var = dt4Var.K;
        dt4Var.L = hu4Var.w;
        dt4Var.N = hu4Var.y;
        xt4 xt4Var = this.a;
        xt4Var.q(dt4Var, false);
        ArrayList arrayList = dt4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((at4) obj).a();
        }
        arrayList.clear();
        dt4Var.M.b(dt4Var.L, dt4Var.h(), dt4Var);
        dt4Var.a = 0;
        dt4Var.V = false;
        dt4Var.y(dt4Var.L.b);
        if (dt4Var.V) {
            Iterator it = dt4Var.K.p.iterator();
            while (it.hasNext()) {
                ((lu4) it.next()).a();
            }
            iu4 iu4Var = dt4Var.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(0);
            xt4Var.i(dt4Var, false);
            return;
        }
        km4.g(dt4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        of3 of3Var;
        dt4 dt4Var = this.c;
        if (dt4Var.K == null) {
            return dt4Var.a;
        }
        int i = this.e;
        int ordinal = dt4Var.d0.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        i = Math.min(i, -1);
                    }
                } else {
                    i = Math.min(i, 5);
                }
            } else {
                i = Math.min(i, 1);
            }
        } else {
            i = Math.min(i, 0);
        }
        if (dt4Var.E) {
            boolean z = dt4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, dt4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (dt4Var.G && dt4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!dt4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = dt4Var.W;
        if (viewGroup != null) {
            dt4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof of3) {
                of3Var = (of3) tag;
            } else {
                of3Var = new of3(viewGroup);
                viewGroup.setTag(2131296663, of3Var);
            }
            Iterator it = of3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = of3Var.c.iterator();
                if (it2.hasNext()) {
                    fya fyaVar = (fya) it2.next();
                    throw null;
                }
            } else {
                fya fyaVar2 = (fya) it.next();
                throw null;
            }
        }
        if (dt4Var.x) {
            if (dt4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (dt4Var.X && dt4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (dt4Var.y) {
            i = Math.max(i, 3);
        }
        if (hu4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + dt4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + dt4Var);
        }
        Bundle bundle2 = dt4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!dt4Var.b0) {
            xt4 xt4Var = this.a;
            xt4Var.r(dt4Var, false);
            dt4Var.M.R();
            dt4Var.a = 1;
            dt4Var.V = false;
            dt4Var.e0.a(new Object());
            dt4Var.z(bundle);
            dt4Var.b0 = true;
            if (dt4Var.V) {
                dt4Var.e0.e(n96.ON_CREATE);
                xt4Var.k(dt4Var, false);
                return;
            }
            km4.g(dt4Var, " did not call through to super.onCreate()");
            return;
        }
        dt4Var.a = 1;
        dt4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        dt4 dt4Var = this.c;
        if (dt4Var.E) {
            return;
        }
        if (hu4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + dt4Var);
        }
        Bundle bundle2 = dt4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = dt4Var.D(bundle);
        ViewGroup viewGroup2 = dt4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = dt4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) dt4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!dt4Var.H && !dt4Var.G) {
                            try {
                                str = dt4Var.K().getResources().getResourceName(dt4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(dt4Var.P) + " (" + str + ") for fragment " + dt4Var);
                        }
                    } else if (!(viewGroup instanceof ht4)) {
                        vu4 vu4Var = wu4.a;
                        wu4.b(new mu4(dt4Var, "Attempting to add fragment " + dt4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        wu4.a(dt4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + dt4Var + " for a container view with no id");
                }
            }
        }
        dt4Var.W = viewGroup;
        dt4Var.J(D, viewGroup, bundle);
        dt4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        dt4 w;
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + dt4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (dt4Var.x && !dt4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        zha zhaVar = this.b;
        if (z) {
            zhaVar.c0(dt4Var.e, null);
        } else {
            ku4 ku4Var = (ku4) zhaVar.e;
            if (ku4Var.b.containsKey(dt4Var.e) && ku4Var.e) {
                z2 = ku4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = dt4Var.n;
                if (str != null && (w = zhaVar.w(str)) != null && w.T) {
                    dt4Var.h = w;
                }
                dt4Var.a = 0;
                return;
            }
        }
        ft4 ft4Var = dt4Var.L;
        if (ft4Var != null) {
            z3 = ((ku4) zhaVar.e).f;
        } else {
            Context context = ft4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((ku4) zhaVar.e).c(dt4Var, false);
        }
        dt4Var.M.l();
        dt4Var.e0.e(n96.ON_DESTROY);
        dt4Var.a = 0;
        dt4Var.V = false;
        dt4Var.b0 = false;
        dt4Var.A();
        if (dt4Var.V) {
            this.a.l(dt4Var, false);
            ArrayList z4 = zhaVar.z();
            int size = z4.size();
            while (i < size) {
                Object obj = z4.get(i);
                i++;
                uu4 uu4Var = (uu4) obj;
                if (uu4Var != null) {
                    dt4 dt4Var2 = uu4Var.c;
                    if (dt4Var.e.equals(dt4Var2.n)) {
                        dt4Var2.h = dt4Var;
                        dt4Var2.n = null;
                    }
                }
            }
            String str2 = dt4Var.n;
            if (str2 != null) {
                dt4Var.h = zhaVar.w(str2);
            }
            zhaVar.Q(this);
            return;
        }
        km4.g(dt4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + dt4Var);
        }
        dt4Var.M.u(1);
        dt4Var.a = 1;
        dt4Var.V = false;
        dt4Var.B();
        if (dt4Var.V) {
            aya ayaVar = ((lh6) new kx8(dt4Var.f(), lh6.d).g(lh6.class)).b;
            int i = ayaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((kh6) ayaVar.b[i2]).j();
            }
            dt4Var.I = false;
            this.a.C(dt4Var, false);
            dt4Var.W = null;
            dt4Var.f0.i(null);
            dt4Var.F = false;
            return;
        }
        km4.g(dt4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + dt4Var);
        }
        dt4Var.a = -1;
        dt4Var.V = false;
        dt4Var.C();
        if (dt4Var.V) {
            iu4 iu4Var = dt4Var.M;
            if (!iu4Var.J) {
                iu4Var.l();
                dt4Var.M = new hu4();
            }
            this.a.m(dt4Var, false);
            dt4Var.a = -1;
            dt4Var.L = null;
            dt4Var.N = null;
            dt4Var.K = null;
            if (!dt4Var.x || dt4Var.v()) {
                ku4 ku4Var = (ku4) this.b.e;
                if (ku4Var.b.containsKey(dt4Var.e) && ku4Var.e) {
                    z = ku4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (hu4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + dt4Var);
            }
            dt4Var.s();
            return;
        }
        km4.g(dt4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        dt4 dt4Var = this.c;
        if (dt4Var.E && dt4Var.F && !dt4Var.I) {
            if (hu4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + dt4Var);
            }
            Bundle bundle2 = dt4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            dt4Var.J(dt4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        zha zhaVar = this.b;
        boolean z = this.d;
        dt4 dt4Var = this.c;
        if (z) {
            if (hu4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + dt4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = dt4Var.a;
                if (c != i) {
                    if (c > i) {
                        switch (i + 1) {
                            case 0:
                                b();
                                continue;
                            case 1:
                                d();
                                continue;
                            case 2:
                                i();
                                e();
                                continue;
                            case 3:
                                a();
                                continue;
                            case 4:
                                dt4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                dt4Var.a = 6;
                                continue;
                            case 7:
                                m();
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        switch (i - 1) {
                            case -1:
                                h();
                                continue;
                            case 0:
                                f();
                                continue;
                            case 1:
                                g();
                                dt4Var.a = 1;
                                continue;
                            case 2:
                                dt4Var.F = false;
                                dt4Var.a = 2;
                                continue;
                            case 3:
                                if (hu4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + dt4Var);
                                }
                                dt4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                dt4Var.a = 5;
                                continue;
                            case 6:
                                k();
                                continue;
                            default:
                                continue;
                        }
                    }
                    z2 = true;
                } else {
                    if (!z2 && i == -1 && dt4Var.x && !dt4Var.v()) {
                        if (hu4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + dt4Var);
                        }
                        ((ku4) zhaVar.e).c(dt4Var, true);
                        zhaVar.Q(this);
                        if (hu4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + dt4Var);
                        }
                        dt4Var.s();
                    }
                    if (dt4Var.a0) {
                        hu4 hu4Var = dt4Var.K;
                        if (hu4Var != null && dt4Var.w && hu4.L(dt4Var)) {
                            hu4Var.G = true;
                        }
                        dt4Var.a0 = false;
                        dt4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + dt4Var);
        }
        dt4Var.M.u(5);
        dt4Var.e0.e(n96.ON_PAUSE);
        dt4Var.a = 6;
        dt4Var.V = false;
        dt4Var.E();
        if (dt4Var.V) {
            this.a.o(dt4Var, false);
        } else {
            km4.g(dt4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        dt4 dt4Var = this.c;
        Bundle bundle = dt4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (dt4Var.b.getBundle("savedInstanceState") == null) {
                dt4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                dt4Var.c = dt4Var.b.getSparseParcelableArray("viewState");
                dt4Var.d = dt4Var.b.getBundle("viewRegistryState");
                tu4 tu4Var = (tu4) dt4Var.b.getParcelable("state");
                if (tu4Var != null) {
                    dt4Var.n = tu4Var.y;
                    dt4Var.r = tu4Var.E;
                    dt4Var.Y = tu4Var.F;
                }
                if (!dt4Var.Y) {
                    dt4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + dt4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + dt4Var);
        }
        ct4 ct4Var = dt4Var.Z;
        if (ct4Var == null) {
            view = null;
        } else {
            view = ct4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        dt4Var.j().i = null;
        dt4Var.M.R();
        dt4Var.M.A(true);
        dt4Var.a = 7;
        dt4Var.V = false;
        dt4Var.F();
        if (dt4Var.V) {
            dt4Var.e0.e(n96.ON_RESUME);
            iu4 iu4Var = dt4Var.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(7);
            this.a.v(dt4Var, false);
            this.b.c0(dt4Var.e, null);
            dt4Var.b = null;
            dt4Var.c = null;
            dt4Var.d = null;
            return;
        }
        km4.g(dt4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + dt4Var);
        }
        dt4Var.M.R();
        dt4Var.M.A(true);
        dt4Var.a = 5;
        dt4Var.V = false;
        dt4Var.H();
        if (dt4Var.V) {
            dt4Var.e0.e(n96.ON_START);
            iu4 iu4Var = dt4Var.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(5);
            this.a.z(dt4Var, false);
            return;
        }
        km4.g(dt4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = hu4.K(3);
        dt4 dt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + dt4Var);
        }
        iu4 iu4Var = dt4Var.M;
        iu4Var.I = true;
        iu4Var.O.g = true;
        iu4Var.u(4);
        dt4Var.e0.e(n96.ON_STOP);
        dt4Var.a = 4;
        dt4Var.V = false;
        dt4Var.I();
        if (dt4Var.V) {
            this.a.A(dt4Var, false);
        } else {
            km4.g(dt4Var, " did not call through to super.onStop()");
        }
    }

    public uu4(xt4 xt4Var, zha zhaVar, dt4 dt4Var) {
        this.a = xt4Var;
        this.b = zhaVar;
        this.c = dt4Var;
    }

    public uu4(xt4 xt4Var, zha zhaVar, dt4 dt4Var, Bundle bundle) {
        this.a = xt4Var;
        this.b = zhaVar;
        this.c = dt4Var;
        dt4Var.c = null;
        dt4Var.d = null;
        dt4Var.J = 0;
        dt4Var.F = false;
        dt4Var.w = false;
        dt4 dt4Var2 = dt4Var.h;
        dt4Var.n = dt4Var2 != null ? dt4Var2.e : null;
        dt4Var.h = null;
        dt4Var.b = bundle;
        dt4Var.f = bundle.getBundle("arguments");
    }
}
