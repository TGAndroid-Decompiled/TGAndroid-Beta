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
public final class pv4 {
    public final kf4 a;
    public final zzf b;
    public final au4 c;
    public boolean d = false;
    public int e = -1;

    public pv4(kf4 kf4Var, zzf zzfVar, ClassLoader classLoader, wu4 wu4Var, Bundle bundle) {
        this.a = kf4Var;
        this.b = zzfVar;
        ov4 ov4Var = (ov4) bundle.getParcelable("state");
        au4 a = wu4Var.a(ov4Var.a);
        a.e = ov4Var.b;
        a.H = ov4Var.c;
        a.J = ov4Var.d;
        a.K = true;
        a.R = ov4Var.e;
        a.S = ov4Var.f;
        a.T = ov4Var.h;
        a.W = ov4Var.n;
        a.x = ov4Var.r;
        a.V = ov4Var.s;
        a.U = ov4Var.w;
        a.g0 = y96.values()[ov4Var.x];
        a.n = ov4Var.y;
        a.r = ov4Var.H;
        a.b0 = ov4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (cv4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + au4Var);
        }
        Bundle bundle = au4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        au4Var.P.R();
        au4Var.a = 3;
        au4Var.Y = false;
        au4Var.w();
        if (au4Var.Y) {
            if (cv4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + au4Var);
            }
            au4Var.b = null;
            dv4 dv4Var = au4Var.P;
            dv4Var.H = false;
            dv4Var.I = false;
            dv4Var.O.g = false;
            dv4Var.u(4);
            this.a.t(au4Var, false);
            return;
        }
        gn4.e(au4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + au4Var);
        }
        au4 au4Var2 = au4Var.h;
        pv4 pv4Var = null;
        zzf zzfVar = this.b;
        if (au4Var2 != null) {
            pv4 pv4Var2 = (pv4) ((HashMap) zzfVar.c).get(au4Var2.e);
            if (pv4Var2 != null) {
                au4Var.n = au4Var.h.e;
                au4Var.h = null;
                pv4Var = pv4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(au4Var);
                au4 au4Var3 = au4Var.h;
                sb.append(" declared target fragment ");
                sb.append(au4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = au4Var.n;
            if (str != null && (pv4Var = (pv4) ((HashMap) zzfVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(au4Var);
                sb2.append(" declared target fragment ");
                rfe.b(h50.k(sb2, au4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (pv4Var != null) {
            pv4Var.j();
        }
        cv4 cv4Var = au4Var.N;
        au4Var.O = cv4Var.w;
        au4Var.Q = cv4Var.y;
        kf4 kf4Var = this.a;
        kf4Var.z(au4Var, false);
        ArrayList arrayList = au4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xt4) obj).a();
        }
        arrayList.clear();
        au4Var.P.b(au4Var.O, au4Var.h(), au4Var);
        au4Var.a = 0;
        au4Var.Y = false;
        au4Var.y(au4Var.O.b);
        if (au4Var.Y) {
            Iterator it = au4Var.N.p.iterator();
            while (it.hasNext()) {
                ((gv4) it.next()).a();
            }
            dv4 dv4Var = au4Var.P;
            dv4Var.H = false;
            dv4Var.I = false;
            dv4Var.O.g = false;
            dv4Var.u(0);
            kf4Var.u(au4Var, false);
            return;
        }
        gn4.e(au4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        of3 of3Var;
        au4 au4Var = this.c;
        if (au4Var.N == null) {
            return au4Var.a;
        }
        int i = this.e;
        int ordinal = au4Var.g0.ordinal();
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
        if (au4Var.H) {
            boolean z = au4Var.I;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, au4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (au4Var.J && au4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!au4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = au4Var.Z;
        if (viewGroup != null) {
            au4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof of3) {
                of3Var = (of3) tag;
            } else {
                of3Var = new of3(viewGroup);
                viewGroup.setTag(2131296663, of3Var);
            }
            Iterator it = of3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = of3Var.c.iterator();
                if (it2.hasNext()) {
                    mya myaVar = (mya) it2.next();
                    throw null;
                }
            } else {
                mya myaVar2 = (mya) it.next();
                throw null;
            }
        }
        if (au4Var.x) {
            if (au4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (au4Var.a0 && au4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (au4Var.y) {
            i = Math.max(i, 3);
        }
        if (cv4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + au4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + au4Var);
        }
        Bundle bundle2 = au4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!au4Var.e0) {
            kf4 kf4Var = this.a;
            kf4Var.A(au4Var, false);
            au4Var.P.R();
            au4Var.a = 1;
            au4Var.Y = false;
            au4Var.h0.a(new Object());
            au4Var.z(bundle);
            au4Var.e0 = true;
            if (au4Var.Y) {
                au4Var.h0.e(x96.ON_CREATE);
                kf4Var.v(au4Var, false);
                return;
            }
            gn4.e(au4Var, " did not call through to super.onCreate()");
            return;
        }
        au4Var.a = 1;
        au4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        au4 au4Var = this.c;
        if (au4Var.H) {
            return;
        }
        if (cv4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + au4Var);
        }
        Bundle bundle2 = au4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = au4Var.D(bundle);
        ViewGroup viewGroup2 = au4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = au4Var.S;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) au4Var.N.x.b(i);
                    if (viewGroup == null) {
                        if (!au4Var.K && !au4Var.J) {
                            try {
                                str = au4Var.K().getResources().getResourceName(au4Var.S);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(au4Var.S) + " (" + str + ") for fragment " + au4Var);
                        }
                    } else if (!(viewGroup instanceof eu4)) {
                        qv4 qv4Var = rv4.a;
                        rv4.b(new hv4(au4Var, "Attempting to add fragment " + au4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        rv4.a(au4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + au4Var + " for a container view with no id");
                }
            }
        }
        au4Var.Z = viewGroup;
        au4Var.J(D, viewGroup, bundle);
        au4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        au4 m;
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + au4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (au4Var.x && !au4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        zzf zzfVar = this.b;
        if (z) {
            zzfVar.E(au4Var.e, null);
        } else {
            fv4 fv4Var = (fv4) zzfVar.e;
            if (fv4Var.b.containsKey(au4Var.e) && fv4Var.e) {
                z2 = fv4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = au4Var.n;
                if (str != null && (m = zzfVar.m(str)) != null && m.W) {
                    au4Var.h = m;
                }
                au4Var.a = 0;
                return;
            }
        }
        cu4 cu4Var = au4Var.O;
        if (cu4Var != null) {
            z3 = ((fv4) zzfVar.e).f;
        } else {
            Context context = cu4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((fv4) zzfVar.e).c(au4Var, false);
        }
        au4Var.P.l();
        au4Var.h0.e(x96.ON_DESTROY);
        au4Var.a = 0;
        au4Var.Y = false;
        au4Var.e0 = false;
        au4Var.A();
        if (au4Var.Y) {
            this.a.w(au4Var, false);
            ArrayList q = zzfVar.q();
            int size = q.size();
            while (i < size) {
                Object obj = q.get(i);
                i++;
                pv4 pv4Var = (pv4) obj;
                if (pv4Var != null) {
                    au4 au4Var2 = pv4Var.c;
                    if (au4Var.e.equals(au4Var2.n)) {
                        au4Var2.h = au4Var;
                        au4Var2.n = null;
                    }
                }
            }
            String str2 = au4Var.n;
            if (str2 != null) {
                au4Var.h = zzfVar.m(str2);
            }
            zzfVar.v(this);
            return;
        }
        gn4.e(au4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + au4Var);
        }
        au4Var.P.u(1);
        au4Var.a = 1;
        au4Var.Y = false;
        au4Var.B();
        if (au4Var.Y) {
            hya hyaVar = ((sh6) new hj8(au4Var.f(), sh6.d).L1(sh6.class)).b;
            int i = hyaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((rh6) hyaVar.b[i2]).j();
            }
            au4Var.L = false;
            this.a.G(au4Var, false);
            au4Var.Z = null;
            au4Var.i0.i(null);
            au4Var.I = false;
            return;
        }
        gn4.e(au4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + au4Var);
        }
        au4Var.a = -1;
        au4Var.Y = false;
        au4Var.C();
        if (au4Var.Y) {
            dv4 dv4Var = au4Var.P;
            if (!dv4Var.J) {
                dv4Var.l();
                au4Var.P = new cv4();
            }
            this.a.x(au4Var, false);
            au4Var.a = -1;
            au4Var.O = null;
            au4Var.Q = null;
            au4Var.N = null;
            if (!au4Var.x || au4Var.v()) {
                fv4 fv4Var = (fv4) this.b.e;
                if (fv4Var.b.containsKey(au4Var.e) && fv4Var.e) {
                    z = fv4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (cv4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + au4Var);
            }
            au4Var.s();
            return;
        }
        gn4.e(au4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        au4 au4Var = this.c;
        if (au4Var.H && au4Var.I && !au4Var.L) {
            if (cv4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + au4Var);
            }
            Bundle bundle2 = au4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            au4Var.J(au4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        zzf zzfVar = this.b;
        boolean z = this.d;
        au4 au4Var = this.c;
        if (z) {
            if (cv4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + au4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = au4Var.a;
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
                                au4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                au4Var.a = 6;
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
                                au4Var.a = 1;
                                continue;
                            case 2:
                                au4Var.I = false;
                                au4Var.a = 2;
                                continue;
                            case 3:
                                if (cv4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + au4Var);
                                }
                                au4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                au4Var.a = 5;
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
                    if (!z2 && i == -1 && au4Var.x && !au4Var.v()) {
                        if (cv4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + au4Var);
                        }
                        ((fv4) zzfVar.e).c(au4Var, true);
                        zzfVar.v(this);
                        if (cv4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + au4Var);
                        }
                        au4Var.s();
                    }
                    if (au4Var.d0) {
                        cv4 cv4Var = au4Var.N;
                        if (cv4Var != null && au4Var.w && cv4.L(au4Var)) {
                            cv4Var.G = true;
                        }
                        au4Var.d0 = false;
                        au4Var.P.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + au4Var);
        }
        au4Var.P.u(5);
        au4Var.h0.e(x96.ON_PAUSE);
        au4Var.a = 6;
        au4Var.Y = false;
        au4Var.E();
        if (au4Var.Y) {
            this.a.y(au4Var, false);
        } else {
            gn4.e(au4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        au4 au4Var = this.c;
        Bundle bundle = au4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (au4Var.b.getBundle("savedInstanceState") == null) {
                au4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                au4Var.c = au4Var.b.getSparseParcelableArray("viewState");
                au4Var.d = au4Var.b.getBundle("viewRegistryState");
                ov4 ov4Var = (ov4) au4Var.b.getParcelable("state");
                if (ov4Var != null) {
                    au4Var.n = ov4Var.y;
                    au4Var.r = ov4Var.H;
                    au4Var.b0 = ov4Var.I;
                }
                if (!au4Var.b0) {
                    au4Var.a0 = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + au4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + au4Var);
        }
        zt4 zt4Var = au4Var.c0;
        if (zt4Var == null) {
            view = null;
        } else {
            view = zt4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        au4Var.j().i = null;
        au4Var.P.R();
        au4Var.P.A(true);
        au4Var.a = 7;
        au4Var.Y = false;
        au4Var.F();
        if (au4Var.Y) {
            au4Var.h0.e(x96.ON_RESUME);
            dv4 dv4Var = au4Var.P;
            dv4Var.H = false;
            dv4Var.I = false;
            dv4Var.O.g = false;
            dv4Var.u(7);
            this.a.B(au4Var, false);
            this.b.E(au4Var.e, null);
            au4Var.b = null;
            au4Var.c = null;
            au4Var.d = null;
            return;
        }
        gn4.e(au4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + au4Var);
        }
        au4Var.P.R();
        au4Var.P.A(true);
        au4Var.a = 5;
        au4Var.Y = false;
        au4Var.H();
        if (au4Var.Y) {
            au4Var.h0.e(x96.ON_START);
            dv4 dv4Var = au4Var.P;
            dv4Var.H = false;
            dv4Var.I = false;
            dv4Var.O.g = false;
            dv4Var.u(5);
            this.a.E(au4Var, false);
            return;
        }
        gn4.e(au4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = cv4.K(3);
        au4 au4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + au4Var);
        }
        dv4 dv4Var = au4Var.P;
        dv4Var.I = true;
        dv4Var.O.g = true;
        dv4Var.u(4);
        au4Var.h0.e(x96.ON_STOP);
        au4Var.a = 4;
        au4Var.Y = false;
        au4Var.I();
        if (au4Var.Y) {
            this.a.F(au4Var, false);
        } else {
            gn4.e(au4Var, " did not call through to super.onStop()");
        }
    }

    public pv4(kf4 kf4Var, zzf zzfVar, au4 au4Var) {
        this.a = kf4Var;
        this.b = zzfVar;
        this.c = au4Var;
    }

    public pv4(kf4 kf4Var, zzf zzfVar, au4 au4Var, Bundle bundle) {
        this.a = kf4Var;
        this.b = zzfVar;
        this.c = au4Var;
        au4Var.c = null;
        au4Var.d = null;
        au4Var.M = 0;
        au4Var.I = false;
        au4Var.w = false;
        au4 au4Var2 = au4Var.h;
        au4Var.n = au4Var2 != null ? au4Var2.e : null;
        au4Var.h = null;
        au4Var.b = bundle;
        au4Var.f = bundle.getBundle("arguments");
    }
}
