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
public final class uz4 {
    public final ct4 a;
    public final qra b;
    public final ey4 c;
    public boolean d = false;
    public int e = -1;

    public uz4(ct4 ct4Var, qra qraVar, ClassLoader classLoader, bz4 bz4Var, Bundle bundle) {
        this.a = ct4Var;
        this.b = qraVar;
        tz4 tz4Var = (tz4) bundle.getParcelable("state");
        ey4 a = bz4Var.a(tz4Var.a);
        a.e = tz4Var.b;
        a.H = tz4Var.c;
        a.J = tz4Var.d;
        a.K = true;
        a.R = tz4Var.e;
        a.S = tz4Var.f;
        a.T = tz4Var.h;
        a.W = tz4Var.n;
        a.x = tz4Var.r;
        a.V = tz4Var.s;
        a.U = tz4Var.w;
        a.g0 = eg6.values()[tz4Var.x];
        a.n = tz4Var.y;
        a.r = tz4Var.H;
        a.b0 = tz4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (hz4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + ey4Var);
        }
        Bundle bundle = ey4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        ey4Var.P.R();
        ey4Var.a = 3;
        ey4Var.Y = false;
        ey4Var.w();
        if (ey4Var.Y) {
            if (hz4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + ey4Var);
            }
            ey4Var.b = null;
            iz4 iz4Var = ey4Var.P;
            iz4Var.H = false;
            iz4Var.I = false;
            iz4Var.O.g = false;
            iz4Var.u(4);
            this.a.r(ey4Var, false);
            return;
        }
        jr4.e(ey4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + ey4Var);
        }
        ey4 ey4Var2 = ey4Var.h;
        uz4 uz4Var = null;
        qra qraVar = this.b;
        if (ey4Var2 != null) {
            uz4 uz4Var2 = (uz4) ((HashMap) qraVar.c).get(ey4Var2.e);
            if (uz4Var2 != null) {
                ey4Var.n = ey4Var.h.e;
                ey4Var.h = null;
                uz4Var = uz4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(ey4Var);
                ey4 ey4Var3 = ey4Var.h;
                sb.append(" declared target fragment ");
                sb.append(ey4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = ey4Var.n;
            if (str != null && (uz4Var = (uz4) ((HashMap) qraVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(ey4Var);
                sb2.append(" declared target fragment ");
                w5c.h(y50.k(sb2, ey4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (uz4Var != null) {
            uz4Var.j();
        }
        hz4 hz4Var = ey4Var.N;
        ey4Var.O = hz4Var.w;
        ey4Var.Q = hz4Var.y;
        ct4 ct4Var = this.a;
        ct4Var.M(ey4Var, false);
        ArrayList arrayList = ey4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((by4) obj).a();
        }
        arrayList.clear();
        ey4Var.P.b(ey4Var.O, ey4Var.h(), ey4Var);
        ey4Var.a = 0;
        ey4Var.Y = false;
        ey4Var.y(ey4Var.O.b);
        if (ey4Var.Y) {
            Iterator it = ey4Var.N.p.iterator();
            while (it.hasNext()) {
                ((lz4) it.next()).a();
            }
            iz4 iz4Var = ey4Var.P;
            iz4Var.H = false;
            iz4Var.I = false;
            iz4Var.O.g = false;
            iz4Var.u(0);
            ct4Var.w(ey4Var, false);
            return;
        }
        jr4.e(ey4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        ri3 ri3Var;
        ey4 ey4Var = this.c;
        if (ey4Var.N == null) {
            return ey4Var.a;
        }
        int i = this.e;
        int ordinal = ey4Var.g0.ordinal();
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
        if (ey4Var.H) {
            boolean z = ey4Var.I;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, ey4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (ey4Var.J && ey4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!ey4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = ey4Var.Z;
        if (viewGroup != null) {
            ey4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof ri3) {
                ri3Var = (ri3) tag;
            } else {
                ri3Var = new ri3(viewGroup);
                viewGroup.setTag(2131296663, ri3Var);
            }
            Iterator it = ri3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = ri3Var.c.iterator();
                if (it2.hasNext()) {
                    a8b a8bVar = (a8b) it2.next();
                    throw null;
                }
            } else {
                a8b a8bVar2 = (a8b) it.next();
                throw null;
            }
        }
        if (ey4Var.x) {
            if (ey4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (ey4Var.a0 && ey4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (ey4Var.y) {
            i = Math.max(i, 3);
        }
        if (hz4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + ey4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + ey4Var);
        }
        Bundle bundle2 = ey4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!ey4Var.e0) {
            ct4 ct4Var = this.a;
            ct4Var.Q(ey4Var, false);
            ey4Var.P.R();
            ey4Var.a = 1;
            ey4Var.Y = false;
            ey4Var.h0.a(new Object());
            ey4Var.z(bundle);
            ey4Var.e0 = true;
            if (ey4Var.Y) {
                ey4Var.h0.e(dg6.ON_CREATE);
                ct4Var.z(ey4Var, false);
                return;
            }
            jr4.e(ey4Var, " did not call through to super.onCreate()");
            return;
        }
        ey4Var.a = 1;
        ey4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        ey4 ey4Var = this.c;
        if (ey4Var.H) {
            return;
        }
        if (hz4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + ey4Var);
        }
        Bundle bundle2 = ey4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = ey4Var.D(bundle);
        ViewGroup viewGroup2 = ey4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = ey4Var.S;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) ey4Var.N.x.b(i);
                    if (viewGroup == null) {
                        if (!ey4Var.K && !ey4Var.J) {
                            try {
                                str = ey4Var.K().getResources().getResourceName(ey4Var.S);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(ey4Var.S) + " (" + str + ") for fragment " + ey4Var);
                        }
                    } else if (!(viewGroup instanceof iy4)) {
                        vz4 vz4Var = wz4.a;
                        wz4.b(new mz4(ey4Var, "Attempting to add fragment " + ey4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        wz4.a(ey4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + ey4Var + " for a container view with no id");
                }
            }
        }
        ey4Var.Z = viewGroup;
        ey4Var.J(D, viewGroup, bundle);
        ey4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        ey4 r;
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + ey4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (ey4Var.x && !ey4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        qra qraVar = this.b;
        if (z) {
            qraVar.d0(ey4Var.e, null);
        } else {
            kz4 kz4Var = (kz4) qraVar.e;
            if (kz4Var.b.containsKey(ey4Var.e) && kz4Var.e) {
                z2 = kz4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = ey4Var.n;
                if (str != null && (r = qraVar.r(str)) != null && r.W) {
                    ey4Var.h = r;
                }
                ey4Var.a = 0;
                return;
            }
        }
        gy4 gy4Var = ey4Var.O;
        if (gy4Var != null) {
            z3 = ((kz4) qraVar.e).f;
        } else {
            Context context = gy4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((kz4) qraVar.e).c(ey4Var, false);
        }
        ey4Var.P.l();
        ey4Var.h0.e(dg6.ON_DESTROY);
        ey4Var.a = 0;
        ey4Var.Y = false;
        ey4Var.e0 = false;
        ey4Var.A();
        if (ey4Var.Y) {
            this.a.A(ey4Var, false);
            ArrayList w = qraVar.w();
            int size = w.size();
            while (i < size) {
                Object obj = w.get(i);
                i++;
                uz4 uz4Var = (uz4) obj;
                if (uz4Var != null) {
                    ey4 ey4Var2 = uz4Var.c;
                    if (ey4Var.e.equals(ey4Var2.n)) {
                        ey4Var2.h = ey4Var;
                        ey4Var2.n = null;
                    }
                }
            }
            String str2 = ey4Var.n;
            if (str2 != null) {
                ey4Var.h = qraVar.r(str2);
            }
            qraVar.O(this);
            return;
        }
        jr4.e(ey4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + ey4Var);
        }
        ey4Var.P.u(1);
        ey4Var.a = 1;
        ey4Var.Y = false;
        ey4Var.B();
        if (ey4Var.Y) {
            v7b v7bVar = ((bo6) new r39(ey4Var.f(), bo6.d).x(bo6.class)).b;
            int i = v7bVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((ao6) v7bVar.b[i2]).j();
            }
            ey4Var.L = false;
            this.a.W(ey4Var, false);
            ey4Var.Z = null;
            ey4Var.i0.i(null);
            ey4Var.I = false;
            return;
        }
        jr4.e(ey4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + ey4Var);
        }
        ey4Var.a = -1;
        ey4Var.Y = false;
        ey4Var.C();
        if (ey4Var.Y) {
            iz4 iz4Var = ey4Var.P;
            if (!iz4Var.J) {
                iz4Var.l();
                ey4Var.P = new hz4();
            }
            this.a.E(ey4Var, false);
            ey4Var.a = -1;
            ey4Var.O = null;
            ey4Var.Q = null;
            ey4Var.N = null;
            if (!ey4Var.x || ey4Var.v()) {
                kz4 kz4Var = (kz4) this.b.e;
                if (kz4Var.b.containsKey(ey4Var.e) && kz4Var.e) {
                    z = kz4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (hz4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + ey4Var);
            }
            ey4Var.s();
            return;
        }
        jr4.e(ey4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        ey4 ey4Var = this.c;
        if (ey4Var.H && ey4Var.I && !ey4Var.L) {
            if (hz4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + ey4Var);
            }
            Bundle bundle2 = ey4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            ey4Var.J(ey4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        qra qraVar = this.b;
        boolean z = this.d;
        ey4 ey4Var = this.c;
        if (z) {
            if (hz4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + ey4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = ey4Var.a;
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
                                ey4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                ey4Var.a = 6;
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
                                ey4Var.a = 1;
                                continue;
                            case 2:
                                ey4Var.I = false;
                                ey4Var.a = 2;
                                continue;
                            case 3:
                                if (hz4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + ey4Var);
                                }
                                ey4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                ey4Var.a = 5;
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
                    if (!z2 && i == -1 && ey4Var.x && !ey4Var.v()) {
                        if (hz4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + ey4Var);
                        }
                        ((kz4) qraVar.e).c(ey4Var, true);
                        qraVar.O(this);
                        if (hz4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + ey4Var);
                        }
                        ey4Var.s();
                    }
                    if (ey4Var.d0) {
                        hz4 hz4Var = ey4Var.N;
                        if (hz4Var != null && ey4Var.w && hz4.L(ey4Var)) {
                            hz4Var.G = true;
                        }
                        ey4Var.d0 = false;
                        ey4Var.P.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + ey4Var);
        }
        ey4Var.P.u(5);
        ey4Var.h0.e(dg6.ON_PAUSE);
        ey4Var.a = 6;
        ey4Var.Y = false;
        ey4Var.E();
        if (ey4Var.Y) {
            this.a.F(ey4Var, false);
        } else {
            jr4.e(ey4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        ey4 ey4Var = this.c;
        Bundle bundle = ey4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (ey4Var.b.getBundle("savedInstanceState") == null) {
                ey4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                ey4Var.c = ey4Var.b.getSparseParcelableArray("viewState");
                ey4Var.d = ey4Var.b.getBundle("viewRegistryState");
                tz4 tz4Var = (tz4) ey4Var.b.getParcelable("state");
                if (tz4Var != null) {
                    ey4Var.n = tz4Var.y;
                    ey4Var.r = tz4Var.H;
                    ey4Var.b0 = tz4Var.I;
                }
                if (!ey4Var.b0) {
                    ey4Var.a0 = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + ey4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + ey4Var);
        }
        dy4 dy4Var = ey4Var.c0;
        if (dy4Var == null) {
            view = null;
        } else {
            view = dy4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        ey4Var.j().i = null;
        ey4Var.P.R();
        ey4Var.P.A(true);
        ey4Var.a = 7;
        ey4Var.Y = false;
        ey4Var.F();
        if (ey4Var.Y) {
            ey4Var.h0.e(dg6.ON_RESUME);
            iz4 iz4Var = ey4Var.P;
            iz4Var.H = false;
            iz4Var.I = false;
            iz4Var.O.g = false;
            iz4Var.u(7);
            this.a.R(ey4Var, false);
            this.b.d0(ey4Var.e, null);
            ey4Var.b = null;
            ey4Var.c = null;
            ey4Var.d = null;
            return;
        }
        jr4.e(ey4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + ey4Var);
        }
        ey4Var.P.R();
        ey4Var.P.A(true);
        ey4Var.a = 5;
        ey4Var.Y = false;
        ey4Var.H();
        if (ey4Var.Y) {
            ey4Var.h0.e(dg6.ON_START);
            iz4 iz4Var = ey4Var.P;
            iz4Var.H = false;
            iz4Var.I = false;
            iz4Var.O.g = false;
            iz4Var.u(5);
            this.a.U(ey4Var, false);
            return;
        }
        jr4.e(ey4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = hz4.K(3);
        ey4 ey4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + ey4Var);
        }
        iz4 iz4Var = ey4Var.P;
        iz4Var.I = true;
        iz4Var.O.g = true;
        iz4Var.u(4);
        ey4Var.h0.e(dg6.ON_STOP);
        ey4Var.a = 4;
        ey4Var.Y = false;
        ey4Var.I();
        if (ey4Var.Y) {
            this.a.V(ey4Var, false);
        } else {
            jr4.e(ey4Var, " did not call through to super.onStop()");
        }
    }

    public uz4(ct4 ct4Var, qra qraVar, ey4 ey4Var) {
        this.a = ct4Var;
        this.b = qraVar;
        this.c = ey4Var;
    }

    public uz4(ct4 ct4Var, qra qraVar, ey4 ey4Var, Bundle bundle) {
        this.a = ct4Var;
        this.b = qraVar;
        this.c = ey4Var;
        ey4Var.c = null;
        ey4Var.d = null;
        ey4Var.M = 0;
        ey4Var.I = false;
        ey4Var.w = false;
        ey4 ey4Var2 = ey4Var.h;
        ey4Var.n = ey4Var2 != null ? ey4Var2.e : null;
        ey4Var.h = null;
        ey4Var.b = bundle;
        ey4Var.f = bundle.getBundle("arguments");
    }
}
