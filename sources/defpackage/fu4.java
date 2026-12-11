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
public final class fu4 {
    public final it4 a;
    public final mga b;
    public final os4 c;
    public boolean d = false;
    public int e = -1;

    public fu4(it4 it4Var, mga mgaVar, ClassLoader classLoader, mt4 mt4Var, Bundle bundle) {
        this.a = it4Var;
        this.b = mgaVar;
        eu4 eu4Var = (eu4) bundle.getParcelable("state");
        os4 a = mt4Var.a(eu4Var.a);
        a.e = eu4Var.b;
        a.E = eu4Var.c;
        a.G = eu4Var.d;
        a.H = true;
        a.O = eu4Var.e;
        a.P = eu4Var.f;
        a.Q = eu4Var.h;
        a.T = eu4Var.n;
        a.x = eu4Var.r;
        a.S = eu4Var.s;
        a.R = eu4Var.w;
        a.d0 = q86.values()[eu4Var.x];
        a.n = eu4Var.y;
        a.r = eu4Var.E;
        a.Y = eu4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (st4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + os4Var);
        }
        Bundle bundle = os4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        os4Var.M.R();
        os4Var.a = 3;
        os4Var.V = false;
        os4Var.w();
        if (os4Var.V) {
            if (st4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + os4Var);
            }
            os4Var.b = null;
            tt4 tt4Var = os4Var.M;
            tt4Var.H = false;
            tt4Var.I = false;
            tt4Var.O.g = false;
            tt4Var.u(4);
            this.a.h(os4Var, false);
            return;
        }
        ul4.f(os4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + os4Var);
        }
        os4 os4Var2 = os4Var.h;
        fu4 fu4Var = null;
        mga mgaVar = this.b;
        if (os4Var2 != null) {
            fu4 fu4Var2 = (fu4) ((HashMap) mgaVar.c).get(os4Var2.e);
            if (fu4Var2 != null) {
                os4Var.n = os4Var.h.e;
                os4Var.h = null;
                fu4Var = fu4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(os4Var);
                os4 os4Var3 = os4Var.h;
                sb.append(" declared target fragment ");
                sb.append(os4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = os4Var.n;
            if (str != null && (fu4Var = (fu4) ((HashMap) mgaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(os4Var);
                sb2.append(" declared target fragment ");
                xpb.d(j10.k(sb2, os4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (fu4Var != null) {
            fu4Var.j();
        }
        st4 st4Var = os4Var.K;
        os4Var.L = st4Var.w;
        os4Var.N = st4Var.y;
        it4 it4Var = this.a;
        it4Var.n(os4Var, false);
        ArrayList arrayList = os4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ls4) obj).a();
        }
        arrayList.clear();
        os4Var.M.b(os4Var.L, os4Var.h(), os4Var);
        os4Var.a = 0;
        os4Var.V = false;
        os4Var.y(os4Var.L.b);
        if (os4Var.V) {
            Iterator it = os4Var.K.p.iterator();
            while (it.hasNext()) {
                ((wt4) it.next()).a();
            }
            tt4 tt4Var = os4Var.M;
            tt4Var.H = false;
            tt4Var.I = false;
            tt4Var.O.g = false;
            tt4Var.u(0);
            it4Var.i(os4Var, false);
            return;
        }
        ul4.f(os4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        bf3 bf3Var;
        os4 os4Var = this.c;
        if (os4Var.K == null) {
            return os4Var.a;
        }
        int i = this.e;
        int ordinal = os4Var.d0.ordinal();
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
        if (os4Var.E) {
            boolean z = os4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, os4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (os4Var.G && os4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!os4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = os4Var.W;
        if (viewGroup != null) {
            os4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof bf3) {
                bf3Var = (bf3) tag;
            } else {
                bf3Var = new bf3(viewGroup);
                viewGroup.setTag(2131296663, bf3Var);
            }
            Iterator it = bf3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = bf3Var.c.iterator();
                if (it2.hasNext()) {
                    twa twaVar = (twa) it2.next();
                    throw null;
                }
            } else {
                twa twaVar2 = (twa) it.next();
                throw null;
            }
        }
        if (os4Var.x) {
            if (os4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (os4Var.X && os4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (os4Var.y) {
            i = Math.max(i, 3);
        }
        if (st4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + os4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + os4Var);
        }
        Bundle bundle2 = os4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!os4Var.b0) {
            it4 it4Var = this.a;
            it4Var.o(os4Var, false);
            os4Var.M.R();
            os4Var.a = 1;
            os4Var.V = false;
            os4Var.e0.a(new Object());
            os4Var.z(bundle);
            os4Var.b0 = true;
            if (os4Var.V) {
                os4Var.e0.e(p86.ON_CREATE);
                it4Var.j(os4Var, false);
                return;
            }
            ul4.f(os4Var, " did not call through to super.onCreate()");
            return;
        }
        os4Var.a = 1;
        os4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        os4 os4Var = this.c;
        if (os4Var.E) {
            return;
        }
        if (st4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + os4Var);
        }
        Bundle bundle2 = os4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = os4Var.D(bundle);
        ViewGroup viewGroup2 = os4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = os4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) os4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!os4Var.H && !os4Var.G) {
                            try {
                                str = os4Var.K().getResources().getResourceName(os4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(os4Var.P) + " (" + str + ") for fragment " + os4Var);
                        }
                    } else if (!(viewGroup instanceof ss4)) {
                        gu4 gu4Var = hu4.a;
                        hu4.b(new xt4(os4Var, "Attempting to add fragment " + os4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        hu4.a(os4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + os4Var + " for a container view with no id");
                }
            }
        }
        os4Var.W = viewGroup;
        os4Var.J(D, viewGroup, bundle);
        os4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        os4 v;
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + os4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (os4Var.x && !os4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        mga mgaVar = this.b;
        if (z) {
            mgaVar.b0(os4Var.e, null);
        } else {
            vt4 vt4Var = (vt4) mgaVar.e;
            if (vt4Var.b.containsKey(os4Var.e) && vt4Var.e) {
                z2 = vt4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = os4Var.n;
                if (str != null && (v = mgaVar.v(str)) != null && v.T) {
                    os4Var.h = v;
                }
                os4Var.a = 0;
                return;
            }
        }
        qs4 qs4Var = os4Var.L;
        if (qs4Var != null) {
            z3 = ((vt4) mgaVar.e).f;
        } else {
            Context context = qs4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((vt4) mgaVar.e).c(os4Var, false);
        }
        os4Var.M.l();
        os4Var.e0.e(p86.ON_DESTROY);
        os4Var.a = 0;
        os4Var.V = false;
        os4Var.b0 = false;
        os4Var.A();
        if (os4Var.V) {
            this.a.k(os4Var, false);
            ArrayList x = mgaVar.x();
            int size = x.size();
            while (i < size) {
                Object obj = x.get(i);
                i++;
                fu4 fu4Var = (fu4) obj;
                if (fu4Var != null) {
                    os4 os4Var2 = fu4Var.c;
                    if (os4Var.e.equals(os4Var2.n)) {
                        os4Var2.h = os4Var;
                        os4Var2.n = null;
                    }
                }
            }
            String str2 = os4Var.n;
            if (str2 != null) {
                os4Var.h = mgaVar.v(str2);
            }
            mgaVar.P(this);
            return;
        }
        ul4.f(os4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + os4Var);
        }
        os4Var.M.u(1);
        os4Var.a = 1;
        os4Var.V = false;
        os4Var.B();
        if (os4Var.V) {
            owa owaVar = ((ng6) new uj9(os4Var.f(), ng6.d).k(ng6.class)).b;
            int i = owaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((mg6) owaVar.b[i2]).j();
            }
            os4Var.I = false;
            this.a.y(os4Var, false);
            os4Var.W = null;
            os4Var.f0.i(null);
            os4Var.F = false;
            return;
        }
        ul4.f(os4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + os4Var);
        }
        os4Var.a = -1;
        os4Var.V = false;
        os4Var.C();
        if (os4Var.V) {
            tt4 tt4Var = os4Var.M;
            if (!tt4Var.J) {
                tt4Var.l();
                os4Var.M = new st4();
            }
            this.a.l(os4Var, false);
            os4Var.a = -1;
            os4Var.L = null;
            os4Var.N = null;
            os4Var.K = null;
            if (!os4Var.x || os4Var.v()) {
                vt4 vt4Var = (vt4) this.b.e;
                if (vt4Var.b.containsKey(os4Var.e) && vt4Var.e) {
                    z = vt4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (st4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + os4Var);
            }
            os4Var.s();
            return;
        }
        ul4.f(os4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        os4 os4Var = this.c;
        if (os4Var.E && os4Var.F && !os4Var.I) {
            if (st4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + os4Var);
            }
            Bundle bundle2 = os4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            os4Var.J(os4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        mga mgaVar = this.b;
        boolean z = this.d;
        os4 os4Var = this.c;
        if (z) {
            if (st4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + os4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = os4Var.a;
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
                                os4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                os4Var.a = 6;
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
                                os4Var.a = 1;
                                continue;
                            case 2:
                                os4Var.F = false;
                                os4Var.a = 2;
                                continue;
                            case 3:
                                if (st4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + os4Var);
                                }
                                os4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                os4Var.a = 5;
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
                    if (!z2 && i == -1 && os4Var.x && !os4Var.v()) {
                        if (st4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + os4Var);
                        }
                        ((vt4) mgaVar.e).c(os4Var, true);
                        mgaVar.P(this);
                        if (st4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + os4Var);
                        }
                        os4Var.s();
                    }
                    if (os4Var.a0) {
                        st4 st4Var = os4Var.K;
                        if (st4Var != null && os4Var.w && st4.L(os4Var)) {
                            st4Var.G = true;
                        }
                        os4Var.a0 = false;
                        os4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + os4Var);
        }
        os4Var.M.u(5);
        os4Var.e0.e(p86.ON_PAUSE);
        os4Var.a = 6;
        os4Var.V = false;
        os4Var.E();
        if (os4Var.V) {
            this.a.m(os4Var, false);
        } else {
            ul4.f(os4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        os4 os4Var = this.c;
        Bundle bundle = os4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (os4Var.b.getBundle("savedInstanceState") == null) {
                os4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                os4Var.c = os4Var.b.getSparseParcelableArray("viewState");
                os4Var.d = os4Var.b.getBundle("viewRegistryState");
                eu4 eu4Var = (eu4) os4Var.b.getParcelable("state");
                if (eu4Var != null) {
                    os4Var.n = eu4Var.y;
                    os4Var.r = eu4Var.E;
                    os4Var.Y = eu4Var.F;
                }
                if (!os4Var.Y) {
                    os4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + os4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + os4Var);
        }
        ns4 ns4Var = os4Var.Z;
        if (ns4Var == null) {
            view = null;
        } else {
            view = ns4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        os4Var.j().i = null;
        os4Var.M.R();
        os4Var.M.A(true);
        os4Var.a = 7;
        os4Var.V = false;
        os4Var.F();
        if (os4Var.V) {
            os4Var.e0.e(p86.ON_RESUME);
            tt4 tt4Var = os4Var.M;
            tt4Var.H = false;
            tt4Var.I = false;
            tt4Var.O.g = false;
            tt4Var.u(7);
            this.a.p(os4Var, false);
            this.b.b0(os4Var.e, null);
            os4Var.b = null;
            os4Var.c = null;
            os4Var.d = null;
            return;
        }
        ul4.f(os4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + os4Var);
        }
        os4Var.M.R();
        os4Var.M.A(true);
        os4Var.a = 5;
        os4Var.V = false;
        os4Var.H();
        if (os4Var.V) {
            os4Var.e0.e(p86.ON_START);
            tt4 tt4Var = os4Var.M;
            tt4Var.H = false;
            tt4Var.I = false;
            tt4Var.O.g = false;
            tt4Var.u(5);
            this.a.r(os4Var, false);
            return;
        }
        ul4.f(os4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = st4.K(3);
        os4 os4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + os4Var);
        }
        tt4 tt4Var = os4Var.M;
        tt4Var.I = true;
        tt4Var.O.g = true;
        tt4Var.u(4);
        os4Var.e0.e(p86.ON_STOP);
        os4Var.a = 4;
        os4Var.V = false;
        os4Var.I();
        if (os4Var.V) {
            this.a.w(os4Var, false);
        } else {
            ul4.f(os4Var, " did not call through to super.onStop()");
        }
    }

    public fu4(it4 it4Var, mga mgaVar, os4 os4Var) {
        this.a = it4Var;
        this.b = mgaVar;
        this.c = os4Var;
    }

    public fu4(it4 it4Var, mga mgaVar, os4 os4Var, Bundle bundle) {
        this.a = it4Var;
        this.b = mgaVar;
        this.c = os4Var;
        os4Var.c = null;
        os4Var.d = null;
        os4Var.J = 0;
        os4Var.F = false;
        os4Var.w = false;
        os4 os4Var2 = os4Var.h;
        os4Var.n = os4Var2 != null ? os4Var2.e : null;
        os4Var.h = null;
        os4Var.b = bundle;
        os4Var.f = bundle.getBundle("arguments");
    }
}
