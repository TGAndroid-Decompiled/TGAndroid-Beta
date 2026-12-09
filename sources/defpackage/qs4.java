package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
public abstract class qs4 implements ComponentCallbacks, View.OnCreateContextMenuListener, b96, kqc, ck5, s1a {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public ut4 K;
    public ss4 L;
    public qs4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public ps4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public s86 d0;
    public d96 e0;
    public Bundle f;
    public final qp7 f0;
    public t1a g0;
    public qs4 h;
    public oy h0;
    public final ArrayList i0;
    public final ns4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public vt4 M = new ut4();
    public final boolean U = true;
    public boolean Y = true;

    public qs4() {
        new qw3(this, (byte) 8);
        this.d0 = s86.e;
        this.f0 = new qp7();
        this.i0 = new ArrayList();
        this.j0 = new ns4(this);
        r();
    }

    public void A() {
        this.V = true;
    }

    public void B() {
        this.V = true;
    }

    public void C() {
        this.V = true;
    }

    public LayoutInflater D(Bundle bundle) {
        ss4 ss4Var = this.L;
        if (ss4Var != null) {
            ts4 ts4Var = ss4Var.e;
            LayoutInflater cloneInContext = ts4Var.getLayoutInflater().cloneInContext(ts4Var);
            cloneInContext.setFactory2(this.M.f);
            return cloneInContext;
        }
        bqb.d("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        return null;
    }

    public void E() {
        this.V = true;
    }

    public void F() {
        this.V = true;
    }

    public abstract void H();

    public abstract void I();

    public void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.M.R();
        this.I = true;
        f();
    }

    public final Context K() {
        Context n = n();
        if (n != null) {
            return n;
        }
        ul4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.M.X(bundle);
            vt4 vt4Var = this.M;
            vt4Var.H = false;
            vt4Var.I = false;
            vt4Var.O.g = false;
            vt4Var.u(1);
        }
    }

    public final void M(int i, int i2, int i3, int i4) {
        if (this.Z == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        j().b = i;
        j().c = i2;
        j().d = i3;
        j().e = i4;
    }

    public final void N(Bundle bundle) {
        boolean P;
        ut4 ut4Var = this.K;
        if (ut4Var != null) {
            if (ut4Var == null) {
                P = false;
            } else {
                P = ut4Var.P();
            }
            if (P) {
                bqb.d("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override
    public final iqc c() {
        Application application = null;
        if (this.K != null) {
            t1a t1aVar = this.g0;
            if (t1aVar == null) {
                Context applicationContext = K().getApplicationContext();
                while (true) {
                    if (!(applicationContext instanceof ContextWrapper)) {
                        break;
                    } else if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    } else {
                        applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                    }
                }
                if (application == null && ut4.K(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                t1a t1aVar2 = new t1a(application, this, this.f);
                this.g0 = t1aVar2;
                return t1aVar2;
            }
            return t1aVar;
        }
        bqb.d("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final op7 d() {
        Application application;
        Context applicationContext = K().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        if (application == null && ut4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        op7 op7Var = new op7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) op7Var.a;
        if (application != null) {
            linkedHashMap.put(hqc.I, application);
        }
        linkedHashMap.put(rqd.a, this);
        linkedHashMap.put(rqd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(rqd.c, bundle);
        }
        return op7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return false;
        }
        return true;
    }

    @Override
    public final jqc f() {
        if (this.K != null) {
            if (o() != 1) {
                HashMap hashMap = this.K.O.d;
                jqc jqcVar = (jqc) hashMap.get(this.e);
                if (jqcVar == null) {
                    jqc jqcVar2 = new jqc();
                    hashMap.put(this.e, jqcVar2);
                    return jqcVar2;
                }
                return jqcVar;
            }
            bqb.d("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        bqb.d("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final np g() {
        return (np) this.h0.d;
    }

    public owe h() {
        return new ci3(this);
    }

    public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.O));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.P));
        printWriter.print(" mTag=");
        printWriter.println(this.Q);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.J);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.w);
        printWriter.print(" mRemoving=");
        printWriter.print(this.x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.E);
        printWriter.print(" mInLayout=");
        printWriter.println(this.F);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.R);
        printWriter.print(" mDetached=");
        printWriter.print(this.S);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.U);
        printWriter.print(" mHasMenu=");
        int i8 = 0;
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.T);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Y);
        if (this.K != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.K);
        }
        if (this.L != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.L);
        }
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.N);
        }
        if (this.f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        qs4 qs4Var = this.h;
        if (qs4Var == null) {
            ut4 ut4Var = this.K;
            if (ut4Var != null && (str2 = this.n) != null) {
                qs4Var = ut4Var.c.w(str2);
            } else {
                qs4Var = null;
            }
        }
        if (qs4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(qs4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        ps4 ps4Var = this.Z;
        if (ps4Var == null) {
            z = false;
        } else {
            z = ps4Var.a;
        }
        printWriter.println(z);
        ps4 ps4Var2 = this.Z;
        if (ps4Var2 == null) {
            i = 0;
        } else {
            i = ps4Var2.b;
        }
        if (i != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            ps4 ps4Var3 = this.Z;
            if (ps4Var3 == null) {
                i7 = 0;
            } else {
                i7 = ps4Var3.b;
            }
            printWriter.println(i7);
        }
        ps4 ps4Var4 = this.Z;
        if (ps4Var4 == null) {
            i2 = 0;
        } else {
            i2 = ps4Var4.c;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            ps4 ps4Var5 = this.Z;
            if (ps4Var5 == null) {
                i6 = 0;
            } else {
                i6 = ps4Var5.c;
            }
            printWriter.println(i6);
        }
        ps4 ps4Var6 = this.Z;
        if (ps4Var6 == null) {
            i3 = 0;
        } else {
            i3 = ps4Var6.d;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            ps4 ps4Var7 = this.Z;
            if (ps4Var7 == null) {
                i5 = 0;
            } else {
                i5 = ps4Var7.d;
            }
            printWriter.println(i5);
        }
        ps4 ps4Var8 = this.Z;
        if (ps4Var8 == null) {
            i4 = 0;
        } else {
            i4 = ps4Var8.e;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            ps4 ps4Var9 = this.Z;
            if (ps4Var9 != null) {
                i8 = ps4Var9.e;
            }
            printWriter.println(i8);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new dq4(this, f()).f(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final ps4 j() {
        ps4 ps4Var = this.Z;
        if (ps4Var == null) {
            ?? obj = new Object();
            Object obj2 = k0;
            obj.f = obj2;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = null;
            this.Z = obj;
            return obj;
        }
        return ps4Var;
    }

    public final ts4 k() {
        ss4 ss4Var = this.L;
        if (ss4Var == null) {
            return null;
        }
        return (ts4) ss4Var.a;
    }

    public final ut4 l() {
        if (this.L != null) {
            return this.M;
        }
        ul4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override
    public final d96 m() {
        return this.e0;
    }

    public final Context n() {
        ss4 ss4Var = this.L;
        if (ss4Var == null) {
            return null;
        }
        return ss4Var.b;
    }

    public final int o() {
        s86 s86Var = this.d0;
        if (s86Var != s86.b && this.N != null) {
            return Math.min(s86Var.ordinal(), this.N.o());
        }
        return s86Var.ordinal();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ts4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            ul4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override
    public final void onLowMemory() {
        this.V = true;
    }

    public final ut4 p() {
        ut4 ut4Var = this.K;
        if (ut4Var != null) {
            return ut4Var;
        }
        ul4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new d96(this);
        this.h0 = new oy(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        ns4 ns4Var = this.j0;
        if (!arrayList.contains(ns4Var)) {
            if (this.a >= 0) {
                ns4Var.a();
            } else {
                arrayList.add(ns4Var);
            }
        }
    }

    public final void s() {
        r();
        this.c0 = this.e;
        this.e = UUID.randomUUID().toString();
        this.w = false;
        this.x = false;
        this.E = false;
        this.F = false;
        this.H = false;
        this.J = 0;
        this.K = null;
        this.M = new ut4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L != null) {
            ut4 p = p();
            if (p.C != null) {
                String str = this.e;
                ?? obj = new Object();
                obj.a = str;
                obj.b = i;
                p.F.addLast(obj);
                p.C.a(intent);
                return;
            }
            ss4 ss4Var = p.w;
            ss4Var.getClass();
            intent.getClass();
            if (i == -1) {
                ss4Var.b.startActivity(intent, null);
                return;
            } else {
                bqb.d("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        ul4.g(this, " not attached to Activity", "Fragment ");
    }

    public final boolean t() {
        if (this.L != null && this.w) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.O != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.O));
        }
        if (this.Q != null) {
            sb.append(" tag=");
            sb.append(this.Q);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        boolean u;
        if (!this.R) {
            if (this.K != null) {
                qs4 qs4Var = this.N;
                if (qs4Var == null) {
                    u = false;
                } else {
                    u = qs4Var.u();
                }
                if (u) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean v() {
        if (this.J > 0) {
            return true;
        }
        return false;
    }

    public void w() {
        this.V = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (ut4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        Activity activity;
        this.V = true;
        ss4 ss4Var = this.L;
        if (ss4Var == null) {
            activity = null;
        } else {
            activity = ss4Var.a;
        }
        if (activity != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        vt4 vt4Var = this.M;
        if (vt4Var.v >= 1) {
            return;
        }
        vt4Var.H = false;
        vt4Var.I = false;
        vt4Var.O.g = false;
        vt4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
