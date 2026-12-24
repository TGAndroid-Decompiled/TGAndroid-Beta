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
    public final xq4 a;
    public final yja b;
    public final et4 c;
    public boolean d = false;
    public int e = -1;

    public uu4(xq4 xq4Var, yja yjaVar, ClassLoader classLoader, bu4 bu4Var, Bundle bundle) {
        this.a = xq4Var;
        this.b = yjaVar;
        tu4 tu4Var = (tu4) bundle.getParcelable("state");
        et4 a = bu4Var.a(tu4Var.a);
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
        a.d0 = da6.values()[tu4Var.x];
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
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + et4Var);
        }
        Bundle bundle = et4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        et4Var.M.R();
        et4Var.a = 3;
        et4Var.V = false;
        et4Var.w();
        if (et4Var.V) {
            if (hu4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + et4Var);
            }
            et4Var.b = null;
            iu4 iu4Var = et4Var.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(4);
            this.a.u(et4Var, false);
            return;
        }
        nm4.e(et4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = hu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + et4Var);
        }
        et4 et4Var2 = et4Var.h;
        uu4 uu4Var = null;
        yja yjaVar = this.b;
        if (et4Var2 != null) {
            uu4 uu4Var2 = (uu4) ((HashMap) yjaVar.c).get(et4Var2.e);
            if (uu4Var2 != null) {
                et4Var.n = et4Var.h.e;
                et4Var.h = null;
                uu4Var = uu4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(et4Var);
                et4 et4Var3 = et4Var.h;
                sb.append(" declared target fragment ");
                sb.append(et4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = et4Var.n;
            if (str != null && (uu4Var = (uu4) ((HashMap) yjaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(et4Var);
                sb2.append(" declared target fragment ");
                cub.b(o40.l(sb2, et4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (uu4Var != null) {
            uu4Var.j();
        }
        hu4 hu4Var = et4Var.K;
        et4Var.L = hu4Var.w;
        et4Var.N = hu4Var.y;
        xq4 xq4Var = this.a;
        xq4Var.L(et4Var, false);
        ArrayList arrayList = et4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bt4) obj).a();
        }
        arrayList.clear();
        et4Var.M.b(et4Var.L, et4Var.h(), et4Var);
        et4Var.a = 0;
        et4Var.V = false;
        et4Var.y(et4Var.L.b);
        if (et4Var.V) {
            Iterator it = et4Var.K.p.iterator();
            while (it.hasNext()) {
                ((lu4) it.next()).a();
            }
            iu4 iu4Var = et4Var.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(0);
            xq4Var.w(et4Var, false);
            return;
        }
        nm4.e(et4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        lf3 lf3Var;
        et4 et4Var = this.c;
        if (et4Var.K == null) {
            return et4Var.a;
        }
        int i = this.e;
        int ordinal = et4Var.d0.ordinal();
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
        if (et4Var.E) {
            boolean z = et4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, et4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (et4Var.G && et4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!et4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = et4Var.W;
        if (viewGroup != null) {
            et4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof lf3) {
                lf3Var = (lf3) tag;
            } else {
                lf3Var = new lf3(viewGroup);
                viewGroup.setTag(2131296663, lf3Var);
            }
            Iterator it = lf3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = lf3Var.c.iterator();
                if (it2.hasNext()) {
                    g0b g0bVar = (g0b) it2.next();
                    throw null;
                }
            } else {
                g0b g0bVar2 = (g0b) it.next();
                throw null;
            }
        }
        if (et4Var.x) {
            if (et4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (et4Var.X && et4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (et4Var.y) {
            i = Math.max(i, 3);
        }
        if (hu4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + et4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = hu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + et4Var);
        }
        Bundle bundle2 = et4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!et4Var.b0) {
            xq4 xq4Var = this.a;
            xq4Var.M(et4Var, false);
            et4Var.M.R();
            et4Var.a = 1;
            et4Var.V = false;
            et4Var.e0.a(new Object());
            et4Var.z(bundle);
            et4Var.b0 = true;
            if (et4Var.V) {
                et4Var.e0.e(ca6.ON_CREATE);
                xq4Var.A(et4Var, false);
                return;
            }
            nm4.e(et4Var, " did not call through to super.onCreate()");
            return;
        }
        et4Var.a = 1;
        et4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        et4 et4Var = this.c;
        if (et4Var.E) {
            return;
        }
        if (hu4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + et4Var);
        }
        Bundle bundle2 = et4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = et4Var.D(bundle);
        ViewGroup viewGroup2 = et4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = et4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) et4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!et4Var.H && !et4Var.G) {
                            try {
                                str = et4Var.K().getResources().getResourceName(et4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(et4Var.P) + " (" + str + ") for fragment " + et4Var);
                        }
                    } else if (!(viewGroup instanceof it4)) {
                        vu4 vu4Var = wu4.a;
                        wu4.b(new mu4(et4Var, "Attempting to add fragment " + et4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        wu4.a(et4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + et4Var + " for a container view with no id");
                }
            }
        }
        et4Var.W = viewGroup;
        et4Var.J(D, viewGroup, bundle);
        et4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        et4 u;
        boolean K = hu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + et4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (et4Var.x && !et4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        yja yjaVar = this.b;
        if (z) {
            yjaVar.c0(et4Var.e, null);
        } else {
            ku4 ku4Var = (ku4) yjaVar.e;
            if (ku4Var.b.containsKey(et4Var.e) && ku4Var.e) {
                z2 = ku4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = et4Var.n;
                if (str != null && (u = yjaVar.u(str)) != null && u.T) {
                    et4Var.h = u;
                }
                et4Var.a = 0;
                return;
            }
        }
        gt4 gt4Var = et4Var.L;
        if (gt4Var != null) {
            z3 = ((ku4) yjaVar.e).f;
        } else {
            Context context = gt4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((ku4) yjaVar.e).c(et4Var, false);
        }
        et4Var.M.l();
        et4Var.e0.e(ca6.ON_DESTROY);
        et4Var.a = 0;
        et4Var.V = false;
        et4Var.b0 = false;
        et4Var.A();
        if (et4Var.V) {
            this.a.F(et4Var, false);
            ArrayList x = yjaVar.x();
            int size = x.size();
            while (i < size) {
                Object obj = x.get(i);
                i++;
                uu4 uu4Var = (uu4) obj;
                if (uu4Var != null) {
                    et4 et4Var2 = uu4Var.c;
                    if (et4Var.e.equals(et4Var2.n)) {
                        et4Var2.h = et4Var;
                        et4Var2.n = null;
                    }
                }
            }
            String str2 = et4Var.n;
            if (str2 != null) {
                et4Var.h = yjaVar.u(str2);
            }
            yjaVar.Q(this);
            return;
        }
        nm4.e(et4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = hu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + et4Var);
        }
        et4Var.M.u(1);
        et4Var.a = 1;
        et4Var.V = false;
        et4Var.B();
        if (et4Var.V) {
            b0b b0bVar = ((ai6) new wh8(et4Var.f(), ai6.d).p0(ai6.class)).b;
            int i = b0bVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((zh6) b0bVar.b[i2]).j();
            }
            et4Var.I = false;
            this.a.X(et4Var, false);
            et4Var.W = null;
            et4Var.f0.i(null);
            et4Var.F = false;
            return;
        }
        nm4.e(et4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = hu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + et4Var);
        }
        et4Var.a = -1;
        et4Var.V = false;
        et4Var.C();
        if (et4Var.V) {
            iu4 iu4Var = et4Var.M;
            if (!iu4Var.J) {
                iu4Var.l();
                et4Var.M = new hu4();
            }
            this.a.G(et4Var, false);
            et4Var.a = -1;
            et4Var.L = null;
            et4Var.N = null;
            et4Var.K = null;
            if (!et4Var.x || et4Var.v()) {
                ku4 ku4Var = (ku4) this.b.e;
                if (ku4Var.b.containsKey(et4Var.e) && ku4Var.e) {
                    z = ku4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (hu4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + et4Var);
            }
            et4Var.s();
            return;
        }
        nm4.e(et4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        et4 et4Var = this.c;
        if (et4Var.E && et4Var.F && !et4Var.I) {
            if (hu4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + et4Var);
            }
            Bundle bundle2 = et4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            et4Var.J(et4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        yja yjaVar = this.b;
        boolean z = this.d;
        et4 et4Var = this.c;
        if (z) {
            if (hu4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + et4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = et4Var.a;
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
                                et4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                et4Var.a = 6;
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
                                et4Var.a = 1;
                                continue;
                            case 2:
                                et4Var.F = false;
                                et4Var.a = 2;
                                continue;
                            case 3:
                                if (hu4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + et4Var);
                                }
                                et4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                et4Var.a = 5;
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
                    if (!z2 && i == -1 && et4Var.x && !et4Var.v()) {
                        if (hu4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + et4Var);
                        }
                        ((ku4) yjaVar.e).c(et4Var, true);
                        yjaVar.Q(this);
                        if (hu4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + et4Var);
                        }
                        et4Var.s();
                    }
                    if (et4Var.a0) {
                        hu4 hu4Var = et4Var.K;
                        if (hu4Var != null && et4Var.w && hu4.L(et4Var)) {
                            hu4Var.G = true;
                        }
                        et4Var.a0 = false;
                        et4Var.M.o();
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
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + et4Var);
        }
        et4Var.M.u(5);
        et4Var.e0.e(ca6.ON_PAUSE);
        et4Var.a = 6;
        et4Var.V = false;
        et4Var.E();
        if (et4Var.V) {
            this.a.K(et4Var, false);
        } else {
            nm4.e(et4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        et4 et4Var = this.c;
        Bundle bundle = et4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (et4Var.b.getBundle("savedInstanceState") == null) {
                et4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                et4Var.c = et4Var.b.getSparseParcelableArray("viewState");
                et4Var.d = et4Var.b.getBundle("viewRegistryState");
                tu4 tu4Var = (tu4) et4Var.b.getParcelable("state");
                if (tu4Var != null) {
                    et4Var.n = tu4Var.y;
                    et4Var.r = tu4Var.E;
                    et4Var.Y = tu4Var.F;
                }
                if (!et4Var.Y) {
                    et4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + et4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = hu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + et4Var);
        }
        dt4 dt4Var = et4Var.Z;
        if (dt4Var == null) {
            view = null;
        } else {
            view = dt4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        et4Var.j().i = null;
        et4Var.M.R();
        et4Var.M.A(true);
        et4Var.a = 7;
        et4Var.V = false;
        et4Var.F();
        if (et4Var.V) {
            et4Var.e0.e(ca6.ON_RESUME);
            iu4 iu4Var = et4Var.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(7);
            this.a.Q(et4Var, false);
            this.b.c0(et4Var.e, null);
            et4Var.b = null;
            et4Var.c = null;
            et4Var.d = null;
            return;
        }
        nm4.e(et4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = hu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + et4Var);
        }
        et4Var.M.R();
        et4Var.M.A(true);
        et4Var.a = 5;
        et4Var.V = false;
        et4Var.H();
        if (et4Var.V) {
            et4Var.e0.e(ca6.ON_START);
            iu4 iu4Var = et4Var.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(5);
            this.a.U(et4Var, false);
            return;
        }
        nm4.e(et4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = hu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + et4Var);
        }
        iu4 iu4Var = et4Var.M;
        iu4Var.I = true;
        iu4Var.O.g = true;
        iu4Var.u(4);
        et4Var.e0.e(ca6.ON_STOP);
        et4Var.a = 4;
        et4Var.V = false;
        et4Var.I();
        if (et4Var.V) {
            this.a.W(et4Var, false);
        } else {
            nm4.e(et4Var, " did not call through to super.onStop()");
        }
    }

    public uu4(xq4 xq4Var, yja yjaVar, et4 et4Var) {
        this.a = xq4Var;
        this.b = yjaVar;
        this.c = et4Var;
    }

    public uu4(xq4 xq4Var, yja yjaVar, et4 et4Var, Bundle bundle) {
        this.a = xq4Var;
        this.b = yjaVar;
        this.c = et4Var;
        et4Var.c = null;
        et4Var.d = null;
        et4Var.J = 0;
        et4Var.F = false;
        et4Var.w = false;
        et4 et4Var2 = et4Var.h;
        et4Var.n = et4Var2 != null ? et4Var2.e : null;
        et4Var.h = null;
        et4Var.b = bundle;
        et4Var.f = bundle.getBundle("arguments");
    }
}
