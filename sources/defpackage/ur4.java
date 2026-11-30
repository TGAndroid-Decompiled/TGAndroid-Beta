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
public final class ur4 {
    public final rn4 a;
    public final hba b;
    public final eq4 c;
    public boolean d = false;
    public int e = -1;

    public ur4(rn4 rn4Var, hba hbaVar, ClassLoader classLoader, br4 br4Var, Bundle bundle) {
        this.a = rn4Var;
        this.b = hbaVar;
        tr4 tr4Var = (tr4) bundle.getParcelable("state");
        eq4 a = br4Var.a(tr4Var.a);
        a.e = tr4Var.b;
        a.E = tr4Var.c;
        a.G = tr4Var.d;
        a.H = true;
        a.O = tr4Var.e;
        a.P = tr4Var.f;
        a.Q = tr4Var.h;
        a.T = tr4Var.n;
        a.x = tr4Var.r;
        a.S = tr4Var.s;
        a.R = tr4Var.w;
        a.d0 = b46.values()[tr4Var.x];
        a.n = tr4Var.y;
        a.r = tr4Var.E;
        a.Y = tr4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (hr4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + eq4Var);
        }
        Bundle bundle = eq4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        eq4Var.M.R();
        eq4Var.a = 3;
        eq4Var.V = false;
        eq4Var.w();
        if (eq4Var.V) {
            if (hr4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + eq4Var);
            }
            eq4Var.b = null;
            ir4 ir4Var = eq4Var.M;
            ir4Var.H = false;
            ir4Var.I = false;
            ir4Var.O.g = false;
            ir4Var.u(4);
            this.a.b(eq4Var, false);
            return;
        }
        uj4.h(eq4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + eq4Var);
        }
        eq4 eq4Var2 = eq4Var.h;
        ur4 ur4Var = null;
        hba hbaVar = this.b;
        if (eq4Var2 != null) {
            ur4 ur4Var2 = (ur4) ((HashMap) hbaVar.b).get(eq4Var2.e);
            if (ur4Var2 != null) {
                eq4Var.n = eq4Var.h.e;
                eq4Var.h = null;
                ur4Var = ur4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(eq4Var);
                eq4 eq4Var3 = eq4Var.h;
                sb.append(" declared target fragment ");
                sb.append(eq4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = eq4Var.n;
            if (str != null && (ur4Var = (ur4) ((HashMap) hbaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(eq4Var);
                sb2.append(" declared target fragment ");
                wtb.i(b00.k(sb2, eq4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (ur4Var != null) {
            ur4Var.j();
        }
        hr4 hr4Var = eq4Var.K;
        eq4Var.L = hr4Var.w;
        eq4Var.N = hr4Var.y;
        rn4 rn4Var = this.a;
        rn4Var.z(eq4Var, false);
        ArrayList arrayList = eq4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bq4) obj).a();
        }
        arrayList.clear();
        eq4Var.M.b(eq4Var.L, eq4Var.h(), eq4Var);
        eq4Var.a = 0;
        eq4Var.V = false;
        eq4Var.y(eq4Var.L.b);
        if (eq4Var.V) {
            Iterator it = eq4Var.K.p.iterator();
            while (it.hasNext()) {
                ((lr4) it.next()).a();
            }
            ir4 ir4Var = eq4Var.M;
            ir4Var.H = false;
            ir4Var.I = false;
            ir4Var.O.g = false;
            ir4Var.u(0);
            rn4Var.f(eq4Var, false);
            return;
        }
        uj4.h(eq4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        cd3 cd3Var;
        eq4 eq4Var = this.c;
        if (eq4Var.K == null) {
            return eq4Var.a;
        }
        int i = this.e;
        int ordinal = eq4Var.d0.ordinal();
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
        if (eq4Var.E) {
            boolean z = eq4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, eq4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (eq4Var.G && eq4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!eq4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = eq4Var.W;
        if (viewGroup != null) {
            eq4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof cd3) {
                cd3Var = (cd3) tag;
            } else {
                cd3Var = new cd3(viewGroup);
                viewGroup.setTag(2131296663, cd3Var);
            }
            Iterator it = cd3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = cd3Var.c.iterator();
                if (it2.hasNext()) {
                    cra craVar = (cra) it2.next();
                    throw null;
                }
            } else {
                cra craVar2 = (cra) it.next();
                throw null;
            }
        }
        if (eq4Var.x) {
            if (eq4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (eq4Var.X && eq4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (eq4Var.y) {
            i = Math.max(i, 3);
        }
        if (hr4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + eq4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + eq4Var);
        }
        Bundle bundle2 = eq4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!eq4Var.b0) {
            rn4 rn4Var = this.a;
            rn4Var.B(eq4Var, false);
            eq4Var.M.R();
            eq4Var.a = 1;
            eq4Var.V = false;
            eq4Var.e0.a(new Object());
            eq4Var.z(bundle);
            eq4Var.b0 = true;
            if (eq4Var.V) {
                eq4Var.e0.e(a46.ON_CREATE);
                rn4Var.h(eq4Var, false);
                return;
            }
            uj4.h(eq4Var, " did not call through to super.onCreate()");
            return;
        }
        eq4Var.a = 1;
        eq4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        eq4 eq4Var = this.c;
        if (eq4Var.E) {
            return;
        }
        if (hr4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + eq4Var);
        }
        Bundle bundle2 = eq4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = eq4Var.D(bundle);
        ViewGroup viewGroup2 = eq4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = eq4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) eq4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!eq4Var.H && !eq4Var.G) {
                            try {
                                str = eq4Var.K().getResources().getResourceName(eq4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(eq4Var.P) + " (" + str + ") for fragment " + eq4Var);
                        }
                    } else if (!(viewGroup instanceof iq4)) {
                        vr4 vr4Var = wr4.a;
                        wr4.b(new mr4(eq4Var, "Attempting to add fragment " + eq4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        wr4.a(eq4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + eq4Var + " for a container view with no id");
                }
            }
        }
        eq4Var.W = viewGroup;
        eq4Var.J(D, viewGroup, bundle);
        eq4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        eq4 o;
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + eq4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (eq4Var.x && !eq4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        hba hbaVar = this.b;
        if (z) {
            hbaVar.I(eq4Var.e, null);
        } else {
            kr4 kr4Var = (kr4) hbaVar.d;
            if (kr4Var.b.containsKey(eq4Var.e) && kr4Var.e) {
                z2 = kr4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = eq4Var.n;
                if (str != null && (o = hbaVar.o(str)) != null && o.T) {
                    eq4Var.h = o;
                }
                eq4Var.a = 0;
                return;
            }
        }
        gq4 gq4Var = eq4Var.L;
        if (gq4Var != null) {
            z3 = ((kr4) hbaVar.d).f;
        } else {
            Context context = gq4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((kr4) hbaVar.d).c(eq4Var, false);
        }
        eq4Var.M.l();
        eq4Var.e0.e(a46.ON_DESTROY);
        eq4Var.a = 0;
        eq4Var.V = false;
        eq4Var.b0 = false;
        eq4Var.A();
        if (eq4Var.V) {
            this.a.o(eq4Var, false);
            ArrayList r = hbaVar.r();
            int size = r.size();
            while (i < size) {
                Object obj = r.get(i);
                i++;
                ur4 ur4Var = (ur4) obj;
                if (ur4Var != null) {
                    eq4 eq4Var2 = ur4Var.c;
                    if (eq4Var.e.equals(eq4Var2.n)) {
                        eq4Var2.h = eq4Var;
                        eq4Var2.n = null;
                    }
                }
            }
            String str2 = eq4Var.n;
            if (str2 != null) {
                eq4Var.h = hbaVar.o(str2);
            }
            hbaVar.z(this);
            return;
        }
        uj4.h(eq4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + eq4Var);
        }
        eq4Var.M.u(1);
        eq4Var.a = 1;
        eq4Var.V = false;
        eq4Var.B();
        if (eq4Var.V) {
            xqa xqaVar = ((xb6) new us8(eq4Var.f(), xb6.d).n(xb6.class)).b;
            int i = xqaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((wb6) xqaVar.b[i2]).j();
            }
            eq4Var.I = false;
            this.a.N(eq4Var, false);
            eq4Var.W = null;
            eq4Var.f0.i(null);
            eq4Var.F = false;
            return;
        }
        uj4.h(eq4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + eq4Var);
        }
        eq4Var.a = -1;
        eq4Var.V = false;
        eq4Var.C();
        if (eq4Var.V) {
            ir4 ir4Var = eq4Var.M;
            if (!ir4Var.J) {
                ir4Var.l();
                eq4Var.M = new hr4();
            }
            this.a.r(eq4Var, false);
            eq4Var.a = -1;
            eq4Var.L = null;
            eq4Var.N = null;
            eq4Var.K = null;
            if (!eq4Var.x || eq4Var.v()) {
                kr4 kr4Var = (kr4) this.b.d;
                if (kr4Var.b.containsKey(eq4Var.e) && kr4Var.e) {
                    z = kr4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (hr4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + eq4Var);
            }
            eq4Var.s();
            return;
        }
        uj4.h(eq4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        eq4 eq4Var = this.c;
        if (eq4Var.E && eq4Var.F && !eq4Var.I) {
            if (hr4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + eq4Var);
            }
            Bundle bundle2 = eq4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            eq4Var.J(eq4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        hba hbaVar = this.b;
        boolean z = this.d;
        eq4 eq4Var = this.c;
        if (z) {
            if (hr4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + eq4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = eq4Var.a;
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
                                eq4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                eq4Var.a = 6;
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
                                eq4Var.a = 1;
                                continue;
                            case 2:
                                eq4Var.F = false;
                                eq4Var.a = 2;
                                continue;
                            case 3:
                                if (hr4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + eq4Var);
                                }
                                eq4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                eq4Var.a = 5;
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
                    if (!z2 && i == -1 && eq4Var.x && !eq4Var.v()) {
                        if (hr4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + eq4Var);
                        }
                        ((kr4) hbaVar.d).c(eq4Var, true);
                        hbaVar.z(this);
                        if (hr4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + eq4Var);
                        }
                        eq4Var.s();
                    }
                    if (eq4Var.a0) {
                        hr4 hr4Var = eq4Var.K;
                        if (hr4Var != null && eq4Var.w && hr4.L(eq4Var)) {
                            hr4Var.G = true;
                        }
                        eq4Var.a0 = false;
                        eq4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + eq4Var);
        }
        eq4Var.M.u(5);
        eq4Var.e0.e(a46.ON_PAUSE);
        eq4Var.a = 6;
        eq4Var.V = false;
        eq4Var.E();
        if (eq4Var.V) {
            this.a.x(eq4Var, false);
        } else {
            uj4.h(eq4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        eq4 eq4Var = this.c;
        Bundle bundle = eq4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (eq4Var.b.getBundle("savedInstanceState") == null) {
                eq4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                eq4Var.c = eq4Var.b.getSparseParcelableArray("viewState");
                eq4Var.d = eq4Var.b.getBundle("viewRegistryState");
                tr4 tr4Var = (tr4) eq4Var.b.getParcelable("state");
                if (tr4Var != null) {
                    eq4Var.n = tr4Var.y;
                    eq4Var.r = tr4Var.E;
                    eq4Var.Y = tr4Var.F;
                }
                if (!eq4Var.Y) {
                    eq4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + eq4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + eq4Var);
        }
        dq4 dq4Var = eq4Var.Z;
        if (dq4Var == null) {
            view = null;
        } else {
            view = dq4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        eq4Var.j().i = null;
        eq4Var.M.R();
        eq4Var.M.A(true);
        eq4Var.a = 7;
        eq4Var.V = false;
        eq4Var.F();
        if (eq4Var.V) {
            eq4Var.e0.e(a46.ON_RESUME);
            ir4 ir4Var = eq4Var.M;
            ir4Var.H = false;
            ir4Var.I = false;
            ir4Var.O.g = false;
            ir4Var.u(7);
            this.a.I(eq4Var, false);
            this.b.I(eq4Var.e, null);
            eq4Var.b = null;
            eq4Var.c = null;
            eq4Var.d = null;
            return;
        }
        uj4.h(eq4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + eq4Var);
        }
        eq4Var.M.R();
        eq4Var.M.A(true);
        eq4Var.a = 5;
        eq4Var.V = false;
        eq4Var.H();
        if (eq4Var.V) {
            eq4Var.e0.e(a46.ON_START);
            ir4 ir4Var = eq4Var.M;
            ir4Var.H = false;
            ir4Var.I = false;
            ir4Var.O.g = false;
            ir4Var.u(5);
            this.a.K(eq4Var, false);
            return;
        }
        uj4.h(eq4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = hr4.K(3);
        eq4 eq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + eq4Var);
        }
        ir4 ir4Var = eq4Var.M;
        ir4Var.I = true;
        ir4Var.O.g = true;
        ir4Var.u(4);
        eq4Var.e0.e(a46.ON_STOP);
        eq4Var.a = 4;
        eq4Var.V = false;
        eq4Var.I();
        if (eq4Var.V) {
            this.a.L(eq4Var, false);
        } else {
            uj4.h(eq4Var, " did not call through to super.onStop()");
        }
    }

    public ur4(rn4 rn4Var, hba hbaVar, eq4 eq4Var) {
        this.a = rn4Var;
        this.b = hbaVar;
        this.c = eq4Var;
    }

    public ur4(rn4 rn4Var, hba hbaVar, eq4 eq4Var, Bundle bundle) {
        this.a = rn4Var;
        this.b = hbaVar;
        this.c = eq4Var;
        eq4Var.c = null;
        eq4Var.d = null;
        eq4Var.J = 0;
        eq4Var.F = false;
        eq4Var.w = false;
        eq4 eq4Var2 = eq4Var.h;
        eq4Var.n = eq4Var2 != null ? eq4Var2.e : null;
        eq4Var.h = null;
        eq4Var.b = bundle;
        eq4Var.f = bundle.getBundle("arguments");
    }
}
