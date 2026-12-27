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
public final class oz4 {
    public final us4 a;
    public final ira b;
    public final yx4 c;
    public boolean d = false;
    public int e = -1;

    public oz4(us4 us4Var, ira iraVar, ClassLoader classLoader, vy4 vy4Var, Bundle bundle) {
        this.a = us4Var;
        this.b = iraVar;
        nz4 nz4Var = (nz4) bundle.getParcelable("state");
        yx4 a = vy4Var.a(nz4Var.a);
        a.e = nz4Var.b;
        a.H = nz4Var.c;
        a.J = nz4Var.d;
        a.K = true;
        a.R = nz4Var.e;
        a.S = nz4Var.f;
        a.T = nz4Var.h;
        a.W = nz4Var.n;
        a.x = nz4Var.r;
        a.V = nz4Var.s;
        a.U = nz4Var.w;
        a.g0 = wf6.values()[nz4Var.x];
        a.n = nz4Var.y;
        a.r = nz4Var.H;
        a.b0 = nz4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (bz4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + yx4Var);
        }
        Bundle bundle = yx4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        yx4Var.P.R();
        yx4Var.a = 3;
        yx4Var.Y = false;
        yx4Var.w();
        if (yx4Var.Y) {
            if (bz4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + yx4Var);
            }
            yx4Var.b = null;
            cz4 cz4Var = yx4Var.P;
            cz4Var.H = false;
            cz4Var.I = false;
            cz4Var.O.g = false;
            cz4Var.u(4);
            this.a.q(yx4Var, false);
            return;
        }
        ar4.e(yx4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + yx4Var);
        }
        yx4 yx4Var2 = yx4Var.h;
        oz4 oz4Var = null;
        ira iraVar = this.b;
        if (yx4Var2 != null) {
            oz4 oz4Var2 = (oz4) ((HashMap) iraVar.c).get(yx4Var2.e);
            if (oz4Var2 != null) {
                yx4Var.n = yx4Var.h.e;
                yx4Var.h = null;
                oz4Var = oz4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(yx4Var);
                yx4 yx4Var3 = yx4Var.h;
                sb.append(" declared target fragment ");
                sb.append(yx4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = yx4Var.n;
            if (str != null && (oz4Var = (oz4) ((HashMap) iraVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(yx4Var);
                sb2.append(" declared target fragment ");
                dld.b(w50.k(sb2, yx4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (oz4Var != null) {
            oz4Var.j();
        }
        bz4 bz4Var = yx4Var.N;
        yx4Var.O = bz4Var.w;
        yx4Var.Q = bz4Var.y;
        us4 us4Var = this.a;
        us4Var.E(yx4Var, false);
        ArrayList arrayList = yx4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vx4) obj).a();
        }
        arrayList.clear();
        yx4Var.P.b(yx4Var.O, yx4Var.h(), yx4Var);
        yx4Var.a = 0;
        yx4Var.Y = false;
        yx4Var.y(yx4Var.O.b);
        if (yx4Var.Y) {
            Iterator it = yx4Var.N.p.iterator();
            while (it.hasNext()) {
                ((fz4) it.next()).a();
            }
            cz4 cz4Var = yx4Var.P;
            cz4Var.H = false;
            cz4Var.I = false;
            cz4Var.O.g = false;
            cz4Var.u(0);
            us4Var.r(yx4Var, false);
            return;
        }
        ar4.e(yx4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        ii3 ii3Var;
        yx4 yx4Var = this.c;
        if (yx4Var.N == null) {
            return yx4Var.a;
        }
        int i = this.e;
        int ordinal = yx4Var.g0.ordinal();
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
        if (yx4Var.H) {
            boolean z = yx4Var.I;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, yx4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (yx4Var.J && yx4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!yx4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = yx4Var.Z;
        if (viewGroup != null) {
            yx4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof ii3) {
                ii3Var = (ii3) tag;
            } else {
                ii3Var = new ii3(viewGroup);
                viewGroup.setTag(2131296663, ii3Var);
            }
            Iterator it = ii3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ii3Var.c.iterator();
                if (it2.hasNext()) {
                    t7b t7bVar = (t7b) it2.next();
                    throw null;
                }
            } else {
                t7b t7bVar2 = (t7b) it.next();
                throw null;
            }
        }
        if (yx4Var.x) {
            if (yx4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (yx4Var.a0 && yx4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (yx4Var.y) {
            i = Math.max(i, 3);
        }
        if (bz4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + yx4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + yx4Var);
        }
        Bundle bundle2 = yx4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!yx4Var.e0) {
            us4 us4Var = this.a;
            us4Var.J(yx4Var, false);
            yx4Var.P.R();
            yx4Var.a = 1;
            yx4Var.Y = false;
            yx4Var.h0.a(new Object());
            yx4Var.z(bundle);
            yx4Var.e0 = true;
            if (yx4Var.Y) {
                yx4Var.h0.e(vf6.ON_CREATE);
                us4Var.w(yx4Var, false);
                return;
            }
            ar4.e(yx4Var, " did not call through to super.onCreate()");
            return;
        }
        yx4Var.a = 1;
        yx4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        yx4 yx4Var = this.c;
        if (yx4Var.H) {
            return;
        }
        if (bz4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + yx4Var);
        }
        Bundle bundle2 = yx4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = yx4Var.D(bundle);
        ViewGroup viewGroup2 = yx4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = yx4Var.S;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) yx4Var.N.x.b(i);
                    if (viewGroup == null) {
                        if (!yx4Var.K && !yx4Var.J) {
                            try {
                                str = yx4Var.K().getResources().getResourceName(yx4Var.S);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(yx4Var.S) + " (" + str + ") for fragment " + yx4Var);
                        }
                    } else if (!(viewGroup instanceof cy4)) {
                        pz4 pz4Var = qz4.a;
                        qz4.b(new gz4(yx4Var, "Attempting to add fragment " + yx4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        qz4.a(yx4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + yx4Var + " for a container view with no id");
                }
            }
        }
        yx4Var.Z = viewGroup;
        yx4Var.J(D, viewGroup, bundle);
        yx4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        yx4 p;
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + yx4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (yx4Var.x && !yx4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        ira iraVar = this.b;
        if (z) {
            iraVar.G(yx4Var.e, null);
        } else {
            ez4 ez4Var = (ez4) iraVar.e;
            if (ez4Var.b.containsKey(yx4Var.e) && ez4Var.e) {
                z2 = ez4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = yx4Var.n;
                if (str != null && (p = iraVar.p(str)) != null && p.W) {
                    yx4Var.h = p;
                }
                yx4Var.a = 0;
                return;
            }
        }
        ay4 ay4Var = yx4Var.O;
        if (ay4Var != null) {
            z3 = ((ez4) iraVar.e).f;
        } else {
            Context context = ay4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((ez4) iraVar.e).c(yx4Var, false);
        }
        yx4Var.P.l();
        yx4Var.h0.e(vf6.ON_DESTROY);
        yx4Var.a = 0;
        yx4Var.Y = false;
        yx4Var.e0 = false;
        yx4Var.A();
        if (yx4Var.Y) {
            this.a.x(yx4Var, false);
            ArrayList r = iraVar.r();
            int size = r.size();
            while (i < size) {
                Object obj = r.get(i);
                i++;
                oz4 oz4Var = (oz4) obj;
                if (oz4Var != null) {
                    yx4 yx4Var2 = oz4Var.c;
                    if (yx4Var.e.equals(yx4Var2.n)) {
                        yx4Var2.h = yx4Var;
                        yx4Var2.n = null;
                    }
                }
            }
            String str2 = yx4Var.n;
            if (str2 != null) {
                yx4Var.h = iraVar.p(str2);
            }
            iraVar.z(this);
            return;
        }
        ar4.e(yx4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + yx4Var);
        }
        yx4Var.P.u(1);
        yx4Var.a = 1;
        yx4Var.Y = false;
        yx4Var.B();
        if (yx4Var.Y) {
            o7b o7bVar = ((un6) new qs8(yx4Var.f(), un6.d).V0(un6.class)).b;
            int i = o7bVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((tn6) o7bVar.b[i2]).j();
            }
            yx4Var.L = false;
            this.a.Q(yx4Var, false);
            yx4Var.Z = null;
            yx4Var.i0.i(null);
            yx4Var.I = false;
            return;
        }
        ar4.e(yx4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + yx4Var);
        }
        yx4Var.a = -1;
        yx4Var.Y = false;
        yx4Var.C();
        if (yx4Var.Y) {
            cz4 cz4Var = yx4Var.P;
            if (!cz4Var.J) {
                cz4Var.l();
                yx4Var.P = new bz4();
            }
            this.a.B(yx4Var, false);
            yx4Var.a = -1;
            yx4Var.O = null;
            yx4Var.Q = null;
            yx4Var.N = null;
            if (!yx4Var.x || yx4Var.v()) {
                ez4 ez4Var = (ez4) this.b.e;
                if (ez4Var.b.containsKey(yx4Var.e) && ez4Var.e) {
                    z = ez4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (bz4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + yx4Var);
            }
            yx4Var.s();
            return;
        }
        ar4.e(yx4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        yx4 yx4Var = this.c;
        if (yx4Var.H && yx4Var.I && !yx4Var.L) {
            if (bz4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + yx4Var);
            }
            Bundle bundle2 = yx4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            yx4Var.J(yx4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        ira iraVar = this.b;
        boolean z = this.d;
        yx4 yx4Var = this.c;
        if (z) {
            if (bz4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + yx4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = yx4Var.a;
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
                                yx4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                yx4Var.a = 6;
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
                                yx4Var.a = 1;
                                continue;
                            case 2:
                                yx4Var.I = false;
                                yx4Var.a = 2;
                                continue;
                            case 3:
                                if (bz4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + yx4Var);
                                }
                                yx4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                yx4Var.a = 5;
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
                    if (!z2 && i == -1 && yx4Var.x && !yx4Var.v()) {
                        if (bz4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + yx4Var);
                        }
                        ((ez4) iraVar.e).c(yx4Var, true);
                        iraVar.z(this);
                        if (bz4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + yx4Var);
                        }
                        yx4Var.s();
                    }
                    if (yx4Var.d0) {
                        bz4 bz4Var = yx4Var.N;
                        if (bz4Var != null && yx4Var.w && bz4.L(yx4Var)) {
                            bz4Var.G = true;
                        }
                        yx4Var.d0 = false;
                        yx4Var.P.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + yx4Var);
        }
        yx4Var.P.u(5);
        yx4Var.h0.e(vf6.ON_PAUSE);
        yx4Var.a = 6;
        yx4Var.Y = false;
        yx4Var.E();
        if (yx4Var.Y) {
            this.a.D(yx4Var, false);
        } else {
            ar4.e(yx4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        yx4 yx4Var = this.c;
        Bundle bundle = yx4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (yx4Var.b.getBundle("savedInstanceState") == null) {
                yx4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                yx4Var.c = yx4Var.b.getSparseParcelableArray("viewState");
                yx4Var.d = yx4Var.b.getBundle("viewRegistryState");
                nz4 nz4Var = (nz4) yx4Var.b.getParcelable("state");
                if (nz4Var != null) {
                    yx4Var.n = nz4Var.y;
                    yx4Var.r = nz4Var.H;
                    yx4Var.b0 = nz4Var.I;
                }
                if (!yx4Var.b0) {
                    yx4Var.a0 = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + yx4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + yx4Var);
        }
        xx4 xx4Var = yx4Var.c0;
        if (xx4Var == null) {
            view = null;
        } else {
            view = xx4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        yx4Var.j().i = null;
        yx4Var.P.R();
        yx4Var.P.A(true);
        yx4Var.a = 7;
        yx4Var.Y = false;
        yx4Var.F();
        if (yx4Var.Y) {
            yx4Var.h0.e(vf6.ON_RESUME);
            cz4 cz4Var = yx4Var.P;
            cz4Var.H = false;
            cz4Var.I = false;
            cz4Var.O.g = false;
            cz4Var.u(7);
            this.a.K(yx4Var, false);
            this.b.G(yx4Var.e, null);
            yx4Var.b = null;
            yx4Var.c = null;
            yx4Var.d = null;
            return;
        }
        ar4.e(yx4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + yx4Var);
        }
        yx4Var.P.R();
        yx4Var.P.A(true);
        yx4Var.a = 5;
        yx4Var.Y = false;
        yx4Var.H();
        if (yx4Var.Y) {
            yx4Var.h0.e(vf6.ON_START);
            cz4 cz4Var = yx4Var.P;
            cz4Var.H = false;
            cz4Var.I = false;
            cz4Var.O.g = false;
            cz4Var.u(5);
            this.a.O(yx4Var, false);
            return;
        }
        ar4.e(yx4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = bz4.K(3);
        yx4 yx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + yx4Var);
        }
        cz4 cz4Var = yx4Var.P;
        cz4Var.I = true;
        cz4Var.O.g = true;
        cz4Var.u(4);
        yx4Var.h0.e(vf6.ON_STOP);
        yx4Var.a = 4;
        yx4Var.Y = false;
        yx4Var.I();
        if (yx4Var.Y) {
            this.a.P(yx4Var, false);
        } else {
            ar4.e(yx4Var, " did not call through to super.onStop()");
        }
    }

    public oz4(us4 us4Var, ira iraVar, yx4 yx4Var) {
        this.a = us4Var;
        this.b = iraVar;
        this.c = yx4Var;
    }

    public oz4(us4 us4Var, ira iraVar, yx4 yx4Var, Bundle bundle) {
        this.a = us4Var;
        this.b = iraVar;
        this.c = yx4Var;
        yx4Var.c = null;
        yx4Var.d = null;
        yx4Var.M = 0;
        yx4Var.I = false;
        yx4Var.w = false;
        yx4 yx4Var2 = yx4Var.h;
        yx4Var.n = yx4Var2 != null ? yx4Var2.e : null;
        yx4Var.h = null;
        yx4Var.b = bundle;
        yx4Var.f = bundle.getBundle("arguments");
    }
}
