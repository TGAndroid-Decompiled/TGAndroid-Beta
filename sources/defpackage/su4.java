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
public final class su4 {
    public final vt4 a;
    public final wha b;
    public final bt4 c;
    public boolean d = false;
    public int e = -1;

    public su4(vt4 vt4Var, wha whaVar, ClassLoader classLoader, zt4 zt4Var, Bundle bundle) {
        this.a = vt4Var;
        this.b = whaVar;
        ru4 ru4Var = (ru4) bundle.getParcelable("state");
        bt4 a = zt4Var.a(ru4Var.a);
        a.e = ru4Var.b;
        a.E = ru4Var.c;
        a.G = ru4Var.d;
        a.H = true;
        a.O = ru4Var.e;
        a.P = ru4Var.f;
        a.Q = ru4Var.h;
        a.T = ru4Var.n;
        a.x = ru4Var.r;
        a.S = ru4Var.s;
        a.R = ru4Var.w;
        a.d0 = m96.values()[ru4Var.x];
        a.n = ru4Var.y;
        a.r = ru4Var.E;
        a.Y = ru4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (fu4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + bt4Var);
        }
        Bundle bundle = bt4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        bt4Var.M.R();
        bt4Var.a = 3;
        bt4Var.V = false;
        bt4Var.w();
        if (bt4Var.V) {
            if (fu4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + bt4Var);
            }
            bt4Var.b = null;
            gu4 gu4Var = bt4Var.M;
            gu4Var.H = false;
            gu4Var.I = false;
            gu4Var.O.g = false;
            gu4Var.u(4);
            this.a.h(bt4Var, false);
            return;
        }
        im4.g(bt4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + bt4Var);
        }
        bt4 bt4Var2 = bt4Var.h;
        su4 su4Var = null;
        wha whaVar = this.b;
        if (bt4Var2 != null) {
            su4 su4Var2 = (su4) ((HashMap) whaVar.c).get(bt4Var2.e);
            if (su4Var2 != null) {
                bt4Var.n = bt4Var.h.e;
                bt4Var.h = null;
                su4Var = su4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(bt4Var);
                bt4 bt4Var3 = bt4Var.h;
                sb.append(" declared target fragment ");
                sb.append(bt4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = bt4Var.n;
            if (str != null && (su4Var = (su4) ((HashMap) whaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(bt4Var);
                sb2.append(" declared target fragment ");
                irb.b(o40.l(sb2, bt4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (su4Var != null) {
            su4Var.j();
        }
        fu4 fu4Var = bt4Var.K;
        bt4Var.L = fu4Var.w;
        bt4Var.N = fu4Var.y;
        vt4 vt4Var = this.a;
        vt4Var.q(bt4Var, false);
        ArrayList arrayList = bt4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ys4) obj).a();
        }
        arrayList.clear();
        bt4Var.M.b(bt4Var.L, bt4Var.h(), bt4Var);
        bt4Var.a = 0;
        bt4Var.V = false;
        bt4Var.y(bt4Var.L.b);
        if (bt4Var.V) {
            Iterator it = bt4Var.K.p.iterator();
            while (it.hasNext()) {
                ((ju4) it.next()).a();
            }
            gu4 gu4Var = bt4Var.M;
            gu4Var.H = false;
            gu4Var.I = false;
            gu4Var.O.g = false;
            gu4Var.u(0);
            vt4Var.i(bt4Var, false);
            return;
        }
        im4.g(bt4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        of3 of3Var;
        bt4 bt4Var = this.c;
        if (bt4Var.K == null) {
            return bt4Var.a;
        }
        int i = this.e;
        int ordinal = bt4Var.d0.ordinal();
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
        if (bt4Var.E) {
            boolean z = bt4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, bt4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (bt4Var.G && bt4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!bt4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = bt4Var.W;
        if (viewGroup != null) {
            bt4Var.p().I().getClass();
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
                    cya cyaVar = (cya) it2.next();
                    throw null;
                }
            } else {
                cya cyaVar2 = (cya) it.next();
                throw null;
            }
        }
        if (bt4Var.x) {
            if (bt4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (bt4Var.X && bt4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (bt4Var.y) {
            i = Math.max(i, 3);
        }
        if (fu4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + bt4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + bt4Var);
        }
        Bundle bundle2 = bt4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!bt4Var.b0) {
            vt4 vt4Var = this.a;
            vt4Var.r(bt4Var, false);
            bt4Var.M.R();
            bt4Var.a = 1;
            bt4Var.V = false;
            bt4Var.e0.a(new Object());
            bt4Var.z(bundle);
            bt4Var.b0 = true;
            if (bt4Var.V) {
                bt4Var.e0.e(l96.ON_CREATE);
                vt4Var.k(bt4Var, false);
                return;
            }
            im4.g(bt4Var, " did not call through to super.onCreate()");
            return;
        }
        bt4Var.a = 1;
        bt4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        bt4 bt4Var = this.c;
        if (bt4Var.E) {
            return;
        }
        if (fu4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + bt4Var);
        }
        Bundle bundle2 = bt4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = bt4Var.D(bundle);
        ViewGroup viewGroup2 = bt4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = bt4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) bt4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!bt4Var.H && !bt4Var.G) {
                            try {
                                str = bt4Var.K().getResources().getResourceName(bt4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(bt4Var.P) + " (" + str + ") for fragment " + bt4Var);
                        }
                    } else if (!(viewGroup instanceof ft4)) {
                        tu4 tu4Var = uu4.a;
                        uu4.b(new ku4(bt4Var, "Attempting to add fragment " + bt4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        uu4.a(bt4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + bt4Var + " for a container view with no id");
                }
            }
        }
        bt4Var.W = viewGroup;
        bt4Var.J(D, viewGroup, bundle);
        bt4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        bt4 w;
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + bt4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (bt4Var.x && !bt4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        wha whaVar = this.b;
        if (z) {
            whaVar.c0(bt4Var.e, null);
        } else {
            iu4 iu4Var = (iu4) whaVar.e;
            if (iu4Var.b.containsKey(bt4Var.e) && iu4Var.e) {
                z2 = iu4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = bt4Var.n;
                if (str != null && (w = whaVar.w(str)) != null && w.T) {
                    bt4Var.h = w;
                }
                bt4Var.a = 0;
                return;
            }
        }
        dt4 dt4Var = bt4Var.L;
        if (dt4Var != null) {
            z3 = ((iu4) whaVar.e).f;
        } else {
            Context context = dt4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((iu4) whaVar.e).c(bt4Var, false);
        }
        bt4Var.M.l();
        bt4Var.e0.e(l96.ON_DESTROY);
        bt4Var.a = 0;
        bt4Var.V = false;
        bt4Var.b0 = false;
        bt4Var.A();
        if (bt4Var.V) {
            this.a.l(bt4Var, false);
            ArrayList z4 = whaVar.z();
            int size = z4.size();
            while (i < size) {
                Object obj = z4.get(i);
                i++;
                su4 su4Var = (su4) obj;
                if (su4Var != null) {
                    bt4 bt4Var2 = su4Var.c;
                    if (bt4Var.e.equals(bt4Var2.n)) {
                        bt4Var2.h = bt4Var;
                        bt4Var2.n = null;
                    }
                }
            }
            String str2 = bt4Var.n;
            if (str2 != null) {
                bt4Var.h = whaVar.w(str2);
            }
            whaVar.Q(this);
            return;
        }
        im4.g(bt4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + bt4Var);
        }
        bt4Var.M.u(1);
        bt4Var.a = 1;
        bt4Var.V = false;
        bt4Var.B();
        if (bt4Var.V) {
            xxa xxaVar = ((jh6) new hx8(bt4Var.f(), jh6.d).g(jh6.class)).b;
            int i = xxaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((ih6) xxaVar.b[i2]).j();
            }
            bt4Var.I = false;
            this.a.C(bt4Var, false);
            bt4Var.W = null;
            bt4Var.f0.i(null);
            bt4Var.F = false;
            return;
        }
        im4.g(bt4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + bt4Var);
        }
        bt4Var.a = -1;
        bt4Var.V = false;
        bt4Var.C();
        if (bt4Var.V) {
            gu4 gu4Var = bt4Var.M;
            if (!gu4Var.J) {
                gu4Var.l();
                bt4Var.M = new fu4();
            }
            this.a.m(bt4Var, false);
            bt4Var.a = -1;
            bt4Var.L = null;
            bt4Var.N = null;
            bt4Var.K = null;
            if (!bt4Var.x || bt4Var.v()) {
                iu4 iu4Var = (iu4) this.b.e;
                if (iu4Var.b.containsKey(bt4Var.e) && iu4Var.e) {
                    z = iu4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (fu4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + bt4Var);
            }
            bt4Var.s();
            return;
        }
        im4.g(bt4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        bt4 bt4Var = this.c;
        if (bt4Var.E && bt4Var.F && !bt4Var.I) {
            if (fu4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + bt4Var);
            }
            Bundle bundle2 = bt4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            bt4Var.J(bt4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        wha whaVar = this.b;
        boolean z = this.d;
        bt4 bt4Var = this.c;
        if (z) {
            if (fu4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + bt4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = bt4Var.a;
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
                                bt4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                bt4Var.a = 6;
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
                                bt4Var.a = 1;
                                continue;
                            case 2:
                                bt4Var.F = false;
                                bt4Var.a = 2;
                                continue;
                            case 3:
                                if (fu4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + bt4Var);
                                }
                                bt4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                bt4Var.a = 5;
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
                    if (!z2 && i == -1 && bt4Var.x && !bt4Var.v()) {
                        if (fu4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + bt4Var);
                        }
                        ((iu4) whaVar.e).c(bt4Var, true);
                        whaVar.Q(this);
                        if (fu4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + bt4Var);
                        }
                        bt4Var.s();
                    }
                    if (bt4Var.a0) {
                        fu4 fu4Var = bt4Var.K;
                        if (fu4Var != null && bt4Var.w && fu4.L(bt4Var)) {
                            fu4Var.G = true;
                        }
                        bt4Var.a0 = false;
                        bt4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + bt4Var);
        }
        bt4Var.M.u(5);
        bt4Var.e0.e(l96.ON_PAUSE);
        bt4Var.a = 6;
        bt4Var.V = false;
        bt4Var.E();
        if (bt4Var.V) {
            this.a.o(bt4Var, false);
        } else {
            im4.g(bt4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        bt4 bt4Var = this.c;
        Bundle bundle = bt4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (bt4Var.b.getBundle("savedInstanceState") == null) {
                bt4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                bt4Var.c = bt4Var.b.getSparseParcelableArray("viewState");
                bt4Var.d = bt4Var.b.getBundle("viewRegistryState");
                ru4 ru4Var = (ru4) bt4Var.b.getParcelable("state");
                if (ru4Var != null) {
                    bt4Var.n = ru4Var.y;
                    bt4Var.r = ru4Var.E;
                    bt4Var.Y = ru4Var.F;
                }
                if (!bt4Var.Y) {
                    bt4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + bt4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + bt4Var);
        }
        at4 at4Var = bt4Var.Z;
        if (at4Var == null) {
            view = null;
        } else {
            view = at4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        bt4Var.j().i = null;
        bt4Var.M.R();
        bt4Var.M.A(true);
        bt4Var.a = 7;
        bt4Var.V = false;
        bt4Var.F();
        if (bt4Var.V) {
            bt4Var.e0.e(l96.ON_RESUME);
            gu4 gu4Var = bt4Var.M;
            gu4Var.H = false;
            gu4Var.I = false;
            gu4Var.O.g = false;
            gu4Var.u(7);
            this.a.v(bt4Var, false);
            this.b.c0(bt4Var.e, null);
            bt4Var.b = null;
            bt4Var.c = null;
            bt4Var.d = null;
            return;
        }
        im4.g(bt4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + bt4Var);
        }
        bt4Var.M.R();
        bt4Var.M.A(true);
        bt4Var.a = 5;
        bt4Var.V = false;
        bt4Var.H();
        if (bt4Var.V) {
            bt4Var.e0.e(l96.ON_START);
            gu4 gu4Var = bt4Var.M;
            gu4Var.H = false;
            gu4Var.I = false;
            gu4Var.O.g = false;
            gu4Var.u(5);
            this.a.z(bt4Var, false);
            return;
        }
        im4.g(bt4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = fu4.K(3);
        bt4 bt4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + bt4Var);
        }
        gu4 gu4Var = bt4Var.M;
        gu4Var.I = true;
        gu4Var.O.g = true;
        gu4Var.u(4);
        bt4Var.e0.e(l96.ON_STOP);
        bt4Var.a = 4;
        bt4Var.V = false;
        bt4Var.I();
        if (bt4Var.V) {
            this.a.A(bt4Var, false);
        } else {
            im4.g(bt4Var, " did not call through to super.onStop()");
        }
    }

    public su4(vt4 vt4Var, wha whaVar, bt4 bt4Var) {
        this.a = vt4Var;
        this.b = whaVar;
        this.c = bt4Var;
    }

    public su4(vt4 vt4Var, wha whaVar, bt4 bt4Var, Bundle bundle) {
        this.a = vt4Var;
        this.b = whaVar;
        this.c = bt4Var;
        bt4Var.c = null;
        bt4Var.d = null;
        bt4Var.J = 0;
        bt4Var.F = false;
        bt4Var.w = false;
        bt4 bt4Var2 = bt4Var.h;
        bt4Var.n = bt4Var2 != null ? bt4Var2.e : null;
        bt4Var.h = null;
        bt4Var.b = bundle;
        bt4Var.f = bundle.getBundle("arguments");
    }
}
