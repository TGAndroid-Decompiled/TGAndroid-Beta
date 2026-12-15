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
public final class vu4 {
    public final yt4 a;
    public final cia b;
    public final et4 c;
    public boolean d = false;
    public int e = -1;

    public vu4(yt4 yt4Var, cia ciaVar, ClassLoader classLoader, cu4 cu4Var, Bundle bundle) {
        this.a = yt4Var;
        this.b = ciaVar;
        uu4 uu4Var = (uu4) bundle.getParcelable("state");
        et4 a = cu4Var.a(uu4Var.a);
        a.e = uu4Var.b;
        a.E = uu4Var.c;
        a.G = uu4Var.d;
        a.H = true;
        a.O = uu4Var.e;
        a.P = uu4Var.f;
        a.Q = uu4Var.h;
        a.T = uu4Var.n;
        a.x = uu4Var.r;
        a.S = uu4Var.s;
        a.R = uu4Var.w;
        a.d0 = r96.values()[uu4Var.x];
        a.n = uu4Var.y;
        a.r = uu4Var.E;
        a.Y = uu4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (iu4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = iu4.K(3);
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
            if (iu4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + et4Var);
            }
            et4Var.b = null;
            ju4 ju4Var = et4Var.M;
            ju4Var.H = false;
            ju4Var.I = false;
            ju4Var.O.g = false;
            ju4Var.u(4);
            this.a.h(et4Var, false);
            return;
        }
        lm4.g(et4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = iu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + et4Var);
        }
        et4 et4Var2 = et4Var.h;
        vu4 vu4Var = null;
        cia ciaVar = this.b;
        if (et4Var2 != null) {
            vu4 vu4Var2 = (vu4) ((HashMap) ciaVar.c).get(et4Var2.e);
            if (vu4Var2 != null) {
                et4Var.n = et4Var.h.e;
                et4Var.h = null;
                vu4Var = vu4Var2;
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
            if (str != null && (vu4Var = (vu4) ((HashMap) ciaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(et4Var);
                sb2.append(" declared target fragment ");
                vrb.b(o40.l(sb2, et4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (vu4Var != null) {
            vu4Var.j();
        }
        iu4 iu4Var = et4Var.K;
        et4Var.L = iu4Var.w;
        et4Var.N = iu4Var.y;
        yt4 yt4Var = this.a;
        yt4Var.q(et4Var, false);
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
                ((mu4) it.next()).a();
            }
            ju4 ju4Var = et4Var.M;
            ju4Var.H = false;
            ju4Var.I = false;
            ju4Var.O.g = false;
            ju4Var.u(0);
            yt4Var.i(et4Var, false);
            return;
        }
        lm4.g(et4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        of3 of3Var;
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
                    iya iyaVar = (iya) it2.next();
                    throw null;
                }
            } else {
                iya iyaVar2 = (iya) it.next();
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
        if (iu4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + et4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = iu4.K(3);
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
            yt4 yt4Var = this.a;
            yt4Var.r(et4Var, false);
            et4Var.M.R();
            et4Var.a = 1;
            et4Var.V = false;
            et4Var.e0.a(new Object());
            et4Var.z(bundle);
            et4Var.b0 = true;
            if (et4Var.V) {
                et4Var.e0.e(q96.ON_CREATE);
                yt4Var.k(et4Var, false);
                return;
            }
            lm4.g(et4Var, " did not call through to super.onCreate()");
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
        if (iu4.K(3)) {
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
                        wu4 wu4Var = xu4.a;
                        xu4.b(new nu4(et4Var, "Attempting to add fragment " + et4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        xu4.a(et4Var).getClass();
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
        et4 w;
        boolean K = iu4.K(3);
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
        cia ciaVar = this.b;
        if (z) {
            ciaVar.c0(et4Var.e, null);
        } else {
            lu4 lu4Var = (lu4) ciaVar.e;
            if (lu4Var.b.containsKey(et4Var.e) && lu4Var.e) {
                z2 = lu4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = et4Var.n;
                if (str != null && (w = ciaVar.w(str)) != null && w.T) {
                    et4Var.h = w;
                }
                et4Var.a = 0;
                return;
            }
        }
        gt4 gt4Var = et4Var.L;
        if (gt4Var != null) {
            z3 = ((lu4) ciaVar.e).f;
        } else {
            Context context = gt4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((lu4) ciaVar.e).c(et4Var, false);
        }
        et4Var.M.l();
        et4Var.e0.e(q96.ON_DESTROY);
        et4Var.a = 0;
        et4Var.V = false;
        et4Var.b0 = false;
        et4Var.A();
        if (et4Var.V) {
            this.a.l(et4Var, false);
            ArrayList z4 = ciaVar.z();
            int size = z4.size();
            while (i < size) {
                Object obj = z4.get(i);
                i++;
                vu4 vu4Var = (vu4) obj;
                if (vu4Var != null) {
                    et4 et4Var2 = vu4Var.c;
                    if (et4Var.e.equals(et4Var2.n)) {
                        et4Var2.h = et4Var;
                        et4Var2.n = null;
                    }
                }
            }
            String str2 = et4Var.n;
            if (str2 != null) {
                et4Var.h = ciaVar.w(str2);
            }
            ciaVar.Q(this);
            return;
        }
        lm4.g(et4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = iu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + et4Var);
        }
        et4Var.M.u(1);
        et4Var.a = 1;
        et4Var.V = false;
        et4Var.B();
        if (et4Var.V) {
            dya dyaVar = ((oh6) new nx8(et4Var.f(), oh6.d).g(oh6.class)).b;
            int i = dyaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((nh6) dyaVar.b[i2]).j();
            }
            et4Var.I = false;
            this.a.C(et4Var, false);
            et4Var.W = null;
            et4Var.f0.i(null);
            et4Var.F = false;
            return;
        }
        lm4.g(et4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = iu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + et4Var);
        }
        et4Var.a = -1;
        et4Var.V = false;
        et4Var.C();
        if (et4Var.V) {
            ju4 ju4Var = et4Var.M;
            if (!ju4Var.J) {
                ju4Var.l();
                et4Var.M = new iu4();
            }
            this.a.m(et4Var, false);
            et4Var.a = -1;
            et4Var.L = null;
            et4Var.N = null;
            et4Var.K = null;
            if (!et4Var.x || et4Var.v()) {
                lu4 lu4Var = (lu4) this.b.e;
                if (lu4Var.b.containsKey(et4Var.e) && lu4Var.e) {
                    z = lu4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (iu4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + et4Var);
            }
            et4Var.s();
            return;
        }
        lm4.g(et4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        et4 et4Var = this.c;
        if (et4Var.E && et4Var.F && !et4Var.I) {
            if (iu4.K(3)) {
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
        cia ciaVar = this.b;
        boolean z = this.d;
        et4 et4Var = this.c;
        if (z) {
            if (iu4.K(2)) {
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
                                if (iu4.K(3)) {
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
                        if (iu4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + et4Var);
                        }
                        ((lu4) ciaVar.e).c(et4Var, true);
                        ciaVar.Q(this);
                        if (iu4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + et4Var);
                        }
                        et4Var.s();
                    }
                    if (et4Var.a0) {
                        iu4 iu4Var = et4Var.K;
                        if (iu4Var != null && et4Var.w && iu4.L(et4Var)) {
                            iu4Var.G = true;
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
        boolean K = iu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + et4Var);
        }
        et4Var.M.u(5);
        et4Var.e0.e(q96.ON_PAUSE);
        et4Var.a = 6;
        et4Var.V = false;
        et4Var.E();
        if (et4Var.V) {
            this.a.o(et4Var, false);
        } else {
            lm4.g(et4Var, " did not call through to super.onPause()");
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
                uu4 uu4Var = (uu4) et4Var.b.getParcelable("state");
                if (uu4Var != null) {
                    et4Var.n = uu4Var.y;
                    et4Var.r = uu4Var.E;
                    et4Var.Y = uu4Var.F;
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
        boolean K = iu4.K(3);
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
            et4Var.e0.e(q96.ON_RESUME);
            ju4 ju4Var = et4Var.M;
            ju4Var.H = false;
            ju4Var.I = false;
            ju4Var.O.g = false;
            ju4Var.u(7);
            this.a.v(et4Var, false);
            this.b.c0(et4Var.e, null);
            et4Var.b = null;
            et4Var.c = null;
            et4Var.d = null;
            return;
        }
        lm4.g(et4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = iu4.K(3);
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
            et4Var.e0.e(q96.ON_START);
            ju4 ju4Var = et4Var.M;
            ju4Var.H = false;
            ju4Var.I = false;
            ju4Var.O.g = false;
            ju4Var.u(5);
            this.a.z(et4Var, false);
            return;
        }
        lm4.g(et4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = iu4.K(3);
        et4 et4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + et4Var);
        }
        ju4 ju4Var = et4Var.M;
        ju4Var.I = true;
        ju4Var.O.g = true;
        ju4Var.u(4);
        et4Var.e0.e(q96.ON_STOP);
        et4Var.a = 4;
        et4Var.V = false;
        et4Var.I();
        if (et4Var.V) {
            this.a.A(et4Var, false);
        } else {
            lm4.g(et4Var, " did not call through to super.onStop()");
        }
    }

    public vu4(yt4 yt4Var, cia ciaVar, et4 et4Var) {
        this.a = yt4Var;
        this.b = ciaVar;
        this.c = et4Var;
    }

    public vu4(yt4 yt4Var, cia ciaVar, et4 et4Var, Bundle bundle) {
        this.a = yt4Var;
        this.b = ciaVar;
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
