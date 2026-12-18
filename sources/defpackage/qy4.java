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
public final class qy4 {
    public final lu4 a;
    public final zpa b;
    public final ax4 c;
    public boolean d = false;
    public int e = -1;

    public qy4(lu4 lu4Var, zpa zpaVar, ClassLoader classLoader, xx4 xx4Var, Bundle bundle) {
        this.a = lu4Var;
        this.b = zpaVar;
        py4 py4Var = (py4) bundle.getParcelable("state");
        ax4 a = xx4Var.a(py4Var.a);
        a.e = py4Var.b;
        a.H = py4Var.c;
        a.J = py4Var.d;
        a.K = true;
        a.R = py4Var.e;
        a.S = py4Var.f;
        a.T = py4Var.h;
        a.W = py4Var.n;
        a.x = py4Var.r;
        a.V = py4Var.s;
        a.U = py4Var.w;
        a.g0 = ve6.values()[py4Var.x];
        a.n = py4Var.y;
        a.r = py4Var.H;
        a.b0 = py4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (dy4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + ax4Var);
        }
        Bundle bundle = ax4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        ax4Var.P.R();
        ax4Var.a = 3;
        ax4Var.Y = false;
        ax4Var.w();
        if (ax4Var.Y) {
            if (dy4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + ax4Var);
            }
            ax4Var.b = null;
            ey4 ey4Var = ax4Var.P;
            ey4Var.H = false;
            ey4Var.I = false;
            ey4Var.O.g = false;
            ey4Var.u(4);
            this.a.i(ax4Var, false);
            return;
        }
        cq4.e(ax4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + ax4Var);
        }
        ax4 ax4Var2 = ax4Var.h;
        qy4 qy4Var = null;
        zpa zpaVar = this.b;
        if (ax4Var2 != null) {
            qy4 qy4Var2 = (qy4) ((HashMap) zpaVar.c).get(ax4Var2.e);
            if (qy4Var2 != null) {
                ax4Var.n = ax4Var.h.e;
                ax4Var.h = null;
                qy4Var = qy4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(ax4Var);
                ax4 ax4Var3 = ax4Var.h;
                sb.append(" declared target fragment ");
                sb.append(ax4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = ax4Var.n;
            if (str != null && (qy4Var = (qy4) ((HashMap) zpaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(ax4Var);
                sb2.append(" declared target fragment ");
                wzb.b(y40.k(sb2, ax4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (qy4Var != null) {
            qy4Var.j();
        }
        dy4 dy4Var = ax4Var.N;
        ax4Var.O = dy4Var.w;
        ax4Var.Q = dy4Var.y;
        lu4 lu4Var = this.a;
        lu4Var.x(ax4Var, false);
        ArrayList arrayList = ax4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xw4) obj).a();
        }
        arrayList.clear();
        ax4Var.P.b(ax4Var.O, ax4Var.h(), ax4Var);
        ax4Var.a = 0;
        ax4Var.Y = false;
        ax4Var.y(ax4Var.O.b);
        if (ax4Var.Y) {
            Iterator it = ax4Var.N.p.iterator();
            while (it.hasNext()) {
                ((hy4) it.next()).a();
            }
            ey4 ey4Var = ax4Var.P;
            ey4Var.H = false;
            ey4Var.I = false;
            ey4Var.O.g = false;
            ey4Var.u(0);
            lu4Var.j(ax4Var, false);
            return;
        }
        cq4.e(ax4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        mh3 mh3Var;
        ax4 ax4Var = this.c;
        if (ax4Var.N == null) {
            return ax4Var.a;
        }
        int i = this.e;
        int ordinal = ax4Var.g0.ordinal();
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
        if (ax4Var.H) {
            boolean z = ax4Var.I;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, ax4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (ax4Var.J && ax4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!ax4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = ax4Var.Z;
        if (viewGroup != null) {
            ax4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof mh3) {
                mh3Var = (mh3) tag;
            } else {
                mh3Var = new mh3(viewGroup);
                viewGroup.setTag(2131296663, mh3Var);
            }
            Iterator it = mh3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = mh3Var.c.iterator();
                if (it2.hasNext()) {
                    e6b e6bVar = (e6b) it2.next();
                    throw null;
                }
            } else {
                e6b e6bVar2 = (e6b) it.next();
                throw null;
            }
        }
        if (ax4Var.x) {
            if (ax4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (ax4Var.a0 && ax4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (ax4Var.y) {
            i = Math.max(i, 3);
        }
        if (dy4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + ax4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + ax4Var);
        }
        Bundle bundle2 = ax4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!ax4Var.e0) {
            lu4 lu4Var = this.a;
            lu4Var.B(ax4Var, false);
            ax4Var.P.R();
            ax4Var.a = 1;
            ax4Var.Y = false;
            ax4Var.h0.a(new Object());
            ax4Var.z(bundle);
            ax4Var.e0 = true;
            if (ax4Var.Y) {
                ax4Var.h0.e(ue6.ON_CREATE);
                lu4Var.k(ax4Var, false);
                return;
            }
            cq4.e(ax4Var, " did not call through to super.onCreate()");
            return;
        }
        ax4Var.a = 1;
        ax4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        ax4 ax4Var = this.c;
        if (ax4Var.H) {
            return;
        }
        if (dy4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + ax4Var);
        }
        Bundle bundle2 = ax4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = ax4Var.D(bundle);
        ViewGroup viewGroup2 = ax4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = ax4Var.S;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) ax4Var.N.x.b(i);
                    if (viewGroup == null) {
                        if (!ax4Var.K && !ax4Var.J) {
                            try {
                                str = ax4Var.K().getResources().getResourceName(ax4Var.S);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(ax4Var.S) + " (" + str + ") for fragment " + ax4Var);
                        }
                    } else if (!(viewGroup instanceof ex4)) {
                        ry4 ry4Var = sy4.a;
                        sy4.b(new iy4(ax4Var, "Attempting to add fragment " + ax4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        sy4.a(ax4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + ax4Var + " for a container view with no id");
                }
            }
        }
        ax4Var.Z = viewGroup;
        ax4Var.J(D, viewGroup, bundle);
        ax4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        ax4 t;
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + ax4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (ax4Var.x && !ax4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        zpa zpaVar = this.b;
        if (z) {
            zpaVar.d0(ax4Var.e, null);
        } else {
            gy4 gy4Var = (gy4) zpaVar.e;
            if (gy4Var.b.containsKey(ax4Var.e) && gy4Var.e) {
                z2 = gy4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = ax4Var.n;
                if (str != null && (t = zpaVar.t(str)) != null && t.W) {
                    ax4Var.h = t;
                }
                ax4Var.a = 0;
                return;
            }
        }
        cx4 cx4Var = ax4Var.O;
        if (cx4Var != null) {
            z3 = ((gy4) zpaVar.e).f;
        } else {
            Context context = cx4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((gy4) zpaVar.e).c(ax4Var, false);
        }
        ax4Var.P.l();
        ax4Var.h0.e(ue6.ON_DESTROY);
        ax4Var.a = 0;
        ax4Var.Y = false;
        ax4Var.e0 = false;
        ax4Var.A();
        if (ax4Var.Y) {
            this.a.n(ax4Var, false);
            ArrayList w = zpaVar.w();
            int size = w.size();
            while (i < size) {
                Object obj = w.get(i);
                i++;
                qy4 qy4Var = (qy4) obj;
                if (qy4Var != null) {
                    ax4 ax4Var2 = qy4Var.c;
                    if (ax4Var.e.equals(ax4Var2.n)) {
                        ax4Var2.h = ax4Var;
                        ax4Var2.n = null;
                    }
                }
            }
            String str2 = ax4Var.n;
            if (str2 != null) {
                ax4Var.h = zpaVar.t(str2);
            }
            zpaVar.O(this);
            return;
        }
        cq4.e(ax4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + ax4Var);
        }
        ax4Var.P.u(1);
        ax4Var.a = 1;
        ax4Var.Y = false;
        ax4Var.B();
        if (ax4Var.Y) {
            z5b z5bVar = ((sm6) new d99(ax4Var.f(), sm6.d).t(sm6.class)).b;
            int i = z5bVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((rm6) z5bVar.b[i2]).j();
            }
            ax4Var.L = false;
            this.a.J(ax4Var, false);
            ax4Var.Z = null;
            ax4Var.i0.i(null);
            ax4Var.I = false;
            return;
        }
        cq4.e(ax4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + ax4Var);
        }
        ax4Var.a = -1;
        ax4Var.Y = false;
        ax4Var.C();
        if (ax4Var.Y) {
            ey4 ey4Var = ax4Var.P;
            if (!ey4Var.J) {
                ey4Var.l();
                ax4Var.P = new dy4();
            }
            this.a.q(ax4Var, false);
            ax4Var.a = -1;
            ax4Var.O = null;
            ax4Var.Q = null;
            ax4Var.N = null;
            if (!ax4Var.x || ax4Var.v()) {
                gy4 gy4Var = (gy4) this.b.e;
                if (gy4Var.b.containsKey(ax4Var.e) && gy4Var.e) {
                    z = gy4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (dy4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + ax4Var);
            }
            ax4Var.s();
            return;
        }
        cq4.e(ax4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        ax4 ax4Var = this.c;
        if (ax4Var.H && ax4Var.I && !ax4Var.L) {
            if (dy4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + ax4Var);
            }
            Bundle bundle2 = ax4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            ax4Var.J(ax4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        zpa zpaVar = this.b;
        boolean z = this.d;
        ax4 ax4Var = this.c;
        if (z) {
            if (dy4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + ax4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = ax4Var.a;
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
                                ax4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                ax4Var.a = 6;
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
                                ax4Var.a = 1;
                                continue;
                            case 2:
                                ax4Var.I = false;
                                ax4Var.a = 2;
                                continue;
                            case 3:
                                if (dy4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + ax4Var);
                                }
                                ax4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                ax4Var.a = 5;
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
                    if (!z2 && i == -1 && ax4Var.x && !ax4Var.v()) {
                        if (dy4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + ax4Var);
                        }
                        ((gy4) zpaVar.e).c(ax4Var, true);
                        zpaVar.O(this);
                        if (dy4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + ax4Var);
                        }
                        ax4Var.s();
                    }
                    if (ax4Var.d0) {
                        dy4 dy4Var = ax4Var.N;
                        if (dy4Var != null && ax4Var.w && dy4.L(ax4Var)) {
                            dy4Var.G = true;
                        }
                        ax4Var.d0 = false;
                        ax4Var.P.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + ax4Var);
        }
        ax4Var.P.u(5);
        ax4Var.h0.e(ue6.ON_PAUSE);
        ax4Var.a = 6;
        ax4Var.Y = false;
        ax4Var.E();
        if (ax4Var.Y) {
            this.a.r(ax4Var, false);
        } else {
            cq4.e(ax4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        ax4 ax4Var = this.c;
        Bundle bundle = ax4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (ax4Var.b.getBundle("savedInstanceState") == null) {
                ax4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                ax4Var.c = ax4Var.b.getSparseParcelableArray("viewState");
                ax4Var.d = ax4Var.b.getBundle("viewRegistryState");
                py4 py4Var = (py4) ax4Var.b.getParcelable("state");
                if (py4Var != null) {
                    ax4Var.n = py4Var.y;
                    ax4Var.r = py4Var.H;
                    ax4Var.b0 = py4Var.I;
                }
                if (!ax4Var.b0) {
                    ax4Var.a0 = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + ax4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + ax4Var);
        }
        zw4 zw4Var = ax4Var.c0;
        if (zw4Var == null) {
            view = null;
        } else {
            view = zw4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        ax4Var.j().i = null;
        ax4Var.P.R();
        ax4Var.P.A(true);
        ax4Var.a = 7;
        ax4Var.Y = false;
        ax4Var.F();
        if (ax4Var.Y) {
            ax4Var.h0.e(ue6.ON_RESUME);
            ey4 ey4Var = ax4Var.P;
            ey4Var.H = false;
            ey4Var.I = false;
            ey4Var.O.g = false;
            ey4Var.u(7);
            this.a.C(ax4Var, false);
            this.b.d0(ax4Var.e, null);
            ax4Var.b = null;
            ax4Var.c = null;
            ax4Var.d = null;
            return;
        }
        cq4.e(ax4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + ax4Var);
        }
        ax4Var.P.R();
        ax4Var.P.A(true);
        ax4Var.a = 5;
        ax4Var.Y = false;
        ax4Var.H();
        if (ax4Var.Y) {
            ax4Var.h0.e(ue6.ON_START);
            ey4 ey4Var = ax4Var.P;
            ey4Var.H = false;
            ey4Var.I = false;
            ey4Var.O.g = false;
            ey4Var.u(5);
            this.a.E(ax4Var, false);
            return;
        }
        cq4.e(ax4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = dy4.K(3);
        ax4 ax4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + ax4Var);
        }
        ey4 ey4Var = ax4Var.P;
        ey4Var.I = true;
        ey4Var.O.g = true;
        ey4Var.u(4);
        ax4Var.h0.e(ue6.ON_STOP);
        ax4Var.a = 4;
        ax4Var.Y = false;
        ax4Var.I();
        if (ax4Var.Y) {
            this.a.G(ax4Var, false);
        } else {
            cq4.e(ax4Var, " did not call through to super.onStop()");
        }
    }

    public qy4(lu4 lu4Var, zpa zpaVar, ax4 ax4Var) {
        this.a = lu4Var;
        this.b = zpaVar;
        this.c = ax4Var;
    }

    public qy4(lu4 lu4Var, zpa zpaVar, ax4 ax4Var, Bundle bundle) {
        this.a = lu4Var;
        this.b = zpaVar;
        this.c = ax4Var;
        ax4Var.c = null;
        ax4Var.d = null;
        ax4Var.M = 0;
        ax4Var.I = false;
        ax4Var.w = false;
        ax4 ax4Var2 = ax4Var.h;
        ax4Var.n = ax4Var2 != null ? ax4Var2.e : null;
        ax4Var.h = null;
        ax4Var.b = bundle;
        ax4Var.f = bundle.getBundle("arguments");
    }
}
