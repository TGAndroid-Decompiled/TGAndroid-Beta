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
public final class ov4 {
    public final jf4 a;
    public final ewf b;
    public final zt4 c;
    public boolean d = false;
    public int e = -1;

    public ov4(jf4 jf4Var, ewf ewfVar, ClassLoader classLoader, vu4 vu4Var, Bundle bundle) {
        this.a = jf4Var;
        this.b = ewfVar;
        nv4 nv4Var = (nv4) bundle.getParcelable("state");
        zt4 a = vu4Var.a(nv4Var.a);
        a.e = nv4Var.b;
        a.H = nv4Var.c;
        a.J = nv4Var.d;
        a.K = true;
        a.R = nv4Var.e;
        a.S = nv4Var.f;
        a.T = nv4Var.h;
        a.W = nv4Var.n;
        a.x = nv4Var.r;
        a.V = nv4Var.s;
        a.U = nv4Var.w;
        a.g0 = u96.values()[nv4Var.x];
        a.n = nv4Var.y;
        a.r = nv4Var.H;
        a.b0 = nv4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (bv4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + zt4Var);
        }
        Bundle bundle = zt4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        zt4Var.P.R();
        zt4Var.a = 3;
        zt4Var.Y = false;
        zt4Var.w();
        if (zt4Var.Y) {
            if (bv4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + zt4Var);
            }
            zt4Var.b = null;
            cv4 cv4Var = zt4Var.P;
            cv4Var.H = false;
            cv4Var.I = false;
            cv4Var.O.g = false;
            cv4Var.u(4);
            this.a.t(zt4Var, false);
            return;
        }
        fn4.d(zt4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + zt4Var);
        }
        zt4 zt4Var2 = zt4Var.h;
        ov4 ov4Var = null;
        ewf ewfVar = this.b;
        if (zt4Var2 != null) {
            ov4 ov4Var2 = (ov4) ((HashMap) ewfVar.c).get(zt4Var2.e);
            if (ov4Var2 != null) {
                zt4Var.n = zt4Var.h.e;
                zt4Var.h = null;
                ov4Var = ov4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(zt4Var);
                zt4 zt4Var3 = zt4Var.h;
                sb.append(" declared target fragment ");
                sb.append(zt4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = zt4Var.n;
            if (str != null && (ov4Var = (ov4) ((HashMap) ewfVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(zt4Var);
                sb2.append(" declared target fragment ");
                vce.b(h50.k(sb2, zt4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (ov4Var != null) {
            ov4Var.j();
        }
        bv4 bv4Var = zt4Var.N;
        zt4Var.O = bv4Var.w;
        zt4Var.Q = bv4Var.y;
        jf4 jf4Var = this.a;
        jf4Var.z(zt4Var, false);
        ArrayList arrayList = zt4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wt4) obj).a();
        }
        arrayList.clear();
        zt4Var.P.b(zt4Var.O, zt4Var.h(), zt4Var);
        zt4Var.a = 0;
        zt4Var.Y = false;
        zt4Var.y(zt4Var.O.b);
        if (zt4Var.Y) {
            Iterator it = zt4Var.N.p.iterator();
            while (it.hasNext()) {
                ((fv4) it.next()).a();
            }
            cv4 cv4Var = zt4Var.P;
            cv4Var.H = false;
            cv4Var.I = false;
            cv4Var.O.g = false;
            cv4Var.u(0);
            jf4Var.u(zt4Var, false);
            return;
        }
        fn4.d(zt4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        nf3 nf3Var;
        zt4 zt4Var = this.c;
        if (zt4Var.N == null) {
            return zt4Var.a;
        }
        int i = this.e;
        int ordinal = zt4Var.g0.ordinal();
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
        if (zt4Var.H) {
            boolean z = zt4Var.I;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, zt4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (zt4Var.J && zt4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!zt4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = zt4Var.Z;
        if (viewGroup != null) {
            zt4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof nf3) {
                nf3Var = (nf3) tag;
            } else {
                nf3Var = new nf3(viewGroup);
                viewGroup.setTag(2131296663, nf3Var);
            }
            Iterator it = nf3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = nf3Var.c.iterator();
                if (it2.hasNext()) {
                    rwa rwaVar = (rwa) it2.next();
                    throw null;
                }
            } else {
                rwa rwaVar2 = (rwa) it.next();
                throw null;
            }
        }
        if (zt4Var.x) {
            if (zt4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (zt4Var.a0 && zt4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (zt4Var.y) {
            i = Math.max(i, 3);
        }
        if (bv4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + zt4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + zt4Var);
        }
        Bundle bundle2 = zt4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!zt4Var.e0) {
            jf4 jf4Var = this.a;
            jf4Var.A(zt4Var, false);
            zt4Var.P.R();
            zt4Var.a = 1;
            zt4Var.Y = false;
            zt4Var.h0.a(new Object());
            zt4Var.z(bundle);
            zt4Var.e0 = true;
            if (zt4Var.Y) {
                zt4Var.h0.e(t96.ON_CREATE);
                jf4Var.v(zt4Var, false);
                return;
            }
            fn4.d(zt4Var, " did not call through to super.onCreate()");
            return;
        }
        zt4Var.a = 1;
        zt4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        zt4 zt4Var = this.c;
        if (zt4Var.H) {
            return;
        }
        if (bv4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + zt4Var);
        }
        Bundle bundle2 = zt4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = zt4Var.D(bundle);
        ViewGroup viewGroup2 = zt4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = zt4Var.S;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) zt4Var.N.x.b(i);
                    if (viewGroup == null) {
                        if (!zt4Var.K && !zt4Var.J) {
                            try {
                                str = zt4Var.K().getResources().getResourceName(zt4Var.S);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(zt4Var.S) + " (" + str + ") for fragment " + zt4Var);
                        }
                    } else if (!(viewGroup instanceof du4)) {
                        pv4 pv4Var = qv4.a;
                        qv4.b(new gv4(zt4Var, "Attempting to add fragment " + zt4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        qv4.a(zt4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + zt4Var + " for a container view with no id");
                }
            }
        }
        zt4Var.Z = viewGroup;
        zt4Var.J(D, viewGroup, bundle);
        zt4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        zt4 m;
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + zt4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (zt4Var.x && !zt4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        ewf ewfVar = this.b;
        if (z) {
            ewfVar.E(zt4Var.e, null);
        } else {
            ev4 ev4Var = (ev4) ewfVar.e;
            if (ev4Var.b.containsKey(zt4Var.e) && ev4Var.e) {
                z2 = ev4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = zt4Var.n;
                if (str != null && (m = ewfVar.m(str)) != null && m.W) {
                    zt4Var.h = m;
                }
                zt4Var.a = 0;
                return;
            }
        }
        bu4 bu4Var = zt4Var.O;
        if (bu4Var != null) {
            z3 = ((ev4) ewfVar.e).f;
        } else {
            Context context = bu4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((ev4) ewfVar.e).c(zt4Var, false);
        }
        zt4Var.P.l();
        zt4Var.h0.e(t96.ON_DESTROY);
        zt4Var.a = 0;
        zt4Var.Y = false;
        zt4Var.e0 = false;
        zt4Var.A();
        if (zt4Var.Y) {
            this.a.w(zt4Var, false);
            ArrayList q = ewfVar.q();
            int size = q.size();
            while (i < size) {
                Object obj = q.get(i);
                i++;
                ov4 ov4Var = (ov4) obj;
                if (ov4Var != null) {
                    zt4 zt4Var2 = ov4Var.c;
                    if (zt4Var.e.equals(zt4Var2.n)) {
                        zt4Var2.h = zt4Var;
                        zt4Var2.n = null;
                    }
                }
            }
            String str2 = zt4Var.n;
            if (str2 != null) {
                zt4Var.h = ewfVar.m(str2);
            }
            ewfVar.v(this);
            return;
        }
        fn4.d(zt4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + zt4Var);
        }
        zt4Var.P.u(1);
        zt4Var.a = 1;
        zt4Var.Y = false;
        zt4Var.B();
        if (zt4Var.Y) {
            mwa mwaVar = ((oh6) new ph8(zt4Var.f(), oh6.d).K1(oh6.class)).b;
            int i = mwaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((nh6) mwaVar.b[i2]).j();
            }
            zt4Var.L = false;
            this.a.G(zt4Var, false);
            zt4Var.Z = null;
            zt4Var.i0.i(null);
            zt4Var.I = false;
            return;
        }
        fn4.d(zt4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + zt4Var);
        }
        zt4Var.a = -1;
        zt4Var.Y = false;
        zt4Var.C();
        if (zt4Var.Y) {
            cv4 cv4Var = zt4Var.P;
            if (!cv4Var.J) {
                cv4Var.l();
                zt4Var.P = new bv4();
            }
            this.a.x(zt4Var, false);
            zt4Var.a = -1;
            zt4Var.O = null;
            zt4Var.Q = null;
            zt4Var.N = null;
            if (!zt4Var.x || zt4Var.v()) {
                ev4 ev4Var = (ev4) this.b.e;
                if (ev4Var.b.containsKey(zt4Var.e) && ev4Var.e) {
                    z = ev4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (bv4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + zt4Var);
            }
            zt4Var.s();
            return;
        }
        fn4.d(zt4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        zt4 zt4Var = this.c;
        if (zt4Var.H && zt4Var.I && !zt4Var.L) {
            if (bv4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + zt4Var);
            }
            Bundle bundle2 = zt4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            zt4Var.J(zt4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        ewf ewfVar = this.b;
        boolean z = this.d;
        zt4 zt4Var = this.c;
        if (z) {
            if (bv4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + zt4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = zt4Var.a;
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
                                zt4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                zt4Var.a = 6;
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
                                zt4Var.a = 1;
                                continue;
                            case 2:
                                zt4Var.I = false;
                                zt4Var.a = 2;
                                continue;
                            case 3:
                                if (bv4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + zt4Var);
                                }
                                zt4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                zt4Var.a = 5;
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
                    if (!z2 && i == -1 && zt4Var.x && !zt4Var.v()) {
                        if (bv4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + zt4Var);
                        }
                        ((ev4) ewfVar.e).c(zt4Var, true);
                        ewfVar.v(this);
                        if (bv4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + zt4Var);
                        }
                        zt4Var.s();
                    }
                    if (zt4Var.d0) {
                        bv4 bv4Var = zt4Var.N;
                        if (bv4Var != null && zt4Var.w && bv4.L(zt4Var)) {
                            bv4Var.G = true;
                        }
                        zt4Var.d0 = false;
                        zt4Var.P.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + zt4Var);
        }
        zt4Var.P.u(5);
        zt4Var.h0.e(t96.ON_PAUSE);
        zt4Var.a = 6;
        zt4Var.Y = false;
        zt4Var.E();
        if (zt4Var.Y) {
            this.a.y(zt4Var, false);
        } else {
            fn4.d(zt4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        zt4 zt4Var = this.c;
        Bundle bundle = zt4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (zt4Var.b.getBundle("savedInstanceState") == null) {
                zt4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                zt4Var.c = zt4Var.b.getSparseParcelableArray("viewState");
                zt4Var.d = zt4Var.b.getBundle("viewRegistryState");
                nv4 nv4Var = (nv4) zt4Var.b.getParcelable("state");
                if (nv4Var != null) {
                    zt4Var.n = nv4Var.y;
                    zt4Var.r = nv4Var.H;
                    zt4Var.b0 = nv4Var.I;
                }
                if (!zt4Var.b0) {
                    zt4Var.a0 = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + zt4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + zt4Var);
        }
        yt4 yt4Var = zt4Var.c0;
        if (yt4Var == null) {
            view = null;
        } else {
            view = yt4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        zt4Var.j().i = null;
        zt4Var.P.R();
        zt4Var.P.A(true);
        zt4Var.a = 7;
        zt4Var.Y = false;
        zt4Var.F();
        if (zt4Var.Y) {
            zt4Var.h0.e(t96.ON_RESUME);
            cv4 cv4Var = zt4Var.P;
            cv4Var.H = false;
            cv4Var.I = false;
            cv4Var.O.g = false;
            cv4Var.u(7);
            this.a.B(zt4Var, false);
            this.b.E(zt4Var.e, null);
            zt4Var.b = null;
            zt4Var.c = null;
            zt4Var.d = null;
            return;
        }
        fn4.d(zt4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + zt4Var);
        }
        zt4Var.P.R();
        zt4Var.P.A(true);
        zt4Var.a = 5;
        zt4Var.Y = false;
        zt4Var.H();
        if (zt4Var.Y) {
            zt4Var.h0.e(t96.ON_START);
            cv4 cv4Var = zt4Var.P;
            cv4Var.H = false;
            cv4Var.I = false;
            cv4Var.O.g = false;
            cv4Var.u(5);
            this.a.E(zt4Var, false);
            return;
        }
        fn4.d(zt4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = bv4.K(3);
        zt4 zt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + zt4Var);
        }
        cv4 cv4Var = zt4Var.P;
        cv4Var.I = true;
        cv4Var.O.g = true;
        cv4Var.u(4);
        zt4Var.h0.e(t96.ON_STOP);
        zt4Var.a = 4;
        zt4Var.Y = false;
        zt4Var.I();
        if (zt4Var.Y) {
            this.a.F(zt4Var, false);
        } else {
            fn4.d(zt4Var, " did not call through to super.onStop()");
        }
    }

    public ov4(jf4 jf4Var, ewf ewfVar, zt4 zt4Var) {
        this.a = jf4Var;
        this.b = ewfVar;
        this.c = zt4Var;
    }

    public ov4(jf4 jf4Var, ewf ewfVar, zt4 zt4Var, Bundle bundle) {
        this.a = jf4Var;
        this.b = ewfVar;
        this.c = zt4Var;
        zt4Var.c = null;
        zt4Var.d = null;
        zt4Var.M = 0;
        zt4Var.I = false;
        zt4Var.w = false;
        zt4 zt4Var2 = zt4Var.h;
        zt4Var.n = zt4Var2 != null ? zt4Var2.e : null;
        zt4Var.h = null;
        zt4Var.b = bundle;
        zt4Var.f = bundle.getBundle("arguments");
    }
}
