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
public abstract class fr4 implements ComponentCallbacks, View.OnCreateContextMenuListener, k66, smc, oh5, ly9 {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public is4 K;
    public hr4 L;
    public fr4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public er4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public b66 d0;
    public m66 e0;
    public Bundle f;
    public final bn7 f0;
    public my9 g0;
    public fr4 h;
    public px h0;
    public final ArrayList i0;
    public final cr4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public js4 M = new is4();
    public final boolean U = true;
    public boolean Y = true;

    public fr4() {
        new lv3(this, (byte) 8);
        this.d0 = b66.e;
        this.f0 = new bn7();
        this.i0 = new ArrayList();
        this.j0 = new cr4(this);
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
        hr4 hr4Var = this.L;
        if (hr4Var != null) {
            ir4 ir4Var = hr4Var.e;
            LayoutInflater cloneInContext = ir4Var.getLayoutInflater().cloneInContext(ir4Var);
            cloneInContext.setFactory2(this.M.f);
            return cloneInContext;
        }
        nmb.g("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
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
        kk4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.M.X(bundle);
            js4 js4Var = this.M;
            js4Var.H = false;
            js4Var.I = false;
            js4Var.O.g = false;
            js4Var.u(1);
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
        is4 is4Var = this.K;
        if (is4Var != null) {
            if (is4Var == null) {
                P = false;
            } else {
                P = is4Var.P();
            }
            if (P) {
                nmb.g("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override
    public final qmc c() {
        Application application = null;
        if (this.K != null) {
            my9 my9Var = this.g0;
            if (my9Var == null) {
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
                if (application == null && is4.K(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                my9 my9Var2 = new my9(application, this, this.f);
                this.g0 = my9Var2;
                return my9Var2;
            }
            return my9Var;
        }
        nmb.g("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final zm7 d() {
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
        if (application == null && is4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        zm7 zm7Var = new zm7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) zm7Var.a;
        if (application != null) {
            linkedHashMap.put(pmc.I, application);
        }
        linkedHashMap.put(bnd.a, this);
        linkedHashMap.put(bnd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(bnd.c, bundle);
        }
        return zm7Var;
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
    public final rmc f() {
        if (this.K != null) {
            if (o() != 1) {
                HashMap hashMap = this.K.O.d;
                rmc rmcVar = (rmc) hashMap.get(this.e);
                if (rmcVar == null) {
                    rmc rmcVar2 = new rmc();
                    hashMap.put(this.e, rmcVar2);
                    return rmcVar2;
                }
                return rmcVar;
            }
            nmb.g("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        nmb.g("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final no g() {
        return (no) this.h0.d;
    }

    public yse h() {
        return new xg3(this);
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
        fr4 fr4Var = this.h;
        if (fr4Var == null) {
            is4 is4Var = this.K;
            if (is4Var != null && (str2 = this.n) != null) {
                fr4Var = is4Var.c.l(str2);
            } else {
                fr4Var = null;
            }
        }
        if (fr4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fr4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        er4 er4Var = this.Z;
        if (er4Var == null) {
            z = false;
        } else {
            z = er4Var.a;
        }
        printWriter.println(z);
        er4 er4Var2 = this.Z;
        if (er4Var2 == null) {
            i = 0;
        } else {
            i = er4Var2.b;
        }
        if (i != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            er4 er4Var3 = this.Z;
            if (er4Var3 == null) {
                i7 = 0;
            } else {
                i7 = er4Var3.b;
            }
            printWriter.println(i7);
        }
        er4 er4Var4 = this.Z;
        if (er4Var4 == null) {
            i2 = 0;
        } else {
            i2 = er4Var4.c;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            er4 er4Var5 = this.Z;
            if (er4Var5 == null) {
                i6 = 0;
            } else {
                i6 = er4Var5.c;
            }
            printWriter.println(i6);
        }
        er4 er4Var6 = this.Z;
        if (er4Var6 == null) {
            i3 = 0;
        } else {
            i3 = er4Var6.d;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            er4 er4Var7 = this.Z;
            if (er4Var7 == null) {
                i5 = 0;
            } else {
                i5 = er4Var7.d;
            }
            printWriter.println(i5);
        }
        er4 er4Var8 = this.Z;
        if (er4Var8 == null) {
            i4 = 0;
        } else {
            i4 = er4Var8.e;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            er4 er4Var9 = this.Z;
            if (er4Var9 != null) {
                i8 = er4Var9.e;
            }
            printWriter.println(i8);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new jl4(this, f()).h(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final er4 j() {
        er4 er4Var = this.Z;
        if (er4Var == null) {
            ?? obj = new Object();
            Object obj2 = k0;
            obj.f = obj2;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = null;
            this.Z = obj;
            return obj;
        }
        return er4Var;
    }

    public final ir4 k() {
        hr4 hr4Var = this.L;
        if (hr4Var == null) {
            return null;
        }
        return (ir4) hr4Var.a;
    }

    public final is4 l() {
        if (this.L != null) {
            return this.M;
        }
        kk4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override
    public final m66 m() {
        return this.e0;
    }

    public final Context n() {
        hr4 hr4Var = this.L;
        if (hr4Var == null) {
            return null;
        }
        return hr4Var.b;
    }

    public final int o() {
        b66 b66Var = this.d0;
        if (b66Var != b66.b && this.N != null) {
            return Math.min(b66Var.ordinal(), this.N.o());
        }
        return b66Var.ordinal();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ir4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            kk4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override
    public final void onLowMemory() {
        this.V = true;
    }

    public final is4 p() {
        is4 is4Var = this.K;
        if (is4Var != null) {
            return is4Var;
        }
        kk4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new m66(this);
        this.h0 = new px(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        cr4 cr4Var = this.j0;
        if (!arrayList.contains(cr4Var)) {
            if (this.a >= 0) {
                cr4Var.a();
            } else {
                arrayList.add(cr4Var);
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
        this.M = new is4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L != null) {
            is4 p = p();
            if (p.C != null) {
                String str = this.e;
                ?? obj = new Object();
                obj.a = str;
                obj.b = i;
                p.F.addLast(obj);
                p.C.a(intent);
                return;
            }
            hr4 hr4Var = p.w;
            hr4Var.getClass();
            intent.getClass();
            if (i == -1) {
                hr4Var.b.startActivity(intent, null);
                return;
            } else {
                nmb.g("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        kk4.g(this, " not attached to Activity", "Fragment ");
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
                fr4 fr4Var = this.N;
                if (fr4Var == null) {
                    u = false;
                } else {
                    u = fr4Var.u();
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
        if (is4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        Activity activity;
        this.V = true;
        hr4 hr4Var = this.L;
        if (hr4Var == null) {
            activity = null;
        } else {
            activity = hr4Var.a;
        }
        if (activity != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        js4 js4Var = this.M;
        if (js4Var.v >= 1) {
            return;
        }
        js4Var.H = false;
        js4Var.I = false;
        js4Var.O.g = false;
        js4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
