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
public abstract class et4 implements ComponentCallbacks, View.OnCreateContextMenuListener, ma6, mvc, ml5, p4a {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public hu4 K;
    public gt4 L;
    public et4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public dt4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public da6 d0;
    public oa6 e0;
    public Bundle f;
    public final hr7 f0;
    public q4a g0;
    public et4 h;
    public oy h0;
    public final ArrayList i0;
    public final bt4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public iu4 M = new hu4();
    public final boolean U = true;
    public boolean Y = true;

    public et4() {
        new gx3(this, (byte) 8);
        this.d0 = da6.e;
        this.f0 = new hr7();
        this.i0 = new ArrayList();
        this.j0 = new bt4(this);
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
        gt4 gt4Var = this.L;
        if (gt4Var != null) {
            ht4 ht4Var = gt4Var.e;
            LayoutInflater cloneInContext = ht4Var.getLayoutInflater().cloneInContext(ht4Var);
            cloneInContext.setFactory2(this.M.f);
            return cloneInContext;
        }
        cub.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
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
        nm4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.M.X(bundle);
            iu4 iu4Var = this.M;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(1);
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
        hu4 hu4Var = this.K;
        if (hu4Var != null) {
            if (hu4Var == null) {
                P = false;
            } else {
                P = hu4Var.P();
            }
            if (P) {
                cub.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override
    public final kvc c() {
        Application application = null;
        if (this.K != null) {
            q4a q4aVar = this.g0;
            if (q4aVar == null) {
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
                if (application == null && hu4.K(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                q4a q4aVar2 = new q4a(application, this, this.f);
                this.g0 = q4aVar2;
                return q4aVar2;
            }
            return q4aVar;
        }
        cub.b("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final fr7 d() {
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
        if (application == null && hu4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        fr7 fr7Var = new fr7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) fr7Var.a;
        if (application != null) {
            linkedHashMap.put(jvc.I, application);
        }
        linkedHashMap.put(yvd.a, this);
        linkedHashMap.put(yvd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(yvd.c, bundle);
        }
        return fr7Var;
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
    public final lvc f() {
        if (this.K != null) {
            if (o() != 1) {
                HashMap hashMap = this.K.O.d;
                lvc lvcVar = (lvc) hashMap.get(this.e);
                if (lvcVar == null) {
                    lvc lvcVar2 = new lvc();
                    hashMap.put(this.e, lvcVar2);
                    return lvcVar2;
                }
                return lvcVar;
            }
            cub.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        cub.b("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final op g() {
        return (op) this.h0.d;
    }

    public r1f h() {
        return new mi3(this);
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
        et4 et4Var = this.h;
        if (et4Var == null) {
            hu4 hu4Var = this.K;
            if (hu4Var != null && (str2 = this.n) != null) {
                et4Var = hu4Var.c.u(str2);
            } else {
                et4Var = null;
            }
        }
        if (et4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(et4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        dt4 dt4Var = this.Z;
        if (dt4Var == null) {
            z = false;
        } else {
            z = dt4Var.a;
        }
        printWriter.println(z);
        dt4 dt4Var2 = this.Z;
        if (dt4Var2 == null) {
            i = 0;
        } else {
            i = dt4Var2.b;
        }
        if (i != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            dt4 dt4Var3 = this.Z;
            if (dt4Var3 == null) {
                i7 = 0;
            } else {
                i7 = dt4Var3.b;
            }
            printWriter.println(i7);
        }
        dt4 dt4Var4 = this.Z;
        if (dt4Var4 == null) {
            i2 = 0;
        } else {
            i2 = dt4Var4.c;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            dt4 dt4Var5 = this.Z;
            if (dt4Var5 == null) {
                i6 = 0;
            } else {
                i6 = dt4Var5.c;
            }
            printWriter.println(i6);
        }
        dt4 dt4Var6 = this.Z;
        if (dt4Var6 == null) {
            i3 = 0;
        } else {
            i3 = dt4Var6.d;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            dt4 dt4Var7 = this.Z;
            if (dt4Var7 == null) {
                i5 = 0;
            } else {
                i5 = dt4Var7.d;
            }
            printWriter.println(i5);
        }
        dt4 dt4Var8 = this.Z;
        if (dt4Var8 == null) {
            i4 = 0;
        } else {
            i4 = dt4Var8.e;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            dt4 dt4Var9 = this.Z;
            if (dt4Var9 != null) {
                i8 = dt4Var9.e;
            }
            printWriter.println(i8);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new fn4(this, f()).m(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final dt4 j() {
        dt4 dt4Var = this.Z;
        if (dt4Var == null) {
            ?? obj = new Object();
            Object obj2 = k0;
            obj.f = obj2;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = null;
            this.Z = obj;
            return obj;
        }
        return dt4Var;
    }

    public final ht4 k() {
        gt4 gt4Var = this.L;
        if (gt4Var == null) {
            return null;
        }
        return (ht4) gt4Var.a;
    }

    public final hu4 l() {
        if (this.L != null) {
            return this.M;
        }
        nm4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override
    public final oa6 m() {
        return this.e0;
    }

    public final Context n() {
        gt4 gt4Var = this.L;
        if (gt4Var == null) {
            return null;
        }
        return gt4Var.b;
    }

    public final int o() {
        da6 da6Var = this.d0;
        if (da6Var != da6.b && this.N != null) {
            return Math.min(da6Var.ordinal(), this.N.o());
        }
        return da6Var.ordinal();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ht4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            nm4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override
    public final void onLowMemory() {
        this.V = true;
    }

    public final hu4 p() {
        hu4 hu4Var = this.K;
        if (hu4Var != null) {
            return hu4Var;
        }
        nm4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new oa6(this);
        this.h0 = new oy(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        bt4 bt4Var = this.j0;
        if (!arrayList.contains(bt4Var)) {
            if (this.a >= 0) {
                bt4Var.a();
            } else {
                arrayList.add(bt4Var);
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
        this.M = new hu4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L != null) {
            hu4 p = p();
            if (p.C != null) {
                String str = this.e;
                ?? obj = new Object();
                obj.a = str;
                obj.b = i;
                p.F.addLast(obj);
                p.C.a(intent);
                return;
            }
            gt4 gt4Var = p.w;
            gt4Var.getClass();
            intent.getClass();
            if (i == -1) {
                gt4Var.b.startActivity(intent, null);
                return;
            } else {
                cub.b("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        nm4.g(this, " not attached to Activity", "Fragment ");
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
                et4 et4Var = this.N;
                if (et4Var == null) {
                    u = false;
                } else {
                    u = et4Var.u();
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
        if (hu4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        Activity activity;
        this.V = true;
        gt4 gt4Var = this.L;
        if (gt4Var == null) {
            activity = null;
        } else {
            activity = gt4Var.a;
        }
        if (activity != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        iu4 iu4Var = this.M;
        if (iu4Var.v >= 1) {
            return;
        }
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
