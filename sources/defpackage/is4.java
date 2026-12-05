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
public abstract class is4 implements ComponentCallbacks, View.OnCreateContextMenuListener, p76, jpc, si5, m0a {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public lt4 K;
    public ks4 L;
    public is4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public hs4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public g76 d0;
    public r76 e0;
    public Bundle f;
    public final do7 f0;
    public n0a g0;
    public is4 h;
    public ey h0;
    public final ArrayList i0;
    public final fs4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public mt4 M = new lt4();
    public final boolean U = true;
    public boolean Y = true;

    public is4() {
        new hw3(this, (byte) 8);
        this.d0 = g76.e;
        this.f0 = new do7();
        this.i0 = new ArrayList();
        this.j0 = new fs4(this);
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
        ks4 ks4Var = this.L;
        if (ks4Var != null) {
            ls4 ls4Var = ks4Var.e;
            LayoutInflater cloneInContext = ls4Var.getLayoutInflater().cloneInContext(ls4Var);
            cloneInContext.setFactory2(this.M.f);
            return cloneInContext;
        }
        xob.c("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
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
        ol4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.M.X(bundle);
            mt4 mt4Var = this.M;
            mt4Var.H = false;
            mt4Var.I = false;
            mt4Var.O.g = false;
            mt4Var.u(1);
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
        lt4 lt4Var = this.K;
        if (lt4Var != null) {
            if (lt4Var == null) {
                P = false;
            } else {
                P = lt4Var.P();
            }
            if (P) {
                xob.c("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override
    public final hpc c() {
        Application application = null;
        if (this.K != null) {
            n0a n0aVar = this.g0;
            if (n0aVar == null) {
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
                if (application == null && lt4.K(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                n0a n0aVar2 = new n0a(application, this, this.f);
                this.g0 = n0aVar2;
                return n0aVar2;
            }
            return n0aVar;
        }
        xob.c("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final bo7 d() {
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
        if (application == null && lt4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        bo7 bo7Var = new bo7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) bo7Var.a;
        if (application != null) {
            linkedHashMap.put(gpc.I, application);
        }
        linkedHashMap.put(upd.a, this);
        linkedHashMap.put(upd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(upd.c, bundle);
        }
        return bo7Var;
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
    public final ipc f() {
        if (this.K != null) {
            if (o() != 1) {
                HashMap hashMap = this.K.O.d;
                ipc ipcVar = (ipc) hashMap.get(this.e);
                if (ipcVar == null) {
                    ipc ipcVar2 = new ipc();
                    hashMap.put(this.e, ipcVar2);
                    return ipcVar2;
                }
                return ipcVar;
            }
            xob.c("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        xob.c("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final bp g() {
        return (bp) this.h0.d;
    }

    public qve h() {
        return new qh3(this);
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
        is4 is4Var = this.h;
        if (is4Var == null) {
            lt4 lt4Var = this.K;
            if (lt4Var != null && (str2 = this.n) != null) {
                is4Var = lt4Var.c.o(str2);
            } else {
                is4Var = null;
            }
        }
        if (is4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(is4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        hs4 hs4Var = this.Z;
        if (hs4Var == null) {
            z = false;
        } else {
            z = hs4Var.a;
        }
        printWriter.println(z);
        hs4 hs4Var2 = this.Z;
        if (hs4Var2 == null) {
            i = 0;
        } else {
            i = hs4Var2.b;
        }
        if (i != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            hs4 hs4Var3 = this.Z;
            if (hs4Var3 == null) {
                i7 = 0;
            } else {
                i7 = hs4Var3.b;
            }
            printWriter.println(i7);
        }
        hs4 hs4Var4 = this.Z;
        if (hs4Var4 == null) {
            i2 = 0;
        } else {
            i2 = hs4Var4.c;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            hs4 hs4Var5 = this.Z;
            if (hs4Var5 == null) {
                i6 = 0;
            } else {
                i6 = hs4Var5.c;
            }
            printWriter.println(i6);
        }
        hs4 hs4Var6 = this.Z;
        if (hs4Var6 == null) {
            i3 = 0;
        } else {
            i3 = hs4Var6.d;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            hs4 hs4Var7 = this.Z;
            if (hs4Var7 == null) {
                i5 = 0;
            } else {
                i5 = hs4Var7.d;
            }
            printWriter.println(i5);
        }
        hs4 hs4Var8 = this.Z;
        if (hs4Var8 == null) {
            i4 = 0;
        } else {
            i4 = hs4Var8.e;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            hs4 hs4Var9 = this.Z;
            if (hs4Var9 != null) {
                i8 = hs4Var9.e;
            }
            printWriter.println(i8);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new nm4(this, f()).j(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final hs4 j() {
        hs4 hs4Var = this.Z;
        if (hs4Var == null) {
            ?? obj = new Object();
            Object obj2 = k0;
            obj.f = obj2;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = null;
            this.Z = obj;
            return obj;
        }
        return hs4Var;
    }

    public final ls4 k() {
        ks4 ks4Var = this.L;
        if (ks4Var == null) {
            return null;
        }
        return (ls4) ks4Var.a;
    }

    public final lt4 l() {
        if (this.L != null) {
            return this.M;
        }
        ol4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override
    public final r76 m() {
        return this.e0;
    }

    public final Context n() {
        ks4 ks4Var = this.L;
        if (ks4Var == null) {
            return null;
        }
        return ks4Var.b;
    }

    public final int o() {
        g76 g76Var = this.d0;
        if (g76Var != g76.b && this.N != null) {
            return Math.min(g76Var.ordinal(), this.N.o());
        }
        return g76Var.ordinal();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ls4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            ol4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override
    public final void onLowMemory() {
        this.V = true;
    }

    public final lt4 p() {
        lt4 lt4Var = this.K;
        if (lt4Var != null) {
            return lt4Var;
        }
        ol4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new r76(this);
        this.h0 = new ey(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        fs4 fs4Var = this.j0;
        if (!arrayList.contains(fs4Var)) {
            if (this.a >= 0) {
                fs4Var.a();
            } else {
                arrayList.add(fs4Var);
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
        this.M = new lt4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L != null) {
            lt4 p = p();
            if (p.C != null) {
                String str = this.e;
                ?? obj = new Object();
                obj.a = str;
                obj.b = i;
                p.F.addLast(obj);
                p.C.a(intent);
                return;
            }
            ks4 ks4Var = p.w;
            ks4Var.getClass();
            intent.getClass();
            if (i == -1) {
                ks4Var.b.startActivity(intent, null);
                return;
            } else {
                xob.c("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        ol4.g(this, " not attached to Activity", "Fragment ");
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
                is4 is4Var = this.N;
                if (is4Var == null) {
                    u = false;
                } else {
                    u = is4Var.u();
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
        if (lt4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        Activity activity;
        this.V = true;
        ks4 ks4Var = this.L;
        if (ks4Var == null) {
            activity = null;
        } else {
            activity = ks4Var.a;
        }
        if (activity != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        mt4 mt4Var = this.M;
        if (mt4Var.v >= 1) {
            return;
        }
        mt4Var.H = false;
        mt4Var.I = false;
        mt4Var.O.g = false;
        mt4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
