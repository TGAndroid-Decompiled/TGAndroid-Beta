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
public final class vs4 {
    public final zo4 a;
    public final oda b;
    public final fr4 c;
    public boolean d = false;
    public int e = -1;

    public vs4(zo4 zo4Var, oda odaVar, ClassLoader classLoader, cs4 cs4Var, Bundle bundle) {
        this.a = zo4Var;
        this.b = odaVar;
        us4 us4Var = (us4) bundle.getParcelable("state");
        fr4 a = cs4Var.a(us4Var.a);
        a.e = us4Var.b;
        a.E = us4Var.c;
        a.G = us4Var.d;
        a.H = true;
        a.O = us4Var.e;
        a.P = us4Var.f;
        a.Q = us4Var.h;
        a.T = us4Var.n;
        a.x = us4Var.r;
        a.S = us4Var.s;
        a.R = us4Var.w;
        a.d0 = b66.values()[us4Var.x];
        a.n = us4Var.y;
        a.r = us4Var.E;
        a.Y = us4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (is4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fr4Var);
        }
        Bundle bundle = fr4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        fr4Var.M.R();
        fr4Var.a = 3;
        fr4Var.V = false;
        fr4Var.w();
        if (fr4Var.V) {
            if (is4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + fr4Var);
            }
            fr4Var.b = null;
            js4 js4Var = fr4Var.M;
            js4Var.H = false;
            js4Var.I = false;
            js4Var.O.g = false;
            js4Var.u(4);
            this.a.b(fr4Var, false);
            return;
        }
        kk4.f(fr4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fr4Var);
        }
        fr4 fr4Var2 = fr4Var.h;
        vs4 vs4Var = null;
        oda odaVar = this.b;
        if (fr4Var2 != null) {
            vs4 vs4Var2 = (vs4) ((HashMap) odaVar.b).get(fr4Var2.e);
            if (vs4Var2 != null) {
                fr4Var.n = fr4Var.h.e;
                fr4Var.h = null;
                vs4Var = vs4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fr4Var);
                fr4 fr4Var3 = fr4Var.h;
                sb.append(" declared target fragment ");
                sb.append(fr4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = fr4Var.n;
            if (str != null && (vs4Var = (vs4) ((HashMap) odaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fr4Var);
                sb2.append(" declared target fragment ");
                nmb.g(m00.k(sb2, fr4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (vs4Var != null) {
            vs4Var.j();
        }
        is4 is4Var = fr4Var.K;
        fr4Var.L = is4Var.w;
        fr4Var.N = is4Var.y;
        zo4 zo4Var = this.a;
        zo4Var.K(fr4Var, false);
        ArrayList arrayList = fr4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cr4) obj).a();
        }
        arrayList.clear();
        fr4Var.M.b(fr4Var.L, fr4Var.h(), fr4Var);
        fr4Var.a = 0;
        fr4Var.V = false;
        fr4Var.y(fr4Var.L.b);
        if (fr4Var.V) {
            Iterator it = fr4Var.K.p.iterator();
            while (it.hasNext()) {
                ((ms4) it.next()).a();
            }
            js4 js4Var = fr4Var.M;
            js4Var.H = false;
            js4Var.I = false;
            js4Var.O.g = false;
            js4Var.u(0);
            zo4Var.x(fr4Var, false);
            return;
        }
        kk4.f(fr4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        zd3 zd3Var;
        fr4 fr4Var = this.c;
        if (fr4Var.K == null) {
            return fr4Var.a;
        }
        int i = this.e;
        int ordinal = fr4Var.d0.ordinal();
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
        if (fr4Var.E) {
            boolean z = fr4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, fr4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (fr4Var.G && fr4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!fr4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = fr4Var.W;
        if (viewGroup != null) {
            fr4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof zd3) {
                zd3Var = (zd3) tag;
            } else {
                zd3Var = new zd3(viewGroup);
                viewGroup.setTag(2131296663, zd3Var);
            }
            Iterator it = zd3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = zd3Var.c.iterator();
                if (it2.hasNext()) {
                    lta ltaVar = (lta) it2.next();
                    throw null;
                }
            } else {
                lta ltaVar2 = (lta) it.next();
                throw null;
            }
        }
        if (fr4Var.x) {
            if (fr4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (fr4Var.X && fr4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (fr4Var.y) {
            i = Math.max(i, 3);
        }
        if (is4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + fr4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + fr4Var);
        }
        Bundle bundle2 = fr4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!fr4Var.b0) {
            zo4 zo4Var = this.a;
            zo4Var.L(fr4Var, false);
            fr4Var.M.R();
            fr4Var.a = 1;
            fr4Var.V = false;
            fr4Var.e0.a(new Object());
            fr4Var.z(bundle);
            fr4Var.b0 = true;
            if (fr4Var.V) {
                fr4Var.e0.e(a66.ON_CREATE);
                zo4Var.B(fr4Var, false);
                return;
            }
            kk4.f(fr4Var, " did not call through to super.onCreate()");
            return;
        }
        fr4Var.a = 1;
        fr4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        fr4 fr4Var = this.c;
        if (fr4Var.E) {
            return;
        }
        if (is4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fr4Var);
        }
        Bundle bundle2 = fr4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = fr4Var.D(bundle);
        ViewGroup viewGroup2 = fr4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = fr4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) fr4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!fr4Var.H && !fr4Var.G) {
                            try {
                                str = fr4Var.K().getResources().getResourceName(fr4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fr4Var.P) + " (" + str + ") for fragment " + fr4Var);
                        }
                    } else if (!(viewGroup instanceof jr4)) {
                        ws4 ws4Var = xs4.a;
                        xs4.b(new ns4(fr4Var, "Attempting to add fragment " + fr4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        xs4.a(fr4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + fr4Var + " for a container view with no id");
                }
            }
        }
        fr4Var.W = viewGroup;
        fr4Var.J(D, viewGroup, bundle);
        fr4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        fr4 l;
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + fr4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (fr4Var.x && !fr4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        oda odaVar = this.b;
        if (z) {
            odaVar.H(fr4Var.e, null);
        } else {
            ls4 ls4Var = (ls4) odaVar.d;
            if (ls4Var.b.containsKey(fr4Var.e) && ls4Var.e) {
                z2 = ls4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = fr4Var.n;
                if (str != null && (l = odaVar.l(str)) != null && l.T) {
                    fr4Var.h = l;
                }
                fr4Var.a = 0;
                return;
            }
        }
        hr4 hr4Var = fr4Var.L;
        if (hr4Var != null) {
            z3 = ((ls4) odaVar.d).f;
        } else {
            Context context = hr4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((ls4) odaVar.d).c(fr4Var, false);
        }
        fr4Var.M.l();
        fr4Var.e0.e(a66.ON_DESTROY);
        fr4Var.a = 0;
        fr4Var.V = false;
        fr4Var.b0 = false;
        fr4Var.A();
        if (fr4Var.V) {
            this.a.E(fr4Var, false);
            ArrayList p = odaVar.p();
            int size = p.size();
            while (i < size) {
                Object obj = p.get(i);
                i++;
                vs4 vs4Var = (vs4) obj;
                if (vs4Var != null) {
                    fr4 fr4Var2 = vs4Var.c;
                    if (fr4Var.e.equals(fr4Var2.n)) {
                        fr4Var2.h = fr4Var;
                        fr4Var2.n = null;
                    }
                }
            }
            String str2 = fr4Var.n;
            if (str2 != null) {
                fr4Var.h = odaVar.l(str2);
            }
            odaVar.x(this);
            return;
        }
        kk4.f(fr4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fr4Var);
        }
        fr4Var.M.u(1);
        fr4Var.a = 1;
        fr4Var.V = false;
        fr4Var.B();
        if (fr4Var.V) {
            gta gtaVar = ((yd6) new tm8(fr4Var.f(), yd6.d).r(yd6.class)).b;
            int i = gtaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((xd6) gtaVar.b[i2]).j();
            }
            fr4Var.I = false;
            this.a.R(fr4Var, false);
            fr4Var.W = null;
            fr4Var.f0.i(null);
            fr4Var.F = false;
            return;
        }
        kk4.f(fr4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fr4Var);
        }
        fr4Var.a = -1;
        fr4Var.V = false;
        fr4Var.C();
        if (fr4Var.V) {
            js4 js4Var = fr4Var.M;
            if (!js4Var.J) {
                js4Var.l();
                fr4Var.M = new is4();
            }
            this.a.G(fr4Var, false);
            fr4Var.a = -1;
            fr4Var.L = null;
            fr4Var.N = null;
            fr4Var.K = null;
            if (!fr4Var.x || fr4Var.v()) {
                ls4 ls4Var = (ls4) this.b.d;
                if (ls4Var.b.containsKey(fr4Var.e) && ls4Var.e) {
                    z = ls4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (is4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + fr4Var);
            }
            fr4Var.s();
            return;
        }
        kk4.f(fr4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        fr4 fr4Var = this.c;
        if (fr4Var.E && fr4Var.F && !fr4Var.I) {
            if (is4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fr4Var);
            }
            Bundle bundle2 = fr4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            fr4Var.J(fr4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        oda odaVar = this.b;
        boolean z = this.d;
        fr4 fr4Var = this.c;
        if (z) {
            if (is4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fr4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = fr4Var.a;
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
                                fr4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                fr4Var.a = 6;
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
                                fr4Var.a = 1;
                                continue;
                            case 2:
                                fr4Var.F = false;
                                fr4Var.a = 2;
                                continue;
                            case 3:
                                if (is4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fr4Var);
                                }
                                fr4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                fr4Var.a = 5;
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
                    if (!z2 && i == -1 && fr4Var.x && !fr4Var.v()) {
                        if (is4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fr4Var);
                        }
                        ((ls4) odaVar.d).c(fr4Var, true);
                        odaVar.x(this);
                        if (is4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fr4Var);
                        }
                        fr4Var.s();
                    }
                    if (fr4Var.a0) {
                        is4 is4Var = fr4Var.K;
                        if (is4Var != null && fr4Var.w && is4.L(fr4Var)) {
                            is4Var.G = true;
                        }
                        fr4Var.a0 = false;
                        fr4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + fr4Var);
        }
        fr4Var.M.u(5);
        fr4Var.e0.e(a66.ON_PAUSE);
        fr4Var.a = 6;
        fr4Var.V = false;
        fr4Var.E();
        if (fr4Var.V) {
            this.a.J(fr4Var, false);
        } else {
            kk4.f(fr4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        fr4 fr4Var = this.c;
        Bundle bundle = fr4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (fr4Var.b.getBundle("savedInstanceState") == null) {
                fr4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                fr4Var.c = fr4Var.b.getSparseParcelableArray("viewState");
                fr4Var.d = fr4Var.b.getBundle("viewRegistryState");
                us4 us4Var = (us4) fr4Var.b.getParcelable("state");
                if (us4Var != null) {
                    fr4Var.n = us4Var.y;
                    fr4Var.r = us4Var.E;
                    fr4Var.Y = us4Var.F;
                }
                if (!fr4Var.Y) {
                    fr4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + fr4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + fr4Var);
        }
        er4 er4Var = fr4Var.Z;
        if (er4Var == null) {
            view = null;
        } else {
            view = er4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        fr4Var.j().i = null;
        fr4Var.M.R();
        fr4Var.M.A(true);
        fr4Var.a = 7;
        fr4Var.V = false;
        fr4Var.F();
        if (fr4Var.V) {
            fr4Var.e0.e(a66.ON_RESUME);
            js4 js4Var = fr4Var.M;
            js4Var.H = false;
            js4Var.I = false;
            js4Var.O.g = false;
            js4Var.u(7);
            this.a.M(fr4Var, false);
            this.b.H(fr4Var.e, null);
            fr4Var.b = null;
            fr4Var.c = null;
            fr4Var.d = null;
            return;
        }
        kk4.f(fr4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + fr4Var);
        }
        fr4Var.M.R();
        fr4Var.M.A(true);
        fr4Var.a = 5;
        fr4Var.V = false;
        fr4Var.H();
        if (fr4Var.V) {
            fr4Var.e0.e(a66.ON_START);
            js4 js4Var = fr4Var.M;
            js4Var.H = false;
            js4Var.I = false;
            js4Var.O.g = false;
            js4Var.u(5);
            this.a.O(fr4Var, false);
            return;
        }
        kk4.f(fr4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = is4.K(3);
        fr4 fr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + fr4Var);
        }
        js4 js4Var = fr4Var.M;
        js4Var.I = true;
        js4Var.O.g = true;
        js4Var.u(4);
        fr4Var.e0.e(a66.ON_STOP);
        fr4Var.a = 4;
        fr4Var.V = false;
        fr4Var.I();
        if (fr4Var.V) {
            this.a.Q(fr4Var, false);
        } else {
            kk4.f(fr4Var, " did not call through to super.onStop()");
        }
    }

    public vs4(zo4 zo4Var, oda odaVar, fr4 fr4Var) {
        this.a = zo4Var;
        this.b = odaVar;
        this.c = fr4Var;
    }

    public vs4(zo4 zo4Var, oda odaVar, fr4 fr4Var, Bundle bundle) {
        this.a = zo4Var;
        this.b = odaVar;
        this.c = fr4Var;
        fr4Var.c = null;
        fr4Var.d = null;
        fr4Var.J = 0;
        fr4Var.F = false;
        fr4Var.w = false;
        fr4 fr4Var2 = fr4Var.h;
        fr4Var.n = fr4Var2 != null ? fr4Var2.e : null;
        fr4Var.h = null;
        fr4Var.b = bundle;
        fr4Var.f = bundle.getBundle("arguments");
    }
}
