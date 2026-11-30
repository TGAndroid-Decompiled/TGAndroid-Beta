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
public abstract class eq4 implements ComponentCallbacks, View.OnCreateContextMenuListener, k46, jkc, nf5, ew9 {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public hr4 K;
    public gq4 L;
    public eq4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public dq4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public b46 d0;
    public m46 e0;
    public Bundle f;
    public final al7 f0;
    public fw9 g0;
    public eq4 h;
    public qx h0;
    public final ArrayList i0;
    public final bq4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public ir4 M = new hr4();
    public final boolean U = true;
    public boolean Y = true;

    public eq4() {
        new i04(this, (byte) 6);
        this.d0 = b46.e;
        this.f0 = new al7();
        this.i0 = new ArrayList();
        this.j0 = new bq4(this);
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
        gq4 gq4Var = this.L;
        if (gq4Var != null) {
            hq4 hq4Var = gq4Var.e;
            LayoutInflater cloneInContext = hq4Var.getLayoutInflater().cloneInContext(hq4Var);
            cloneInContext.setFactory2(this.M.f);
            return cloneInContext;
        }
        wtb.i("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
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
        uj4.i(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.M.X(bundle);
            ir4 ir4Var = this.M;
            ir4Var.H = false;
            ir4Var.I = false;
            ir4Var.O.g = false;
            ir4Var.u(1);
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
        hr4 hr4Var = this.K;
        if (hr4Var != null) {
            if (hr4Var == null) {
                P = false;
            } else {
                P = hr4Var.P();
            }
            if (P) {
                wtb.i("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override
    public final hkc c() {
        Application application = null;
        if (this.K != null) {
            fw9 fw9Var = this.g0;
            if (fw9Var == null) {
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
                if (application == null && hr4.K(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                fw9 fw9Var2 = new fw9(application, this, this.f);
                this.g0 = fw9Var2;
                return fw9Var2;
            }
            return fw9Var;
        }
        wtb.i("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final yk7 d() {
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
        if (application == null && hr4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        yk7 yk7Var = new yk7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) yk7Var.a;
        if (application != null) {
            linkedHashMap.put(gkc.I, application);
        }
        linkedHashMap.put(ckd.a, this);
        linkedHashMap.put(ckd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(ckd.c, bundle);
        }
        return yk7Var;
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
    public final ikc f() {
        if (this.K != null) {
            if (o() != 1) {
                HashMap hashMap = this.K.O.d;
                ikc ikcVar = (ikc) hashMap.get(this.e);
                if (ikcVar == null) {
                    ikc ikcVar2 = new ikc();
                    hashMap.put(this.e, ikcVar2);
                    return ikcVar2;
                }
                return ikcVar;
            }
            wtb.i("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        wtb.i("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final oo g() {
        return (oo) this.h0.d;
    }

    public xpe h() {
        return new bg3(this);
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
        eq4 eq4Var = this.h;
        if (eq4Var == null) {
            hr4 hr4Var = this.K;
            if (hr4Var != null && (str2 = this.n) != null) {
                eq4Var = hr4Var.c.o(str2);
            } else {
                eq4Var = null;
            }
        }
        if (eq4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(eq4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        dq4 dq4Var = this.Z;
        if (dq4Var == null) {
            z = false;
        } else {
            z = dq4Var.a;
        }
        printWriter.println(z);
        dq4 dq4Var2 = this.Z;
        if (dq4Var2 == null) {
            i = 0;
        } else {
            i = dq4Var2.b;
        }
        if (i != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            dq4 dq4Var3 = this.Z;
            if (dq4Var3 == null) {
                i7 = 0;
            } else {
                i7 = dq4Var3.b;
            }
            printWriter.println(i7);
        }
        dq4 dq4Var4 = this.Z;
        if (dq4Var4 == null) {
            i2 = 0;
        } else {
            i2 = dq4Var4.c;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            dq4 dq4Var5 = this.Z;
            if (dq4Var5 == null) {
                i6 = 0;
            } else {
                i6 = dq4Var5.c;
            }
            printWriter.println(i6);
        }
        dq4 dq4Var6 = this.Z;
        if (dq4Var6 == null) {
            i3 = 0;
        } else {
            i3 = dq4Var6.d;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            dq4 dq4Var7 = this.Z;
            if (dq4Var7 == null) {
                i5 = 0;
            } else {
                i5 = dq4Var7.d;
            }
            printWriter.println(i5);
        }
        dq4 dq4Var8 = this.Z;
        if (dq4Var8 == null) {
            i4 = 0;
        } else {
            i4 = dq4Var8.e;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            dq4 dq4Var9 = this.Z;
            if (dq4Var9 != null) {
                i8 = dq4Var9.e;
            }
            printWriter.println(i8);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new vn4(this, f()).w(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final dq4 j() {
        dq4 dq4Var = this.Z;
        if (dq4Var == null) {
            ?? obj = new Object();
            Object obj2 = k0;
            obj.f = obj2;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = null;
            this.Z = obj;
            return obj;
        }
        return dq4Var;
    }

    public final hq4 k() {
        gq4 gq4Var = this.L;
        if (gq4Var == null) {
            return null;
        }
        return (hq4) gq4Var.a;
    }

    public final hr4 l() {
        if (this.L != null) {
            return this.M;
        }
        uj4.i(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override
    public final m46 m() {
        return this.e0;
    }

    public final Context n() {
        gq4 gq4Var = this.L;
        if (gq4Var == null) {
            return null;
        }
        return gq4Var.b;
    }

    public final int o() {
        b46 b46Var = this.d0;
        if (b46Var != b46.b && this.N != null) {
            return Math.min(b46Var.ordinal(), this.N.o());
        }
        return b46Var.ordinal();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        hq4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            uj4.i(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override
    public final void onLowMemory() {
        this.V = true;
    }

    public final hr4 p() {
        hr4 hr4Var = this.K;
        if (hr4Var != null) {
            return hr4Var;
        }
        uj4.i(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new m46(this);
        this.h0 = new qx(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        bq4 bq4Var = this.j0;
        if (!arrayList.contains(bq4Var)) {
            if (this.a >= 0) {
                bq4Var.a();
            } else {
                arrayList.add(bq4Var);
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
        this.M = new hr4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L != null) {
            hr4 p = p();
            if (p.C != null) {
                String str = this.e;
                ?? obj = new Object();
                obj.a = str;
                obj.b = i;
                p.F.addLast(obj);
                p.C.a(intent);
                return;
            }
            gq4 gq4Var = p.w;
            gq4Var.getClass();
            intent.getClass();
            if (i == -1) {
                gq4Var.b.startActivity(intent, null);
                return;
            } else {
                wtb.i("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        uj4.i(this, " not attached to Activity", "Fragment ");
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
                eq4 eq4Var = this.N;
                if (eq4Var == null) {
                    u = false;
                } else {
                    u = eq4Var.u();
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
        if (hr4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        Activity activity;
        this.V = true;
        gq4 gq4Var = this.L;
        if (gq4Var == null) {
            activity = null;
        } else {
            activity = gq4Var.a;
        }
        if (activity != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        ir4 ir4Var = this.M;
        if (ir4Var.v >= 1) {
            return;
        }
        ir4Var.H = false;
        ir4Var.I = false;
        ir4Var.O.g = false;
        ir4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
