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
public final class ot4 {
    public final sp4 a;
    public final gea b;
    public final yr4 c;
    public boolean d = false;
    public int e = -1;

    public ot4(sp4 sp4Var, gea geaVar, ClassLoader classLoader, vs4 vs4Var, Bundle bundle) {
        this.a = sp4Var;
        this.b = geaVar;
        nt4 nt4Var = (nt4) bundle.getParcelable("state");
        yr4 a = vs4Var.a(nt4Var.a);
        a.e = nt4Var.b;
        a.E = nt4Var.c;
        a.G = nt4Var.d;
        a.H = true;
        a.O = nt4Var.e;
        a.P = nt4Var.f;
        a.Q = nt4Var.h;
        a.T = nt4Var.n;
        a.x = nt4Var.r;
        a.S = nt4Var.s;
        a.R = nt4Var.w;
        a.d0 = v66.values()[nt4Var.x];
        a.n = nt4Var.y;
        a.r = nt4Var.E;
        a.Y = nt4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (bt4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + yr4Var);
        }
        Bundle bundle = yr4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        yr4Var.M.R();
        yr4Var.a = 3;
        yr4Var.V = false;
        yr4Var.w();
        if (yr4Var.V) {
            if (bt4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + yr4Var);
            }
            yr4Var.b = null;
            ct4 ct4Var = yr4Var.M;
            ct4Var.H = false;
            ct4Var.I = false;
            ct4Var.O.g = false;
            ct4Var.u(4);
            this.a.b(yr4Var, false);
            return;
        }
        dl4.f(yr4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + yr4Var);
        }
        yr4 yr4Var2 = yr4Var.h;
        ot4 ot4Var = null;
        gea geaVar = this.b;
        if (yr4Var2 != null) {
            ot4 ot4Var2 = (ot4) ((HashMap) geaVar.b).get(yr4Var2.e);
            if (ot4Var2 != null) {
                yr4Var.n = yr4Var.h.e;
                yr4Var.h = null;
                ot4Var = ot4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(yr4Var);
                yr4 yr4Var3 = yr4Var.h;
                sb.append(" declared target fragment ");
                sb.append(yr4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = yr4Var.n;
            if (str != null && (ot4Var = (ot4) ((HashMap) geaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(yr4Var);
                sb2.append(" declared target fragment ");
                jnb.g(z00.k(sb2, yr4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (ot4Var != null) {
            ot4Var.j();
        }
        bt4 bt4Var = yr4Var.K;
        yr4Var.L = bt4Var.w;
        yr4Var.N = bt4Var.y;
        sp4 sp4Var = this.a;
        sp4Var.J(yr4Var, false);
        ArrayList arrayList = yr4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vr4) obj).a();
        }
        arrayList.clear();
        yr4Var.M.b(yr4Var.L, yr4Var.h(), yr4Var);
        yr4Var.a = 0;
        yr4Var.V = false;
        yr4Var.y(yr4Var.L.b);
        if (yr4Var.V) {
            Iterator it = yr4Var.K.p.iterator();
            while (it.hasNext()) {
                ((ft4) it.next()).a();
            }
            ct4 ct4Var = yr4Var.M;
            ct4Var.H = false;
            ct4Var.I = false;
            ct4Var.O.g = false;
            ct4Var.u(0);
            sp4Var.i(yr4Var, false);
            return;
        }
        dl4.f(yr4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        se3 se3Var;
        yr4 yr4Var = this.c;
        if (yr4Var.K == null) {
            return yr4Var.a;
        }
        int i = this.e;
        int ordinal = yr4Var.d0.ordinal();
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
        if (yr4Var.E) {
            boolean z = yr4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, yr4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (yr4Var.G && yr4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!yr4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = yr4Var.W;
        if (viewGroup != null) {
            yr4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof se3) {
                se3Var = (se3) tag;
            } else {
                se3Var = new se3(viewGroup);
                viewGroup.setTag(2131296663, se3Var);
            }
            Iterator it = se3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = se3Var.c.iterator();
                if (it2.hasNext()) {
                    hua huaVar = (hua) it2.next();
                    throw null;
                }
            } else {
                hua huaVar2 = (hua) it.next();
                throw null;
            }
        }
        if (yr4Var.x) {
            if (yr4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (yr4Var.X && yr4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (yr4Var.y) {
            i = Math.max(i, 3);
        }
        if (bt4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + yr4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + yr4Var);
        }
        Bundle bundle2 = yr4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!yr4Var.b0) {
            sp4 sp4Var = this.a;
            sp4Var.L(yr4Var, false);
            yr4Var.M.R();
            yr4Var.a = 1;
            yr4Var.V = false;
            yr4Var.e0.a(new Object());
            yr4Var.z(bundle);
            yr4Var.b0 = true;
            if (yr4Var.V) {
                yr4Var.e0.e(u66.ON_CREATE);
                sp4Var.m(yr4Var, false);
                return;
            }
            dl4.f(yr4Var, " did not call through to super.onCreate()");
            return;
        }
        yr4Var.a = 1;
        yr4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        yr4 yr4Var = this.c;
        if (yr4Var.E) {
            return;
        }
        if (bt4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + yr4Var);
        }
        Bundle bundle2 = yr4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = yr4Var.D(bundle);
        ViewGroup viewGroup2 = yr4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = yr4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) yr4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!yr4Var.H && !yr4Var.G) {
                            try {
                                str = yr4Var.K().getResources().getResourceName(yr4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(yr4Var.P) + " (" + str + ") for fragment " + yr4Var);
                        }
                    } else if (!(viewGroup instanceof cs4)) {
                        pt4 pt4Var = qt4.a;
                        qt4.b(new gt4(yr4Var, "Attempting to add fragment " + yr4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        qt4.a(yr4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + yr4Var + " for a container view with no id");
                }
            }
        }
        yr4Var.W = viewGroup;
        yr4Var.J(D, viewGroup, bundle);
        yr4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        yr4 m;
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + yr4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (yr4Var.x && !yr4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        gea geaVar = this.b;
        if (z) {
            geaVar.H(yr4Var.e, null);
        } else {
            et4 et4Var = (et4) geaVar.d;
            if (et4Var.b.containsKey(yr4Var.e) && et4Var.e) {
                z2 = et4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = yr4Var.n;
                if (str != null && (m = geaVar.m(str)) != null && m.T) {
                    yr4Var.h = m;
                }
                yr4Var.a = 0;
                return;
            }
        }
        as4 as4Var = yr4Var.L;
        if (as4Var != null) {
            z3 = ((et4) geaVar.d).f;
        } else {
            Context context = as4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((et4) geaVar.d).c(yr4Var, false);
        }
        yr4Var.M.l();
        yr4Var.e0.e(u66.ON_DESTROY);
        yr4Var.a = 0;
        yr4Var.V = false;
        yr4Var.b0 = false;
        yr4Var.A();
        if (yr4Var.V) {
            this.a.o(yr4Var, false);
            ArrayList p = geaVar.p();
            int size = p.size();
            while (i < size) {
                Object obj = p.get(i);
                i++;
                ot4 ot4Var = (ot4) obj;
                if (ot4Var != null) {
                    yr4 yr4Var2 = ot4Var.c;
                    if (yr4Var.e.equals(yr4Var2.n)) {
                        yr4Var2.h = yr4Var;
                        yr4Var2.n = null;
                    }
                }
            }
            String str2 = yr4Var.n;
            if (str2 != null) {
                yr4Var.h = geaVar.m(str2);
            }
            geaVar.x(this);
            return;
        }
        dl4.f(yr4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + yr4Var);
        }
        yr4Var.M.u(1);
        yr4Var.a = 1;
        yr4Var.V = false;
        yr4Var.B();
        if (yr4Var.V) {
            cua cuaVar = ((se6) new xc9(yr4Var.f(), se6.d).m(se6.class)).b;
            int i = cuaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((re6) cuaVar.b[i2]).j();
            }
            yr4Var.I = false;
            this.a.U(yr4Var, false);
            yr4Var.W = null;
            yr4Var.f0.i(null);
            yr4Var.F = false;
            return;
        }
        dl4.f(yr4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + yr4Var);
        }
        yr4Var.a = -1;
        yr4Var.V = false;
        yr4Var.C();
        if (yr4Var.V) {
            ct4 ct4Var = yr4Var.M;
            if (!ct4Var.J) {
                ct4Var.l();
                yr4Var.M = new bt4();
            }
            this.a.H(yr4Var, false);
            yr4Var.a = -1;
            yr4Var.L = null;
            yr4Var.N = null;
            yr4Var.K = null;
            if (!yr4Var.x || yr4Var.v()) {
                et4 et4Var = (et4) this.b.d;
                if (et4Var.b.containsKey(yr4Var.e) && et4Var.e) {
                    z = et4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (bt4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + yr4Var);
            }
            yr4Var.s();
            return;
        }
        dl4.f(yr4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        yr4 yr4Var = this.c;
        if (yr4Var.E && yr4Var.F && !yr4Var.I) {
            if (bt4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + yr4Var);
            }
            Bundle bundle2 = yr4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            yr4Var.J(yr4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        gea geaVar = this.b;
        boolean z = this.d;
        yr4 yr4Var = this.c;
        if (z) {
            if (bt4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + yr4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = yr4Var.a;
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
                                yr4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                yr4Var.a = 6;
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
                                yr4Var.a = 1;
                                continue;
                            case 2:
                                yr4Var.F = false;
                                yr4Var.a = 2;
                                continue;
                            case 3:
                                if (bt4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + yr4Var);
                                }
                                yr4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                yr4Var.a = 5;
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
                    if (!z2 && i == -1 && yr4Var.x && !yr4Var.v()) {
                        if (bt4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + yr4Var);
                        }
                        ((et4) geaVar.d).c(yr4Var, true);
                        geaVar.x(this);
                        if (bt4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + yr4Var);
                        }
                        yr4Var.s();
                    }
                    if (yr4Var.a0) {
                        bt4 bt4Var = yr4Var.K;
                        if (bt4Var != null && yr4Var.w && bt4.L(yr4Var)) {
                            bt4Var.G = true;
                        }
                        yr4Var.a0 = false;
                        yr4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + yr4Var);
        }
        yr4Var.M.u(5);
        yr4Var.e0.e(u66.ON_PAUSE);
        yr4Var.a = 6;
        yr4Var.V = false;
        yr4Var.E();
        if (yr4Var.V) {
            this.a.I(yr4Var, false);
        } else {
            dl4.f(yr4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        yr4 yr4Var = this.c;
        Bundle bundle = yr4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (yr4Var.b.getBundle("savedInstanceState") == null) {
                yr4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                yr4Var.c = yr4Var.b.getSparseParcelableArray("viewState");
                yr4Var.d = yr4Var.b.getBundle("viewRegistryState");
                nt4 nt4Var = (nt4) yr4Var.b.getParcelable("state");
                if (nt4Var != null) {
                    yr4Var.n = nt4Var.y;
                    yr4Var.r = nt4Var.E;
                    yr4Var.Y = nt4Var.F;
                }
                if (!yr4Var.Y) {
                    yr4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + yr4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + yr4Var);
        }
        xr4 xr4Var = yr4Var.Z;
        if (xr4Var == null) {
            view = null;
        } else {
            view = xr4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        yr4Var.j().i = null;
        yr4Var.M.R();
        yr4Var.M.A(true);
        yr4Var.a = 7;
        yr4Var.V = false;
        yr4Var.F();
        if (yr4Var.V) {
            yr4Var.e0.e(u66.ON_RESUME);
            ct4 ct4Var = yr4Var.M;
            ct4Var.H = false;
            ct4Var.I = false;
            ct4Var.O.g = false;
            ct4Var.u(7);
            this.a.N(yr4Var, false);
            this.b.H(yr4Var.e, null);
            yr4Var.b = null;
            yr4Var.c = null;
            yr4Var.d = null;
            return;
        }
        dl4.f(yr4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + yr4Var);
        }
        yr4Var.M.R();
        yr4Var.M.A(true);
        yr4Var.a = 5;
        yr4Var.V = false;
        yr4Var.H();
        if (yr4Var.V) {
            yr4Var.e0.e(u66.ON_START);
            ct4 ct4Var = yr4Var.M;
            ct4Var.H = false;
            ct4Var.I = false;
            ct4Var.O.g = false;
            ct4Var.u(5);
            this.a.R(yr4Var, false);
            return;
        }
        dl4.f(yr4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = bt4.K(3);
        yr4 yr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + yr4Var);
        }
        ct4 ct4Var = yr4Var.M;
        ct4Var.I = true;
        ct4Var.O.g = true;
        ct4Var.u(4);
        yr4Var.e0.e(u66.ON_STOP);
        yr4Var.a = 4;
        yr4Var.V = false;
        yr4Var.I();
        if (yr4Var.V) {
            this.a.T(yr4Var, false);
        } else {
            dl4.f(yr4Var, " did not call through to super.onStop()");
        }
    }

    public ot4(sp4 sp4Var, gea geaVar, yr4 yr4Var) {
        this.a = sp4Var;
        this.b = geaVar;
        this.c = yr4Var;
    }

    public ot4(sp4 sp4Var, gea geaVar, yr4 yr4Var, Bundle bundle) {
        this.a = sp4Var;
        this.b = geaVar;
        this.c = yr4Var;
        yr4Var.c = null;
        yr4Var.d = null;
        yr4Var.J = 0;
        yr4Var.F = false;
        yr4Var.w = false;
        yr4 yr4Var2 = yr4Var.h;
        yr4Var.n = yr4Var2 != null ? yr4Var2.e : null;
        yr4Var.h = null;
        yr4Var.b = bundle;
        yr4Var.f = bundle.getBundle("arguments");
    }
}
