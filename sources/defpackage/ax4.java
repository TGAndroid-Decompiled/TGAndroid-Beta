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
public abstract class ax4 implements ComponentCallbacks, View.OnCreateContextMenuListener, ef6, n2d, tp5, kaa {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public dy4 N;
    public cx4 O;
    public ax4 Q;
    public int R;
    public int S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean Y;
    public ViewGroup Z;
    public boolean a0;
    public Bundle b;
    public SparseArray c;
    public zw4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public ve6 g0;
    public ax4 h;
    public gf6 h0;
    public final ew7 i0;
    public laa j0;
    public ty k0;
    public final ArrayList l0;
    public final xw4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public ey4 P = new dy4();
    public final boolean X = true;
    public boolean b0 = true;

    public ax4() {
        new rz3(this, (byte) 8);
        this.g0 = ve6.e;
        this.i0 = new ew7();
        this.l0 = new ArrayList();
        this.m0 = new xw4(this);
        r();
    }

    public void A() {
        this.Y = true;
    }

    public void B() {
        this.Y = true;
    }

    public void C() {
        this.Y = true;
    }

    public LayoutInflater D(Bundle bundle) {
        cx4 cx4Var = this.O;
        if (cx4Var != null) {
            dx4 dx4Var = cx4Var.e;
            LayoutInflater cloneInContext = dx4Var.getLayoutInflater().cloneInContext(dx4Var);
            cloneInContext.setFactory2(this.P.f);
            return cloneInContext;
        }
        wzb.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        return null;
    }

    public void E() {
        this.Y = true;
    }

    public void F() {
        this.Y = true;
    }

    public abstract void H();

    public abstract void I();

    public void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.P.R();
        this.L = true;
        f();
    }

    public final Context K() {
        Context n = n();
        if (n != null) {
            return n;
        }
        cq4.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.P.X(bundle);
            ey4 ey4Var = this.P;
            ey4Var.H = false;
            ey4Var.I = false;
            ey4Var.O.g = false;
            ey4Var.u(1);
        }
    }

    public final void M(int i, int i2, int i3, int i4) {
        if (this.c0 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        j().b = i;
        j().c = i2;
        j().d = i3;
        j().e = i4;
    }

    public final void N(Bundle bundle) {
        boolean P;
        dy4 dy4Var = this.N;
        if (dy4Var != null) {
            if (dy4Var == null) {
                P = false;
            } else {
                P = dy4Var.P();
            }
            if (P) {
                wzb.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override
    public final k2d c() {
        Application application = null;
        if (this.N != null) {
            laa laaVar = this.j0;
            if (laaVar == null) {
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
                if (application == null && dy4.K(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                laa laaVar2 = new laa(application, this, this.f);
                this.j0 = laaVar2;
                return laaVar2;
            }
            return laaVar;
        }
        wzb.b("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final cw7 d() {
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
        if (application == null && dy4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        cw7 cw7Var = new cw7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) cw7Var.a;
        if (application != null) {
            linkedHashMap.put(j2d.e, application);
        }
        linkedHashMap.put(a3e.a, this);
        linkedHashMap.put(a3e.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(a3e.c, bundle);
        }
        return cw7Var;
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
    public final m2d f() {
        if (this.N != null) {
            if (o() != 1) {
                HashMap hashMap = this.N.O.d;
                m2d m2dVar = (m2d) hashMap.get(this.e);
                if (m2dVar == null) {
                    m2d m2dVar2 = new m2d();
                    hashMap.put(this.e, m2dVar2);
                    return m2dVar2;
                }
                return m2dVar;
            }
            wzb.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        wzb.b("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final pp g() {
        return (pp) this.k0.d;
    }

    public i9f h() {
        return new cl3(this);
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
        printWriter.print(Integer.toHexString(this.R));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.S));
        printWriter.print(" mTag=");
        printWriter.println(this.T);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.M);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.w);
        printWriter.print(" mRemoving=");
        printWriter.print(this.x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.H);
        printWriter.print(" mInLayout=");
        printWriter.println(this.I);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.U);
        printWriter.print(" mDetached=");
        printWriter.print(this.V);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.X);
        printWriter.print(" mHasMenu=");
        int i8 = 0;
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.W);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.b0);
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.N);
        }
        if (this.O != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.O);
        }
        if (this.Q != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.Q);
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
        ax4 ax4Var = this.h;
        if (ax4Var == null) {
            dy4 dy4Var = this.N;
            if (dy4Var != null && (str2 = this.n) != null) {
                ax4Var = dy4Var.c.t(str2);
            } else {
                ax4Var = null;
            }
        }
        if (ax4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(ax4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        zw4 zw4Var = this.c0;
        if (zw4Var == null) {
            z = false;
        } else {
            z = zw4Var.a;
        }
        printWriter.println(z);
        zw4 zw4Var2 = this.c0;
        if (zw4Var2 == null) {
            i = 0;
        } else {
            i = zw4Var2.b;
        }
        if (i != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            zw4 zw4Var3 = this.c0;
            if (zw4Var3 == null) {
                i7 = 0;
            } else {
                i7 = zw4Var3.b;
            }
            printWriter.println(i7);
        }
        zw4 zw4Var4 = this.c0;
        if (zw4Var4 == null) {
            i2 = 0;
        } else {
            i2 = zw4Var4.c;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            zw4 zw4Var5 = this.c0;
            if (zw4Var5 == null) {
                i6 = 0;
            } else {
                i6 = zw4Var5.c;
            }
            printWriter.println(i6);
        }
        zw4 zw4Var6 = this.c0;
        if (zw4Var6 == null) {
            i3 = 0;
        } else {
            i3 = zw4Var6.d;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            zw4 zw4Var7 = this.c0;
            if (zw4Var7 == null) {
                i5 = 0;
            } else {
                i5 = zw4Var7.d;
            }
            printWriter.println(i5);
        }
        zw4 zw4Var8 = this.c0;
        if (zw4Var8 == null) {
            i4 = 0;
        } else {
            i4 = zw4Var8.e;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            zw4 zw4Var9 = this.c0;
            if (zw4Var9 != null) {
                i8 = zw4Var9.e;
            }
            printWriter.println(i8);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new lu4(this, f()).K(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final zw4 j() {
        zw4 zw4Var = this.c0;
        if (zw4Var == null) {
            ?? obj = new Object();
            Object obj2 = n0;
            obj.f = obj2;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = null;
            this.c0 = obj;
            return obj;
        }
        return zw4Var;
    }

    public final dx4 k() {
        cx4 cx4Var = this.O;
        if (cx4Var == null) {
            return null;
        }
        return (dx4) cx4Var.a;
    }

    public final dy4 l() {
        if (this.O != null) {
            return this.P;
        }
        cq4.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override
    public final gf6 m() {
        return this.h0;
    }

    public final Context n() {
        cx4 cx4Var = this.O;
        if (cx4Var == null) {
            return null;
        }
        return cx4Var.b;
    }

    public final int o() {
        ve6 ve6Var = this.g0;
        if (ve6Var != ve6.b && this.Q != null) {
            return Math.min(ve6Var.ordinal(), this.Q.o());
        }
        return ve6Var.ordinal();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        dx4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            cq4.f(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override
    public final void onLowMemory() {
        this.Y = true;
    }

    public final dy4 p() {
        dy4 dy4Var = this.N;
        if (dy4Var != null) {
            return dy4Var;
        }
        cq4.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new gf6(this);
        this.k0 = new ty(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        xw4 xw4Var = this.m0;
        if (!arrayList.contains(xw4Var)) {
            if (this.a >= 0) {
                xw4Var.a();
            } else {
                arrayList.add(xw4Var);
            }
        }
    }

    public final void s() {
        r();
        this.f0 = this.e;
        this.e = UUID.randomUUID().toString();
        this.w = false;
        this.x = false;
        this.H = false;
        this.I = false;
        this.K = false;
        this.M = 0;
        this.N = null;
        this.P = new dy4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O != null) {
            dy4 p = p();
            if (p.C != null) {
                String str = this.e;
                ?? obj = new Object();
                obj.a = str;
                obj.b = i;
                p.F.addLast(obj);
                p.C.a(intent);
                return;
            }
            cx4 cx4Var = p.w;
            cx4Var.getClass();
            intent.getClass();
            if (i == -1) {
                cx4Var.b.startActivity(intent, null);
                return;
            } else {
                wzb.b("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        cq4.f(this, " not attached to Activity", "Fragment ");
    }

    public final boolean t() {
        if (this.O != null && this.w) {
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
        if (this.R != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.R));
        }
        if (this.T != null) {
            sb.append(" tag=");
            sb.append(this.T);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        boolean u;
        if (!this.U) {
            if (this.N != null) {
                ax4 ax4Var = this.Q;
                if (ax4Var == null) {
                    u = false;
                } else {
                    u = ax4Var.u();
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
        if (this.M > 0) {
            return true;
        }
        return false;
    }

    public void w() {
        this.Y = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (dy4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        Activity activity;
        this.Y = true;
        cx4 cx4Var = this.O;
        if (cx4Var == null) {
            activity = null;
        } else {
            activity = cx4Var.a;
        }
        if (activity != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        ey4 ey4Var = this.P;
        if (ey4Var.v >= 1) {
            return;
        }
        ey4Var.H = false;
        ey4Var.I = false;
        ey4Var.O.g = false;
        ey4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
