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
public final class sz4 {
    public final at4 a;
    public final qqa b;
    public final cy4 c;
    public boolean d = false;
    public int e = -1;

    public sz4(at4 at4Var, qqa qqaVar, ClassLoader classLoader, zy4 zy4Var, Bundle bundle) {
        this.a = at4Var;
        this.b = qqaVar;
        rz4 rz4Var = (rz4) bundle.getParcelable("state");
        cy4 a = zy4Var.a(rz4Var.a);
        a.e = rz4Var.b;
        a.H = rz4Var.c;
        a.J = rz4Var.d;
        a.K = true;
        a.R = rz4Var.e;
        a.S = rz4Var.f;
        a.T = rz4Var.h;
        a.W = rz4Var.n;
        a.x = rz4Var.r;
        a.V = rz4Var.s;
        a.U = rz4Var.w;
        a.g0 = bg6.values()[rz4Var.x];
        a.n = rz4Var.y;
        a.r = rz4Var.H;
        a.b0 = rz4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (fz4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + cy4Var);
        }
        Bundle bundle = cy4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        cy4Var.P.R();
        cy4Var.a = 3;
        cy4Var.Y = false;
        cy4Var.w();
        if (cy4Var.Y) {
            if (fz4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + cy4Var);
            }
            cy4Var.b = null;
            gz4 gz4Var = cy4Var.P;
            gz4Var.H = false;
            gz4Var.I = false;
            gz4Var.O.g = false;
            gz4Var.u(4);
            this.a.r(cy4Var, false);
            return;
        }
        hr4.d(cy4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + cy4Var);
        }
        cy4 cy4Var2 = cy4Var.h;
        sz4 sz4Var = null;
        qqa qqaVar = this.b;
        if (cy4Var2 != null) {
            sz4 sz4Var2 = (sz4) ((HashMap) qqaVar.c).get(cy4Var2.e);
            if (sz4Var2 != null) {
                cy4Var.n = cy4Var.h.e;
                cy4Var.h = null;
                sz4Var = sz4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(cy4Var);
                cy4 cy4Var3 = cy4Var.h;
                sb.append(" declared target fragment ");
                sb.append(cy4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = cy4Var.n;
            if (str != null && (sz4Var = (sz4) ((HashMap) qqaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(cy4Var);
                sb2.append(" declared target fragment ");
                qac.g(y50.k(sb2, cy4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (sz4Var != null) {
            sz4Var.j();
        }
        fz4 fz4Var = cy4Var.N;
        cy4Var.O = fz4Var.w;
        cy4Var.Q = fz4Var.y;
        at4 at4Var = this.a;
        at4Var.M(cy4Var, false);
        ArrayList arrayList = cy4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zx4) obj).a();
        }
        arrayList.clear();
        cy4Var.P.b(cy4Var.O, cy4Var.h(), cy4Var);
        cy4Var.a = 0;
        cy4Var.Y = false;
        cy4Var.y(cy4Var.O.b);
        if (cy4Var.Y) {
            Iterator it = cy4Var.N.p.iterator();
            while (it.hasNext()) {
                ((jz4) it.next()).a();
            }
            gz4 gz4Var = cy4Var.P;
            gz4Var.H = false;
            gz4Var.I = false;
            gz4Var.O.g = false;
            gz4Var.u(0);
            at4Var.w(cy4Var, false);
            return;
        }
        hr4.d(cy4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        pi3 pi3Var;
        cy4 cy4Var = this.c;
        if (cy4Var.N == null) {
            return cy4Var.a;
        }
        int i = this.e;
        int ordinal = cy4Var.g0.ordinal();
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
        if (cy4Var.H) {
            boolean z = cy4Var.I;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, cy4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (cy4Var.J && cy4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!cy4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = cy4Var.Z;
        if (viewGroup != null) {
            cy4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof pi3) {
                pi3Var = (pi3) tag;
            } else {
                pi3Var = new pi3(viewGroup);
                viewGroup.setTag(2131296663, pi3Var);
            }
            Iterator it = pi3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = pi3Var.c.iterator();
                if (it2.hasNext()) {
                    b7b b7bVar = (b7b) it2.next();
                    throw null;
                }
            } else {
                b7b b7bVar2 = (b7b) it.next();
                throw null;
            }
        }
        if (cy4Var.x) {
            if (cy4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (cy4Var.a0 && cy4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (cy4Var.y) {
            i = Math.max(i, 3);
        }
        if (fz4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + cy4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + cy4Var);
        }
        Bundle bundle2 = cy4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!cy4Var.e0) {
            at4 at4Var = this.a;
            at4Var.Q(cy4Var, false);
            cy4Var.P.R();
            cy4Var.a = 1;
            cy4Var.Y = false;
            cy4Var.h0.a(new Object());
            cy4Var.z(bundle);
            cy4Var.e0 = true;
            if (cy4Var.Y) {
                cy4Var.h0.e(ag6.ON_CREATE);
                at4Var.z(cy4Var, false);
                return;
            }
            hr4.d(cy4Var, " did not call through to super.onCreate()");
            return;
        }
        cy4Var.a = 1;
        cy4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        cy4 cy4Var = this.c;
        if (cy4Var.H) {
            return;
        }
        if (fz4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + cy4Var);
        }
        Bundle bundle2 = cy4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = cy4Var.D(bundle);
        ViewGroup viewGroup2 = cy4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = cy4Var.S;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) cy4Var.N.x.b(i);
                    if (viewGroup == null) {
                        if (!cy4Var.K && !cy4Var.J) {
                            try {
                                str = cy4Var.K().getResources().getResourceName(cy4Var.S);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(cy4Var.S) + " (" + str + ") for fragment " + cy4Var);
                        }
                    } else if (!(viewGroup instanceof gy4)) {
                        tz4 tz4Var = uz4.a;
                        uz4.b(new kz4(cy4Var, "Attempting to add fragment " + cy4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        uz4.a(cy4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + cy4Var + " for a container view with no id");
                }
            }
        }
        cy4Var.Z = viewGroup;
        cy4Var.J(D, viewGroup, bundle);
        cy4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        cy4 r;
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + cy4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (cy4Var.x && !cy4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        qqa qqaVar = this.b;
        if (z) {
            qqaVar.d0(cy4Var.e, null);
        } else {
            iz4 iz4Var = (iz4) qqaVar.e;
            if (iz4Var.b.containsKey(cy4Var.e) && iz4Var.e) {
                z2 = iz4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = cy4Var.n;
                if (str != null && (r = qqaVar.r(str)) != null && r.W) {
                    cy4Var.h = r;
                }
                cy4Var.a = 0;
                return;
            }
        }
        ey4 ey4Var = cy4Var.O;
        if (ey4Var != null) {
            z3 = ((iz4) qqaVar.e).f;
        } else {
            Context context = ey4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((iz4) qqaVar.e).c(cy4Var, false);
        }
        cy4Var.P.l();
        cy4Var.h0.e(ag6.ON_DESTROY);
        cy4Var.a = 0;
        cy4Var.Y = false;
        cy4Var.e0 = false;
        cy4Var.A();
        if (cy4Var.Y) {
            this.a.A(cy4Var, false);
            ArrayList w = qqaVar.w();
            int size = w.size();
            while (i < size) {
                Object obj = w.get(i);
                i++;
                sz4 sz4Var = (sz4) obj;
                if (sz4Var != null) {
                    cy4 cy4Var2 = sz4Var.c;
                    if (cy4Var.e.equals(cy4Var2.n)) {
                        cy4Var2.h = cy4Var;
                        cy4Var2.n = null;
                    }
                }
            }
            String str2 = cy4Var.n;
            if (str2 != null) {
                cy4Var.h = qqaVar.r(str2);
            }
            qqaVar.O(this);
            return;
        }
        hr4.d(cy4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + cy4Var);
        }
        cy4Var.P.u(1);
        cy4Var.a = 1;
        cy4Var.Y = false;
        cy4Var.B();
        if (cy4Var.Y) {
            w6b w6bVar = ((yn6) new r29(cy4Var.f(), yn6.d).x(yn6.class)).b;
            int i = w6bVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((xn6) w6bVar.b[i2]).j();
            }
            cy4Var.L = false;
            this.a.W(cy4Var, false);
            cy4Var.Z = null;
            cy4Var.i0.i(null);
            cy4Var.I = false;
            return;
        }
        hr4.d(cy4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + cy4Var);
        }
        cy4Var.a = -1;
        cy4Var.Y = false;
        cy4Var.C();
        if (cy4Var.Y) {
            gz4 gz4Var = cy4Var.P;
            if (!gz4Var.J) {
                gz4Var.l();
                cy4Var.P = new fz4();
            }
            this.a.E(cy4Var, false);
            cy4Var.a = -1;
            cy4Var.O = null;
            cy4Var.Q = null;
            cy4Var.N = null;
            if (!cy4Var.x || cy4Var.v()) {
                iz4 iz4Var = (iz4) this.b.e;
                if (iz4Var.b.containsKey(cy4Var.e) && iz4Var.e) {
                    z = iz4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (fz4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + cy4Var);
            }
            cy4Var.s();
            return;
        }
        hr4.d(cy4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        cy4 cy4Var = this.c;
        if (cy4Var.H && cy4Var.I && !cy4Var.L) {
            if (fz4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + cy4Var);
            }
            Bundle bundle2 = cy4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            cy4Var.J(cy4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        qqa qqaVar = this.b;
        boolean z = this.d;
        cy4 cy4Var = this.c;
        if (z) {
            if (fz4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + cy4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = cy4Var.a;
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
                                cy4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                cy4Var.a = 6;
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
                                cy4Var.a = 1;
                                continue;
                            case 2:
                                cy4Var.I = false;
                                cy4Var.a = 2;
                                continue;
                            case 3:
                                if (fz4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + cy4Var);
                                }
                                cy4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                cy4Var.a = 5;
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
                    if (!z2 && i == -1 && cy4Var.x && !cy4Var.v()) {
                        if (fz4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + cy4Var);
                        }
                        ((iz4) qqaVar.e).c(cy4Var, true);
                        qqaVar.O(this);
                        if (fz4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + cy4Var);
                        }
                        cy4Var.s();
                    }
                    if (cy4Var.d0) {
                        fz4 fz4Var = cy4Var.N;
                        if (fz4Var != null && cy4Var.w && fz4.L(cy4Var)) {
                            fz4Var.G = true;
                        }
                        cy4Var.d0 = false;
                        cy4Var.P.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + cy4Var);
        }
        cy4Var.P.u(5);
        cy4Var.h0.e(ag6.ON_PAUSE);
        cy4Var.a = 6;
        cy4Var.Y = false;
        cy4Var.E();
        if (cy4Var.Y) {
            this.a.F(cy4Var, false);
        } else {
            hr4.d(cy4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        cy4 cy4Var = this.c;
        Bundle bundle = cy4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (cy4Var.b.getBundle("savedInstanceState") == null) {
                cy4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                cy4Var.c = cy4Var.b.getSparseParcelableArray("viewState");
                cy4Var.d = cy4Var.b.getBundle("viewRegistryState");
                rz4 rz4Var = (rz4) cy4Var.b.getParcelable("state");
                if (rz4Var != null) {
                    cy4Var.n = rz4Var.y;
                    cy4Var.r = rz4Var.H;
                    cy4Var.b0 = rz4Var.I;
                }
                if (!cy4Var.b0) {
                    cy4Var.a0 = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + cy4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + cy4Var);
        }
        by4 by4Var = cy4Var.c0;
        if (by4Var == null) {
            view = null;
        } else {
            view = by4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        cy4Var.j().i = null;
        cy4Var.P.R();
        cy4Var.P.A(true);
        cy4Var.a = 7;
        cy4Var.Y = false;
        cy4Var.F();
        if (cy4Var.Y) {
            cy4Var.h0.e(ag6.ON_RESUME);
            gz4 gz4Var = cy4Var.P;
            gz4Var.H = false;
            gz4Var.I = false;
            gz4Var.O.g = false;
            gz4Var.u(7);
            this.a.R(cy4Var, false);
            this.b.d0(cy4Var.e, null);
            cy4Var.b = null;
            cy4Var.c = null;
            cy4Var.d = null;
            return;
        }
        hr4.d(cy4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + cy4Var);
        }
        cy4Var.P.R();
        cy4Var.P.A(true);
        cy4Var.a = 5;
        cy4Var.Y = false;
        cy4Var.H();
        if (cy4Var.Y) {
            cy4Var.h0.e(ag6.ON_START);
            gz4 gz4Var = cy4Var.P;
            gz4Var.H = false;
            gz4Var.I = false;
            gz4Var.O.g = false;
            gz4Var.u(5);
            this.a.U(cy4Var, false);
            return;
        }
        hr4.d(cy4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = fz4.K(3);
        cy4 cy4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + cy4Var);
        }
        gz4 gz4Var = cy4Var.P;
        gz4Var.I = true;
        gz4Var.O.g = true;
        gz4Var.u(4);
        cy4Var.h0.e(ag6.ON_STOP);
        cy4Var.a = 4;
        cy4Var.Y = false;
        cy4Var.I();
        if (cy4Var.Y) {
            this.a.V(cy4Var, false);
        } else {
            hr4.d(cy4Var, " did not call through to super.onStop()");
        }
    }

    public sz4(at4 at4Var, qqa qqaVar, cy4 cy4Var) {
        this.a = at4Var;
        this.b = qqaVar;
        this.c = cy4Var;
    }

    public sz4(at4 at4Var, qqa qqaVar, cy4 cy4Var, Bundle bundle) {
        this.a = at4Var;
        this.b = qqaVar;
        this.c = cy4Var;
        cy4Var.c = null;
        cy4Var.d = null;
        cy4Var.M = 0;
        cy4Var.I = false;
        cy4Var.w = false;
        cy4 cy4Var2 = cy4Var.h;
        cy4Var.n = cy4Var2 != null ? cy4Var2.e : null;
        cy4Var.h = null;
        cy4Var.b = bundle;
        cy4Var.f = bundle.getBundle("arguments");
    }
}
