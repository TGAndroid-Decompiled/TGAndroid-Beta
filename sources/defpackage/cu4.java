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
public final class cu4 {
    public final et4 a;
    public final zfa b;
    public final ks4 c;
    public boolean d = false;
    public int e = -1;

    public cu4(et4 et4Var, zfa zfaVar, ClassLoader classLoader, it4 it4Var, Bundle bundle) {
        this.a = et4Var;
        this.b = zfaVar;
        bu4 bu4Var = (bu4) bundle.getParcelable("state");
        ks4 a = it4Var.a(bu4Var.a);
        a.e = bu4Var.b;
        a.E = bu4Var.c;
        a.G = bu4Var.d;
        a.H = true;
        a.O = bu4Var.e;
        a.P = bu4Var.f;
        a.Q = bu4Var.h;
        a.T = bu4Var.n;
        a.x = bu4Var.r;
        a.S = bu4Var.s;
        a.R = bu4Var.w;
        a.d0 = l76.values()[bu4Var.x];
        a.n = bu4Var.y;
        a.r = bu4Var.E;
        a.Y = bu4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (pt4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + ks4Var);
        }
        Bundle bundle = ks4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        ks4Var.M.R();
        ks4Var.a = 3;
        ks4Var.V = false;
        ks4Var.w();
        if (ks4Var.V) {
            if (pt4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + ks4Var);
            }
            ks4Var.b = null;
            qt4 qt4Var = ks4Var.M;
            qt4Var.H = false;
            qt4Var.I = false;
            qt4Var.O.g = false;
            qt4Var.u(4);
            this.a.h(ks4Var, false);
            return;
        }
        ql4.f(ks4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + ks4Var);
        }
        ks4 ks4Var2 = ks4Var.h;
        cu4 cu4Var = null;
        zfa zfaVar = this.b;
        if (ks4Var2 != null) {
            cu4 cu4Var2 = (cu4) ((HashMap) zfaVar.b).get(ks4Var2.e);
            if (cu4Var2 != null) {
                ks4Var.n = ks4Var.h.e;
                ks4Var.h = null;
                cu4Var = cu4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(ks4Var);
                ks4 ks4Var3 = ks4Var.h;
                sb.append(" declared target fragment ");
                sb.append(ks4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = ks4Var.n;
            if (str != null && (cu4Var = (cu4) ((HashMap) zfaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(ks4Var);
                sb2.append(" declared target fragment ");
                fpb.c(f10.k(sb2, ks4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (cu4Var != null) {
            cu4Var.j();
        }
        pt4 pt4Var = ks4Var.K;
        ks4Var.L = pt4Var.w;
        ks4Var.N = pt4Var.y;
        et4 et4Var = this.a;
        et4Var.o(ks4Var, false);
        ArrayList arrayList = ks4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hs4) obj).a();
        }
        arrayList.clear();
        ks4Var.M.b(ks4Var.L, ks4Var.h(), ks4Var);
        ks4Var.a = 0;
        ks4Var.V = false;
        ks4Var.y(ks4Var.L.b);
        if (ks4Var.V) {
            Iterator it = ks4Var.K.p.iterator();
            while (it.hasNext()) {
                ((tt4) it.next()).a();
            }
            qt4 qt4Var = ks4Var.M;
            qt4Var.H = false;
            qt4Var.I = false;
            qt4Var.O.g = false;
            qt4Var.u(0);
            et4Var.i(ks4Var, false);
            return;
        }
        ql4.f(ks4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        ye3 ye3Var;
        ks4 ks4Var = this.c;
        if (ks4Var.K == null) {
            return ks4Var.a;
        }
        int i = this.e;
        int ordinal = ks4Var.d0.ordinal();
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
        if (ks4Var.E) {
            boolean z = ks4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, ks4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (ks4Var.G && ks4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!ks4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = ks4Var.W;
        if (viewGroup != null) {
            ks4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof ye3) {
                ye3Var = (ye3) tag;
            } else {
                ye3Var = new ye3(viewGroup);
                viewGroup.setTag(2131296663, ye3Var);
            }
            Iterator it = ye3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ye3Var.c.iterator();
                if (it2.hasNext()) {
                    dwa dwaVar = (dwa) it2.next();
                    throw null;
                }
            } else {
                dwa dwaVar2 = (dwa) it.next();
                throw null;
            }
        }
        if (ks4Var.x) {
            if (ks4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (ks4Var.X && ks4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (ks4Var.y) {
            i = Math.max(i, 3);
        }
        if (pt4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + ks4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + ks4Var);
        }
        Bundle bundle2 = ks4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!ks4Var.b0) {
            et4 et4Var = this.a;
            et4Var.q(ks4Var, false);
            ks4Var.M.R();
            ks4Var.a = 1;
            ks4Var.V = false;
            ks4Var.e0.a(new Object());
            ks4Var.z(bundle);
            ks4Var.b0 = true;
            if (ks4Var.V) {
                ks4Var.e0.e(k76.ON_CREATE);
                et4Var.j(ks4Var, false);
                return;
            }
            ql4.f(ks4Var, " did not call through to super.onCreate()");
            return;
        }
        ks4Var.a = 1;
        ks4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        ks4 ks4Var = this.c;
        if (ks4Var.E) {
            return;
        }
        if (pt4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + ks4Var);
        }
        Bundle bundle2 = ks4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = ks4Var.D(bundle);
        ViewGroup viewGroup2 = ks4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = ks4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) ks4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!ks4Var.H && !ks4Var.G) {
                            try {
                                str = ks4Var.K().getResources().getResourceName(ks4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(ks4Var.P) + " (" + str + ") for fragment " + ks4Var);
                        }
                    } else if (!(viewGroup instanceof os4)) {
                        du4 du4Var = eu4.a;
                        eu4.b(new ut4(ks4Var, "Attempting to add fragment " + ks4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        eu4.a(ks4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + ks4Var + " for a container view with no id");
                }
            }
        }
        ks4Var.W = viewGroup;
        ks4Var.J(D, viewGroup, bundle);
        ks4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        ks4 m;
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + ks4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (ks4Var.x && !ks4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        zfa zfaVar = this.b;
        if (z) {
            zfaVar.I(ks4Var.e, null);
        } else {
            st4 st4Var = (st4) zfaVar.d;
            if (st4Var.b.containsKey(ks4Var.e) && st4Var.e) {
                z2 = st4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = ks4Var.n;
                if (str != null && (m = zfaVar.m(str)) != null && m.T) {
                    ks4Var.h = m;
                }
                ks4Var.a = 0;
                return;
            }
        }
        ms4 ms4Var = ks4Var.L;
        if (ms4Var != null) {
            z3 = ((st4) zfaVar.d).f;
        } else {
            Context context = ms4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((st4) zfaVar.d).c(ks4Var, false);
        }
        ks4Var.M.l();
        ks4Var.e0.e(k76.ON_DESTROY);
        ks4Var.a = 0;
        ks4Var.V = false;
        ks4Var.b0 = false;
        ks4Var.A();
        if (ks4Var.V) {
            this.a.k(ks4Var, false);
            ArrayList q = zfaVar.q();
            int size = q.size();
            while (i < size) {
                Object obj = q.get(i);
                i++;
                cu4 cu4Var = (cu4) obj;
                if (cu4Var != null) {
                    ks4 ks4Var2 = cu4Var.c;
                    if (ks4Var.e.equals(ks4Var2.n)) {
                        ks4Var2.h = ks4Var;
                        ks4Var2.n = null;
                    }
                }
            }
            String str2 = ks4Var.n;
            if (str2 != null) {
                ks4Var.h = zfaVar.m(str2);
            }
            zfaVar.z(this);
            return;
        }
        ql4.f(ks4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + ks4Var);
        }
        ks4Var.M.u(1);
        ks4Var.a = 1;
        ks4Var.V = false;
        ks4Var.B();
        if (ks4Var.V) {
            yva yvaVar = ((jf6) new sg9(ks4Var.f(), jf6.d).i(jf6.class)).b;
            int i = yvaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((if6) yvaVar.b[i2]).j();
            }
            ks4Var.I = false;
            this.a.z(ks4Var, false);
            ks4Var.W = null;
            ks4Var.f0.i(null);
            ks4Var.F = false;
            return;
        }
        ql4.f(ks4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + ks4Var);
        }
        ks4Var.a = -1;
        ks4Var.V = false;
        ks4Var.C();
        if (ks4Var.V) {
            qt4 qt4Var = ks4Var.M;
            if (!qt4Var.J) {
                qt4Var.l();
                ks4Var.M = new pt4();
            }
            this.a.l(ks4Var, false);
            ks4Var.a = -1;
            ks4Var.L = null;
            ks4Var.N = null;
            ks4Var.K = null;
            if (!ks4Var.x || ks4Var.v()) {
                st4 st4Var = (st4) this.b.d;
                if (st4Var.b.containsKey(ks4Var.e) && st4Var.e) {
                    z = st4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (pt4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + ks4Var);
            }
            ks4Var.s();
            return;
        }
        ql4.f(ks4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        ks4 ks4Var = this.c;
        if (ks4Var.E && ks4Var.F && !ks4Var.I) {
            if (pt4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + ks4Var);
            }
            Bundle bundle2 = ks4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            ks4Var.J(ks4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        zfa zfaVar = this.b;
        boolean z = this.d;
        ks4 ks4Var = this.c;
        if (z) {
            if (pt4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + ks4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = ks4Var.a;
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
                                ks4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                ks4Var.a = 6;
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
                                ks4Var.a = 1;
                                continue;
                            case 2:
                                ks4Var.F = false;
                                ks4Var.a = 2;
                                continue;
                            case 3:
                                if (pt4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + ks4Var);
                                }
                                ks4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                ks4Var.a = 5;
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
                    if (!z2 && i == -1 && ks4Var.x && !ks4Var.v()) {
                        if (pt4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + ks4Var);
                        }
                        ((st4) zfaVar.d).c(ks4Var, true);
                        zfaVar.z(this);
                        if (pt4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + ks4Var);
                        }
                        ks4Var.s();
                    }
                    if (ks4Var.a0) {
                        pt4 pt4Var = ks4Var.K;
                        if (pt4Var != null && ks4Var.w && pt4.L(ks4Var)) {
                            pt4Var.G = true;
                        }
                        ks4Var.a0 = false;
                        ks4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + ks4Var);
        }
        ks4Var.M.u(5);
        ks4Var.e0.e(k76.ON_PAUSE);
        ks4Var.a = 6;
        ks4Var.V = false;
        ks4Var.E();
        if (ks4Var.V) {
            this.a.n(ks4Var, false);
        } else {
            ql4.f(ks4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        ks4 ks4Var = this.c;
        Bundle bundle = ks4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (ks4Var.b.getBundle("savedInstanceState") == null) {
                ks4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                ks4Var.c = ks4Var.b.getSparseParcelableArray("viewState");
                ks4Var.d = ks4Var.b.getBundle("viewRegistryState");
                bu4 bu4Var = (bu4) ks4Var.b.getParcelable("state");
                if (bu4Var != null) {
                    ks4Var.n = bu4Var.y;
                    ks4Var.r = bu4Var.E;
                    ks4Var.Y = bu4Var.F;
                }
                if (!ks4Var.Y) {
                    ks4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + ks4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + ks4Var);
        }
        js4 js4Var = ks4Var.Z;
        if (js4Var == null) {
            view = null;
        } else {
            view = js4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        ks4Var.j().i = null;
        ks4Var.M.R();
        ks4Var.M.A(true);
        ks4Var.a = 7;
        ks4Var.V = false;
        ks4Var.F();
        if (ks4Var.V) {
            ks4Var.e0.e(k76.ON_RESUME);
            qt4 qt4Var = ks4Var.M;
            qt4Var.H = false;
            qt4Var.I = false;
            qt4Var.O.g = false;
            qt4Var.u(7);
            this.a.r(ks4Var, false);
            this.b.I(ks4Var.e, null);
            ks4Var.b = null;
            ks4Var.c = null;
            ks4Var.d = null;
            return;
        }
        ql4.f(ks4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + ks4Var);
        }
        ks4Var.M.R();
        ks4Var.M.A(true);
        ks4Var.a = 5;
        ks4Var.V = false;
        ks4Var.H();
        if (ks4Var.V) {
            ks4Var.e0.e(k76.ON_START);
            qt4 qt4Var = ks4Var.M;
            qt4Var.H = false;
            qt4Var.I = false;
            qt4Var.O.g = false;
            qt4Var.u(5);
            this.a.w(ks4Var, false);
            return;
        }
        ql4.f(ks4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = pt4.K(3);
        ks4 ks4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + ks4Var);
        }
        qt4 qt4Var = ks4Var.M;
        qt4Var.I = true;
        qt4Var.O.g = true;
        qt4Var.u(4);
        ks4Var.e0.e(k76.ON_STOP);
        ks4Var.a = 4;
        ks4Var.V = false;
        ks4Var.I();
        if (ks4Var.V) {
            this.a.x(ks4Var, false);
        } else {
            ql4.f(ks4Var, " did not call through to super.onStop()");
        }
    }

    public cu4(et4 et4Var, zfa zfaVar, ks4 ks4Var) {
        this.a = et4Var;
        this.b = zfaVar;
        this.c = ks4Var;
    }

    public cu4(et4 et4Var, zfa zfaVar, ks4 ks4Var, Bundle bundle) {
        this.a = et4Var;
        this.b = zfaVar;
        this.c = ks4Var;
        ks4Var.c = null;
        ks4Var.d = null;
        ks4Var.J = 0;
        ks4Var.F = false;
        ks4Var.w = false;
        ks4 ks4Var2 = ks4Var.h;
        ks4Var.n = ks4Var2 != null ? ks4Var2.e : null;
        ks4Var.h = null;
        ks4Var.b = bundle;
        ks4Var.f = bundle.getBundle("arguments");
    }
}
