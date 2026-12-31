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
public final class bt4 {
    public final nw3 a;
    public final r7g b;
    public final mr4 c;
    public boolean d = false;
    public int e = -1;

    public bt4(nw3 nw3Var, r7g r7gVar, ClassLoader classLoader, is4 is4Var, Bundle bundle) {
        this.a = nw3Var;
        this.b = r7gVar;
        at4 at4Var = (at4) bundle.getParcelable("state");
        mr4 a = is4Var.a(at4Var.a);
        a.e = at4Var.b;
        a.H = at4Var.c;
        a.J = at4Var.d;
        a.K = true;
        a.R = at4Var.e;
        a.S = at4Var.f;
        a.T = at4Var.h;
        a.W = at4Var.n;
        a.x = at4Var.r;
        a.V = at4Var.s;
        a.U = at4Var.w;
        a.g0 = n66.values()[at4Var.x];
        a.n = at4Var.y;
        a.r = at4Var.H;
        a.b0 = at4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (os4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + mr4Var);
        }
        Bundle bundle = mr4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        mr4Var.P.R();
        mr4Var.a = 3;
        mr4Var.Y = false;
        mr4Var.w();
        if (mr4Var.Y) {
            if (os4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + mr4Var);
            }
            mr4Var.b = null;
            ps4 ps4Var = mr4Var.P;
            ps4Var.H = false;
            ps4Var.I = false;
            ps4Var.O.g = false;
            ps4Var.u(4);
            this.a.t(mr4Var, false);
            return;
        }
        tk4.e(mr4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + mr4Var);
        }
        mr4 mr4Var2 = mr4Var.h;
        bt4 bt4Var = null;
        r7g r7gVar = this.b;
        if (mr4Var2 != null) {
            bt4 bt4Var2 = (bt4) ((HashMap) r7gVar.b).get(mr4Var2.e);
            if (bt4Var2 != null) {
                mr4Var.n = mr4Var.h.e;
                mr4Var.h = null;
                bt4Var = bt4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(mr4Var);
                mr4 mr4Var3 = mr4Var.h;
                sb.append(" declared target fragment ");
                sb.append(mr4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = mr4Var.n;
            if (str != null && (bt4Var = (bt4) ((HashMap) r7gVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(mr4Var);
                sb2.append(" declared target fragment ");
                une.b(c50.k(sb2, mr4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (bt4Var != null) {
            bt4Var.j();
        }
        os4 os4Var = mr4Var.N;
        mr4Var.O = os4Var.w;
        mr4Var.Q = os4Var.y;
        nw3 nw3Var = this.a;
        nw3Var.D(mr4Var, false);
        ArrayList arrayList = mr4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jr4) obj).a();
        }
        arrayList.clear();
        mr4Var.P.b(mr4Var.O, mr4Var.h(), mr4Var);
        mr4Var.a = 0;
        mr4Var.Y = false;
        mr4Var.y(mr4Var.O.b);
        if (mr4Var.Y) {
            Iterator it = mr4Var.N.p.iterator();
            while (it.hasNext()) {
                ((ss4) it.next()).a();
            }
            ps4 ps4Var = mr4Var.P;
            ps4Var.H = false;
            ps4Var.I = false;
            ps4Var.O.g = false;
            ps4Var.u(0);
            nw3Var.u(mr4Var, false);
            return;
        }
        tk4.e(mr4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        xd3 xd3Var;
        mr4 mr4Var = this.c;
        if (mr4Var.N == null) {
            return mr4Var.a;
        }
        int i = this.e;
        int ordinal = mr4Var.g0.ordinal();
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
        if (mr4Var.H) {
            boolean z = mr4Var.I;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, mr4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (mr4Var.J && mr4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!mr4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = mr4Var.Z;
        if (viewGroup != null) {
            mr4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof xd3) {
                xd3Var = (xd3) tag;
            } else {
                xd3Var = new xd3(viewGroup);
                viewGroup.setTag(2131296663, xd3Var);
            }
            Iterator it = xd3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = xd3Var.c.iterator();
                if (it2.hasNext()) {
                    ura uraVar = (ura) it2.next();
                    throw null;
                }
            } else {
                ura uraVar2 = (ura) it.next();
                throw null;
            }
        }
        if (mr4Var.x) {
            if (mr4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (mr4Var.a0 && mr4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (mr4Var.y) {
            i = Math.max(i, 3);
        }
        if (os4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + mr4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + mr4Var);
        }
        Bundle bundle2 = mr4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!mr4Var.e0) {
            nw3 nw3Var = this.a;
            nw3Var.E(mr4Var, false);
            mr4Var.P.R();
            mr4Var.a = 1;
            mr4Var.Y = false;
            mr4Var.h0.a(new Object());
            mr4Var.z(bundle);
            mr4Var.e0 = true;
            if (mr4Var.Y) {
                mr4Var.h0.e(m66.ON_CREATE);
                nw3Var.v(mr4Var, false);
                return;
            }
            tk4.e(mr4Var, " did not call through to super.onCreate()");
            return;
        }
        mr4Var.a = 1;
        mr4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        mr4 mr4Var = this.c;
        if (mr4Var.H) {
            return;
        }
        if (os4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + mr4Var);
        }
        Bundle bundle2 = mr4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = mr4Var.D(bundle);
        ViewGroup viewGroup2 = mr4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = mr4Var.S;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) mr4Var.N.x.b(i);
                    if (viewGroup == null) {
                        if (!mr4Var.K && !mr4Var.J) {
                            try {
                                str = mr4Var.K().getResources().getResourceName(mr4Var.S);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(mr4Var.S) + " (" + str + ") for fragment " + mr4Var);
                        }
                    } else if (!(viewGroup instanceof qr4)) {
                        ct4 ct4Var = dt4.a;
                        dt4.b(new ts4(mr4Var, "Attempting to add fragment " + mr4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        dt4.a(mr4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + mr4Var + " for a container view with no id");
                }
            }
        }
        mr4Var.Z = viewGroup;
        mr4Var.J(D, viewGroup, bundle);
        mr4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        mr4 r;
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + mr4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (mr4Var.x && !mr4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        r7g r7gVar = this.b;
        if (z) {
            r7gVar.R(mr4Var.e, null);
        } else {
            rs4 rs4Var = (rs4) r7gVar.d;
            if (rs4Var.b.containsKey(mr4Var.e) && rs4Var.e) {
                z2 = rs4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = mr4Var.n;
                if (str != null && (r = r7gVar.r(str)) != null && r.W) {
                    mr4Var.h = r;
                }
                mr4Var.a = 0;
                return;
            }
        }
        or4 or4Var = mr4Var.O;
        if (or4Var != null) {
            z3 = ((rs4) r7gVar.d).f;
        } else {
            Context context = or4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((rs4) r7gVar.d).c(mr4Var, false);
        }
        mr4Var.P.l();
        mr4Var.h0.e(m66.ON_DESTROY);
        mr4Var.a = 0;
        mr4Var.Y = false;
        mr4Var.e0 = false;
        mr4Var.A();
        if (mr4Var.Y) {
            this.a.w(mr4Var, false);
            ArrayList u = r7gVar.u();
            int size = u.size();
            while (i < size) {
                Object obj = u.get(i);
                i++;
                bt4 bt4Var = (bt4) obj;
                if (bt4Var != null) {
                    mr4 mr4Var2 = bt4Var.c;
                    if (mr4Var.e.equals(mr4Var2.n)) {
                        mr4Var2.h = mr4Var;
                        mr4Var2.n = null;
                    }
                }
            }
            String str2 = mr4Var.n;
            if (str2 != null) {
                mr4Var.h = r7gVar.r(str2);
            }
            r7gVar.I(this);
            return;
        }
        tk4.e(mr4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + mr4Var);
        }
        mr4Var.P.u(1);
        mr4Var.a = 1;
        mr4Var.Y = false;
        mr4Var.B();
        if (mr4Var.Y) {
            pra praVar = ((ee6) new w6b(mr4Var.f(), ee6.d).b(ee6.class)).b;
            int i = praVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((de6) praVar.b[i2]).j();
            }
            mr4Var.L = false;
            this.a.J(mr4Var, false);
            mr4Var.Z = null;
            mr4Var.i0.i(null);
            mr4Var.I = false;
            return;
        }
        tk4.e(mr4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + mr4Var);
        }
        mr4Var.a = -1;
        mr4Var.Y = false;
        mr4Var.C();
        if (mr4Var.Y) {
            ps4 ps4Var = mr4Var.P;
            if (!ps4Var.J) {
                ps4Var.l();
                mr4Var.P = new os4();
            }
            this.a.y(mr4Var, false);
            mr4Var.a = -1;
            mr4Var.O = null;
            mr4Var.Q = null;
            mr4Var.N = null;
            if (!mr4Var.x || mr4Var.v()) {
                rs4 rs4Var = (rs4) this.b.d;
                if (rs4Var.b.containsKey(mr4Var.e) && rs4Var.e) {
                    z = rs4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (os4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + mr4Var);
            }
            mr4Var.s();
            return;
        }
        tk4.e(mr4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        mr4 mr4Var = this.c;
        if (mr4Var.H && mr4Var.I && !mr4Var.L) {
            if (os4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + mr4Var);
            }
            Bundle bundle2 = mr4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            mr4Var.J(mr4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        r7g r7gVar = this.b;
        boolean z = this.d;
        mr4 mr4Var = this.c;
        if (z) {
            if (os4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + mr4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = mr4Var.a;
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
                                mr4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                mr4Var.a = 6;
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
                                mr4Var.a = 1;
                                continue;
                            case 2:
                                mr4Var.I = false;
                                mr4Var.a = 2;
                                continue;
                            case 3:
                                if (os4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + mr4Var);
                                }
                                mr4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                mr4Var.a = 5;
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
                    if (!z2 && i == -1 && mr4Var.x && !mr4Var.v()) {
                        if (os4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + mr4Var);
                        }
                        ((rs4) r7gVar.d).c(mr4Var, true);
                        r7gVar.I(this);
                        if (os4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + mr4Var);
                        }
                        mr4Var.s();
                    }
                    if (mr4Var.d0) {
                        os4 os4Var = mr4Var.N;
                        if (os4Var != null && mr4Var.w && os4.L(mr4Var)) {
                            os4Var.G = true;
                        }
                        mr4Var.d0 = false;
                        mr4Var.P.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + mr4Var);
        }
        mr4Var.P.u(5);
        mr4Var.h0.e(m66.ON_PAUSE);
        mr4Var.a = 6;
        mr4Var.Y = false;
        mr4Var.E();
        if (mr4Var.Y) {
            this.a.B(mr4Var, false);
        } else {
            tk4.e(mr4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        mr4 mr4Var = this.c;
        Bundle bundle = mr4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (mr4Var.b.getBundle("savedInstanceState") == null) {
                mr4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                mr4Var.c = mr4Var.b.getSparseParcelableArray("viewState");
                mr4Var.d = mr4Var.b.getBundle("viewRegistryState");
                at4 at4Var = (at4) mr4Var.b.getParcelable("state");
                if (at4Var != null) {
                    mr4Var.n = at4Var.y;
                    mr4Var.r = at4Var.H;
                    mr4Var.b0 = at4Var.I;
                }
                if (!mr4Var.b0) {
                    mr4Var.a0 = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + mr4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + mr4Var);
        }
        lr4 lr4Var = mr4Var.c0;
        if (lr4Var == null) {
            view = null;
        } else {
            view = lr4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        mr4Var.j().i = null;
        mr4Var.P.R();
        mr4Var.P.A(true);
        mr4Var.a = 7;
        mr4Var.Y = false;
        mr4Var.F();
        if (mr4Var.Y) {
            mr4Var.h0.e(m66.ON_RESUME);
            ps4 ps4Var = mr4Var.P;
            ps4Var.H = false;
            ps4Var.I = false;
            ps4Var.O.g = false;
            ps4Var.u(7);
            this.a.F(mr4Var, false);
            this.b.R(mr4Var.e, null);
            mr4Var.b = null;
            mr4Var.c = null;
            mr4Var.d = null;
            return;
        }
        tk4.e(mr4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + mr4Var);
        }
        mr4Var.P.R();
        mr4Var.P.A(true);
        mr4Var.a = 5;
        mr4Var.Y = false;
        mr4Var.H();
        if (mr4Var.Y) {
            mr4Var.h0.e(m66.ON_START);
            ps4 ps4Var = mr4Var.P;
            ps4Var.H = false;
            ps4Var.I = false;
            ps4Var.O.g = false;
            ps4Var.u(5);
            this.a.H(mr4Var, false);
            return;
        }
        tk4.e(mr4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = os4.K(3);
        mr4 mr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + mr4Var);
        }
        ps4 ps4Var = mr4Var.P;
        ps4Var.I = true;
        ps4Var.O.g = true;
        ps4Var.u(4);
        mr4Var.h0.e(m66.ON_STOP);
        mr4Var.a = 4;
        mr4Var.Y = false;
        mr4Var.I();
        if (mr4Var.Y) {
            this.a.I(mr4Var, false);
        } else {
            tk4.e(mr4Var, " did not call through to super.onStop()");
        }
    }

    public bt4(nw3 nw3Var, r7g r7gVar, mr4 mr4Var) {
        this.a = nw3Var;
        this.b = r7gVar;
        this.c = mr4Var;
    }

    public bt4(nw3 nw3Var, r7g r7gVar, mr4 mr4Var, Bundle bundle) {
        this.a = nw3Var;
        this.b = r7gVar;
        this.c = mr4Var;
        mr4Var.c = null;
        mr4Var.d = null;
        mr4Var.M = 0;
        mr4Var.I = false;
        mr4Var.w = false;
        mr4 mr4Var2 = mr4Var.h;
        mr4Var.n = mr4Var2 != null ? mr4Var2.e : null;
        mr4Var.h = null;
        mr4Var.b = bundle;
        mr4Var.f = bundle.getBundle("arguments");
    }
}
