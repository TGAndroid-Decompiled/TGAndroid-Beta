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
public final class hu4 {
    public final kt4 a;
    public final uga b;
    public final qs4 c;
    public boolean d = false;
    public int e = -1;

    public hu4(kt4 kt4Var, uga ugaVar, ClassLoader classLoader, ot4 ot4Var, Bundle bundle) {
        this.a = kt4Var;
        this.b = ugaVar;
        gu4 gu4Var = (gu4) bundle.getParcelable("state");
        qs4 a = ot4Var.a(gu4Var.a);
        a.e = gu4Var.b;
        a.E = gu4Var.c;
        a.G = gu4Var.d;
        a.H = true;
        a.O = gu4Var.e;
        a.P = gu4Var.f;
        a.Q = gu4Var.h;
        a.T = gu4Var.n;
        a.x = gu4Var.r;
        a.S = gu4Var.s;
        a.R = gu4Var.w;
        a.d0 = s86.values()[gu4Var.x];
        a.n = gu4Var.y;
        a.r = gu4Var.E;
        a.Y = gu4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (ut4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + qs4Var);
        }
        Bundle bundle = qs4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        qs4Var.M.R();
        qs4Var.a = 3;
        qs4Var.V = false;
        qs4Var.w();
        if (qs4Var.V) {
            if (ut4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + qs4Var);
            }
            qs4Var.b = null;
            vt4 vt4Var = qs4Var.M;
            vt4Var.H = false;
            vt4Var.I = false;
            vt4Var.O.g = false;
            vt4Var.u(4);
            this.a.h(qs4Var, false);
            return;
        }
        ul4.f(qs4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + qs4Var);
        }
        qs4 qs4Var2 = qs4Var.h;
        hu4 hu4Var = null;
        uga ugaVar = this.b;
        if (qs4Var2 != null) {
            hu4 hu4Var2 = (hu4) ((HashMap) ugaVar.c).get(qs4Var2.e);
            if (hu4Var2 != null) {
                qs4Var.n = qs4Var.h.e;
                qs4Var.h = null;
                hu4Var = hu4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(qs4Var);
                qs4 qs4Var3 = qs4Var.h;
                sb.append(" declared target fragment ");
                sb.append(qs4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = qs4Var.n;
            if (str != null && (hu4Var = (hu4) ((HashMap) ugaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(qs4Var);
                sb2.append(" declared target fragment ");
                bqb.d(k10.k(sb2, qs4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (hu4Var != null) {
            hu4Var.j();
        }
        ut4 ut4Var = qs4Var.K;
        qs4Var.L = ut4Var.w;
        qs4Var.N = ut4Var.y;
        kt4 kt4Var = this.a;
        kt4Var.o(qs4Var, false);
        ArrayList arrayList = qs4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ns4) obj).a();
        }
        arrayList.clear();
        qs4Var.M.b(qs4Var.L, qs4Var.h(), qs4Var);
        qs4Var.a = 0;
        qs4Var.V = false;
        qs4Var.y(qs4Var.L.b);
        if (qs4Var.V) {
            Iterator it = qs4Var.K.p.iterator();
            while (it.hasNext()) {
                ((yt4) it.next()).a();
            }
            vt4 vt4Var = qs4Var.M;
            vt4Var.H = false;
            vt4Var.I = false;
            vt4Var.O.g = false;
            vt4Var.u(0);
            kt4Var.i(qs4Var, false);
            return;
        }
        ul4.f(qs4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        df3 df3Var;
        qs4 qs4Var = this.c;
        if (qs4Var.K == null) {
            return qs4Var.a;
        }
        int i = this.e;
        int ordinal = qs4Var.d0.ordinal();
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
        if (qs4Var.E) {
            boolean z = qs4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, qs4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (qs4Var.G && qs4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!qs4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = qs4Var.W;
        if (viewGroup != null) {
            qs4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof df3) {
                df3Var = (df3) tag;
            } else {
                df3Var = new df3(viewGroup);
                viewGroup.setTag(2131296663, df3Var);
            }
            Iterator it = df3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = df3Var.c.iterator();
                if (it2.hasNext()) {
                    zwa zwaVar = (zwa) it2.next();
                    throw null;
                }
            } else {
                zwa zwaVar2 = (zwa) it.next();
                throw null;
            }
        }
        if (qs4Var.x) {
            if (qs4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (qs4Var.X && qs4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (qs4Var.y) {
            i = Math.max(i, 3);
        }
        if (ut4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + qs4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + qs4Var);
        }
        Bundle bundle2 = qs4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!qs4Var.b0) {
            kt4 kt4Var = this.a;
            kt4Var.p(qs4Var, false);
            qs4Var.M.R();
            qs4Var.a = 1;
            qs4Var.V = false;
            qs4Var.e0.a(new Object());
            qs4Var.z(bundle);
            qs4Var.b0 = true;
            if (qs4Var.V) {
                qs4Var.e0.e(r86.ON_CREATE);
                kt4Var.j(qs4Var, false);
                return;
            }
            ul4.f(qs4Var, " did not call through to super.onCreate()");
            return;
        }
        qs4Var.a = 1;
        qs4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        qs4 qs4Var = this.c;
        if (qs4Var.E) {
            return;
        }
        if (ut4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + qs4Var);
        }
        Bundle bundle2 = qs4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = qs4Var.D(bundle);
        ViewGroup viewGroup2 = qs4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = qs4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) qs4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!qs4Var.H && !qs4Var.G) {
                            try {
                                str = qs4Var.K().getResources().getResourceName(qs4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(qs4Var.P) + " (" + str + ") for fragment " + qs4Var);
                        }
                    } else if (!(viewGroup instanceof us4)) {
                        iu4 iu4Var = ju4.a;
                        ju4.b(new zt4(qs4Var, "Attempting to add fragment " + qs4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        ju4.a(qs4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + qs4Var + " for a container view with no id");
                }
            }
        }
        qs4Var.W = viewGroup;
        qs4Var.J(D, viewGroup, bundle);
        qs4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        qs4 w;
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + qs4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (qs4Var.x && !qs4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        uga ugaVar = this.b;
        if (z) {
            ugaVar.b0(qs4Var.e, null);
        } else {
            xt4 xt4Var = (xt4) ugaVar.e;
            if (xt4Var.b.containsKey(qs4Var.e) && xt4Var.e) {
                z2 = xt4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = qs4Var.n;
                if (str != null && (w = ugaVar.w(str)) != null && w.T) {
                    qs4Var.h = w;
                }
                qs4Var.a = 0;
                return;
            }
        }
        ss4 ss4Var = qs4Var.L;
        if (ss4Var != null) {
            z3 = ((xt4) ugaVar.e).f;
        } else {
            Context context = ss4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((xt4) ugaVar.e).c(qs4Var, false);
        }
        qs4Var.M.l();
        qs4Var.e0.e(r86.ON_DESTROY);
        qs4Var.a = 0;
        qs4Var.V = false;
        qs4Var.b0 = false;
        qs4Var.A();
        if (qs4Var.V) {
            this.a.k(qs4Var, false);
            ArrayList y = ugaVar.y();
            int size = y.size();
            while (i < size) {
                Object obj = y.get(i);
                i++;
                hu4 hu4Var = (hu4) obj;
                if (hu4Var != null) {
                    qs4 qs4Var2 = hu4Var.c;
                    if (qs4Var.e.equals(qs4Var2.n)) {
                        qs4Var2.h = qs4Var;
                        qs4Var2.n = null;
                    }
                }
            }
            String str2 = qs4Var.n;
            if (str2 != null) {
                qs4Var.h = ugaVar.w(str2);
            }
            ugaVar.P(this);
            return;
        }
        ul4.f(qs4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + qs4Var);
        }
        qs4Var.M.u(1);
        qs4Var.a = 1;
        qs4Var.V = false;
        qs4Var.B();
        if (qs4Var.V) {
            uwa uwaVar = ((og6) new dk9(qs4Var.f(), og6.d).k(og6.class)).b;
            int i = uwaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((ng6) uwaVar.b[i2]).j();
            }
            qs4Var.I = false;
            this.a.z(qs4Var, false);
            qs4Var.W = null;
            qs4Var.f0.i(null);
            qs4Var.F = false;
            return;
        }
        ul4.f(qs4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + qs4Var);
        }
        qs4Var.a = -1;
        qs4Var.V = false;
        qs4Var.C();
        if (qs4Var.V) {
            vt4 vt4Var = qs4Var.M;
            if (!vt4Var.J) {
                vt4Var.l();
                qs4Var.M = new ut4();
            }
            this.a.l(qs4Var, false);
            qs4Var.a = -1;
            qs4Var.L = null;
            qs4Var.N = null;
            qs4Var.K = null;
            if (!qs4Var.x || qs4Var.v()) {
                xt4 xt4Var = (xt4) this.b.e;
                if (xt4Var.b.containsKey(qs4Var.e) && xt4Var.e) {
                    z = xt4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (ut4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + qs4Var);
            }
            qs4Var.s();
            return;
        }
        ul4.f(qs4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        qs4 qs4Var = this.c;
        if (qs4Var.E && qs4Var.F && !qs4Var.I) {
            if (ut4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + qs4Var);
            }
            Bundle bundle2 = qs4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            qs4Var.J(qs4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        uga ugaVar = this.b;
        boolean z = this.d;
        qs4 qs4Var = this.c;
        if (z) {
            if (ut4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + qs4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = qs4Var.a;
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
                                qs4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                qs4Var.a = 6;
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
                                qs4Var.a = 1;
                                continue;
                            case 2:
                                qs4Var.F = false;
                                qs4Var.a = 2;
                                continue;
                            case 3:
                                if (ut4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + qs4Var);
                                }
                                qs4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                qs4Var.a = 5;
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
                    if (!z2 && i == -1 && qs4Var.x && !qs4Var.v()) {
                        if (ut4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + qs4Var);
                        }
                        ((xt4) ugaVar.e).c(qs4Var, true);
                        ugaVar.P(this);
                        if (ut4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + qs4Var);
                        }
                        qs4Var.s();
                    }
                    if (qs4Var.a0) {
                        ut4 ut4Var = qs4Var.K;
                        if (ut4Var != null && qs4Var.w && ut4.L(qs4Var)) {
                            ut4Var.G = true;
                        }
                        qs4Var.a0 = false;
                        qs4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + qs4Var);
        }
        qs4Var.M.u(5);
        qs4Var.e0.e(r86.ON_PAUSE);
        qs4Var.a = 6;
        qs4Var.V = false;
        qs4Var.E();
        if (qs4Var.V) {
            this.a.n(qs4Var, false);
        } else {
            ul4.f(qs4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        qs4 qs4Var = this.c;
        Bundle bundle = qs4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (qs4Var.b.getBundle("savedInstanceState") == null) {
                qs4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                qs4Var.c = qs4Var.b.getSparseParcelableArray("viewState");
                qs4Var.d = qs4Var.b.getBundle("viewRegistryState");
                gu4 gu4Var = (gu4) qs4Var.b.getParcelable("state");
                if (gu4Var != null) {
                    qs4Var.n = gu4Var.y;
                    qs4Var.r = gu4Var.E;
                    qs4Var.Y = gu4Var.F;
                }
                if (!qs4Var.Y) {
                    qs4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + qs4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + qs4Var);
        }
        ps4 ps4Var = qs4Var.Z;
        if (ps4Var == null) {
            view = null;
        } else {
            view = ps4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        qs4Var.j().i = null;
        qs4Var.M.R();
        qs4Var.M.A(true);
        qs4Var.a = 7;
        qs4Var.V = false;
        qs4Var.F();
        if (qs4Var.V) {
            qs4Var.e0.e(r86.ON_RESUME);
            vt4 vt4Var = qs4Var.M;
            vt4Var.H = false;
            vt4Var.I = false;
            vt4Var.O.g = false;
            vt4Var.u(7);
            this.a.q(qs4Var, false);
            this.b.b0(qs4Var.e, null);
            qs4Var.b = null;
            qs4Var.c = null;
            qs4Var.d = null;
            return;
        }
        ul4.f(qs4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + qs4Var);
        }
        qs4Var.M.R();
        qs4Var.M.A(true);
        qs4Var.a = 5;
        qs4Var.V = false;
        qs4Var.H();
        if (qs4Var.V) {
            qs4Var.e0.e(r86.ON_START);
            vt4 vt4Var = qs4Var.M;
            vt4Var.H = false;
            vt4Var.I = false;
            vt4Var.O.g = false;
            vt4Var.u(5);
            this.a.v(qs4Var, false);
            return;
        }
        ul4.f(qs4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = ut4.K(3);
        qs4 qs4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + qs4Var);
        }
        vt4 vt4Var = qs4Var.M;
        vt4Var.I = true;
        vt4Var.O.g = true;
        vt4Var.u(4);
        qs4Var.e0.e(r86.ON_STOP);
        qs4Var.a = 4;
        qs4Var.V = false;
        qs4Var.I();
        if (qs4Var.V) {
            this.a.w(qs4Var, false);
        } else {
            ul4.f(qs4Var, " did not call through to super.onStop()");
        }
    }

    public hu4(kt4 kt4Var, uga ugaVar, qs4 qs4Var) {
        this.a = kt4Var;
        this.b = ugaVar;
        this.c = qs4Var;
    }

    public hu4(kt4 kt4Var, uga ugaVar, qs4 qs4Var, Bundle bundle) {
        this.a = kt4Var;
        this.b = ugaVar;
        this.c = qs4Var;
        qs4Var.c = null;
        qs4Var.d = null;
        qs4Var.J = 0;
        qs4Var.F = false;
        qs4Var.w = false;
        qs4 qs4Var2 = qs4Var.h;
        qs4Var.n = qs4Var2 != null ? qs4Var2.e : null;
        qs4Var.h = null;
        qs4Var.b = bundle;
        qs4Var.f = bundle.getBundle("arguments");
    }
}
